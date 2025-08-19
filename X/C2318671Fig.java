package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.socialbase.downloader.downloader.Downloader;
import com.ss.android.socialbase.downloader.model.DownloadTask;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import com.ss.ugc.android.davinciresource.jni.CKDownloadInfo;
import com.ss.ugc.android.davinciresource.jni.CKLogger;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.1Fig, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318671Fig extends TransmitThread {
    public final int A = 10;
    public CallbackRunnable _d_p;
    public final ReentrantLock u;
    public final Condition v;
    public final CopyOnWriteArraySet<Integer> w;
    public final ConcurrentLinkedDeque<Pair<CKDownloadInfo, DownloadTask>> x;
    public final HashMap<Integer, ArrayList<C2318611Fia>> y;
    public final Downloader z;

    @Override // com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread, com.ss.android.ugc.bytex.pthread.base.proxy.PthreadThreadV2, java.lang.Thread, java.lang.Runnable
    public final void run() {
        try {
            StackCarrier.replay((IContextGetter) this);
            LIZLLL();
            throw null;
        } catch (Throwable th) {
            StackCarrier.restore((IContextGetter) this);
            throw th;
        }
    }

    public final void LJ() {
        this.u.lock();
        try {
            this.v.signal();
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.ckr.n.ckd", "nocon63", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        this.u.unlock();
    }

    public final void LIZLLL() {
        Object obj;
        Integer numValueOf;
        CKDownloadInfo first;
        while (true) {
            Object obj2 = null;
            try {
                this.u.lock();
                while (true) {
                    if (this.w.size() < this.A && !this.x.isEmpty()) {
                        break;
                    } else {
                        this.v.await();
                    }
                }
                Pair<CKDownloadInfo, DownloadTask> pairPollFirst = this.x.pollFirst();
                synchronized (this.y) {
                    HashMap<Integer, ArrayList<C2318611Fia>> map = this.y;
                    if (pairPollFirst != null && (first = pairPollFirst.getFirst()) != null) {
                        numValueOf = Integer.valueOf(C2318691Fii.LIZ(first));
                    } else {
                        numValueOf = null;
                    }
                    if (map != null) {
                    } else {
                        throw new NullPointerException("null cannot be cast to non-null type kotlin.collections.MutableMap<K, V>");
                    }
                }
                Result.m1866constructorimpl(pairPollFirst);
                obj = pairPollFirst;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.ckr.n.ckd", "com_bytedance_ies_ckresource_combined_impl_network_CKDownloader$DownloadConsumeThread_fork_by_async_run", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            this.u.unlock();
            if (!Result.m1872isFailureimpl(obj)) {
                obj2 = obj;
            }
            Pair<CKDownloadInfo, DownloadTask> pair = (Pair) obj2;
            if (pair != null) {
                int iLIZ = C2318691Fii.LIZ(pair.getFirst());
                if (this.z.canResume(iLIZ)) {
                    pair.getSecond().download();
                    CKLogger.obtain().d("[Downloader][Task can be resumed][Md5: " + pair.getFirst().getMd5() + "[FilePath: " + pair.getFirst().getSavePath() + ']');
                } else {
                    pair.getSecond().download();
                    CKLogger.obtain().d("[Downloader][Start][Running list size: " + this.w.size() + "][Pending list size: " + this.x.size() + "][Md5: " + pair.getFirst().getMd5() + "][FilePath: " + pair.getFirst().getSavePath() + ']');
                }
                this.w.add(Integer.valueOf(iLIZ));
            }
        }
    }

    public C2318671Fig(Downloader downloader) {
        this.z = downloader;
        ReentrantLock reentrantLock = new ReentrantLock();
        this.u = reentrantLock;
        this.v = reentrantLock.newCondition();
        this.w = new CopyOnWriteArraySet<>();
        this.x = new ConcurrentLinkedDeque<>();
        this.y = new HashMap<>();
    }
}
