package X;

import android.text.TextUtils;
import android.util.SparseArray;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThreadPoolExecutor;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.toutiao.proxyserver.Proxy;
import com.toutiao.proxyserver.Request;
import java.io.File;
import java.net.ServerSocket;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* renamed from: X.13kf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20141413kf {
    public static volatile C20141413kf LJIILJJIL;
    public volatile ServerSocket LIZ;
    public volatile int LIZIZ;
    public final AtomicInteger LIZJ = new AtomicInteger(0);
    public final TransmitThreadPoolExecutor LIZLLL = new TransmitThreadPoolExecutor(0, UserPublishActiveness.INVALID_VALUE, 60, TimeUnit.SECONDS, new SynchronousQueue(), new ThreadFactory() { // from class: X.0PHH
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            TransmitThread transmitThread = new TransmitThread(runnable);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("video-proxyserver-");
            sb.append(transmitThread.getId());
            ThreadMethodProxy.setName(transmitThread, StringBuilderCache.release(sb));
            return transmitThread;
        }
    });
    public volatile C19842712da LJ;
    public volatile C13VU LJFF;
    public volatile C13VW LJI;
    public final SparseArray<Set<C20144013l5>> LJII;
    public final C20142013kl LJIIIIZZ;
    public volatile long LJIIIZ;
    public volatile long LJIIJ;
    public volatile long LJIIJJI;
    public final RunnableC20144113l6 LJIIL;
    public final AtomicBoolean LJIILIIL;

    public static C20141413kf LIZIZ() {
        if (LJIILJJIL == null) {
            synchronized (C20141413kf.class) {
                if (LJIILJJIL == null) {
                    LJIILJJIL = new C20141413kf();
                }
            }
        }
        return LJIILJJIL;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.13l6] */
    public C20141413kf() {
        SparseArray<Set<C20144013l5>> sparseArray = new SparseArray<>(2);
        this.LJII = sparseArray;
        this.LJIIIIZZ = new C20142013kl(this);
        this.LJIIIZ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJIIJ = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJIIJJI = ImSdkSlowDbOpCostLimitSettings.DEFAULT;
        this.LJIIL = new Runnable() { // from class: X.13l6
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0099 A[Catch: all -> 0x013a, TryCatch #5 {all -> 0x013a, blocks: (B:19:0x008d, B:21:0x0099, B:23:0x00a2), top: B:67:0x008d }] */
            /* JADX WARN: Removed duplicated region for block: B:23:0x00a2 A[Catch: all -> 0x013a, TRY_LEAVE, TryCatch #5 {all -> 0x013a, blocks: (B:19:0x008d, B:21:0x0099, B:23:0x00a2), top: B:67:0x008d }] */
            /* JADX WARN: Type inference failed for: r5v0, types: [X.13kf] */
            /* JADX WARN: Type inference failed for: r5v2 */
            /* JADX WARN: Type inference failed for: r5v5 */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 380
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC20144113l6.run():void");
            }
        };
        this.LJIILIIL = new AtomicBoolean();
        sparseArray.put(0, new HashSet());
        sparseArray.put(1, new HashSet());
    }

    public final void LIZ() {
        if (this.LIZJ.compareAndSet(1, 2) || this.LIZJ.compareAndSet(0, 2)) {
            ServerSocket serverSocket = this.LIZ;
            TransmitHandler transmitHandler = C20146313lS.LIZ;
            if (serverSocket != null) {
                try {
                    serverSocket.close();
                } catch (Throwable unused) {
                }
            }
            this.LIZLLL.shutdownNow();
            ArrayList arrayList = new ArrayList();
            synchronized (this.LJII) {
                int size = this.LJII.size();
                for (int i = 0; i < size; i++) {
                    SparseArray<Set<C20144013l5>> sparseArray = this.LJII;
                    Set<C20144013l5> set = sparseArray.get(sparseArray.keyAt(i));
                    if (set != null) {
                        arrayList.addAll(set);
                        set.clear();
                    }
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                ((C20144013l5) it.next()).LJIIIZ();
            }
        }
    }

    public final boolean LIZJ(int i, String str) {
        if (str == null) {
            return false;
        }
        synchronized (this.LJII) {
            Set<C20144013l5> set = this.LJII.get(i);
            if (set != null) {
                for (C20144013l5 c20144013l5 : set) {
                    if (c20144013l5 != null && str.equals(c20144013l5.h)) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public final String LIZLLL(final String str, boolean z, String... strArr) {
        AbstractC20141513kg abstractC20141513kg;
        String strLIZ;
        final C19843112de c19843112deLIZIZ;
        if (!TextUtils.isEmpty(str) && strArr != null && strArr.length > 0) {
            if (z) {
                abstractC20141513kg = this.LJI;
            } else {
                abstractC20141513kg = this.LJFF;
            }
            if (abstractC20141513kg != null && this.LJ != null) {
                String strLIZ2 = C20063913Vq.LIZ(str);
                C13VT.LIZ.LIZJ(str, strLIZ2);
                if (Proxy.LJIIZILJ) {
                    File fileLIZJ = abstractC20141513kg.LIZJ(strLIZ2);
                    if (fileLIZJ.exists() && fileLIZJ.isFile() && (c19843112deLIZIZ = this.LJ.LIZIZ(0, strLIZ2)) != null && fileLIZJ.length() >= c19843112deLIZIZ.LIZJ) {
                        if (Proxy.LJFF != null) {
                            C20146313lS.LJIIIIZZ(new Runnable() { // from class: X.13VD
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    Proxy.LJFF.getClass();
                                    C20059413Tx.LIZIZ().isDebug();
                                    InterfaceC20059713Ua interfaceC20059713Ua = Proxy.LJFF;
                                    String str2 = str;
                                    int i = c19843112deLIZIZ.LIZJ;
                                    ((C13UT) interfaceC20059713Ua).LIZ(i, i, str2);
                                    C13VT.LIZ.LIZLLL(c19843112deLIZIZ.LIZJ, str);
                                }
                            });
                        }
                        return fileLIZJ.getAbsolutePath();
                    }
                }
                List<String> listLJFF = C20146313lS.LJFF(strArr);
                if (this.LIZJ.get() == 1 && listLJFF != null) {
                    if (z) {
                        strLIZ = Request.LIZ(str, strLIZ2, "music", listLJFF);
                    } else {
                        strLIZ = Request.LIZ(str, strLIZ2, "", listLJFF);
                    }
                    if (strLIZ == null) {
                        return strArr[0];
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("http://127.0.0.1:");
                    sb.append(this.LIZIZ);
                    sb.append("?");
                    sb.append(strLIZ);
                    return StringBuilderCache.release(sb);
                }
                return strArr[0];
            }
            return strArr[0];
        }
        return null;
    }
}
