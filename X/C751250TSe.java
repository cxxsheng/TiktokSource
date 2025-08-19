package X;

import android.database.sqlite.SQLiteDatabase;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.tools.draft.monitor.DraftDBTrackService;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0TSe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public class C751250TSe {
    public final SQLiteDatabase LIZ;
    public final ReentrantReadWriteLock LIZIZ;

    public final <R> R LIZ(Function1<? super SQLiteDatabase, ? extends R> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        try {
            ReentrantReadWriteLock.ReadLock lock = this.LIZIZ.readLock();
            lock.lock();
            try {
                ThreadMethodProxy.currentThread();
                ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                return action.invoke(this.LIZ);
            } finally {
                lock.unlock();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.t.dr.dat1.co.bas40", "readb", "java/lang/Exception", ProfileManager.VERSION);
            C1G59.LJIIIZ(C0GFS.LIZIZ, e);
            DraftDBTrackService.LJI(e);
            return null;
        }
    }

    public final void LIZIZ(Function1 action) {
        int readHoldCount;
        Intrinsics.checkNotNullParameter(action, "action");
        ReentrantReadWriteLock reentrantReadWriteLock = this.LIZIZ;
        ReentrantReadWriteLock.ReadLock lock = reentrantReadWriteLock.readLock();
        int i = 0;
        if (reentrantReadWriteLock.getWriteHoldCount() == 0) {
            readHoldCount = reentrantReadWriteLock.getReadHoldCount();
            for (int i2 = 0; i2 < readHoldCount; i2++) {
                lock.unlock();
            }
        } else {
            readHoldCount = 0;
        }
        ReentrantReadWriteLock.WriteLock writeLock = reentrantReadWriteLock.writeLock();
        writeLock.lock();
        try {
            ThreadMethodProxy.currentThread();
            ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            action.invoke(this.LIZ);
        } finally {
            while (i < readHoldCount) {
                lock.lock();
                i++;
            }
            writeLock.unlock();
        }
    }

    public C751250TSe(SQLiteDatabase connection, ReentrantReadWriteLock lock) {
        Intrinsics.checkNotNullParameter(connection, "connection");
        Intrinsics.checkNotNullParameter(lock, "lock");
        this.LIZ = connection;
        this.LIZIZ = lock;
    }
}
