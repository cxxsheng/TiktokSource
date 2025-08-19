package X;

import com.GlobalProxyLancet;
import com.bytedance.common.utility.Logger;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ixigua.downloader.pojo.Task;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;

/* renamed from: X.12ep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19850412ep implements InterfaceC19850012el {
    public final List<RunnableC19850812et> LIZ = new ArrayList();
    public final TransmitHandler LIZIZ;

    public C19850412ep() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "DownloadTaskManager_<init>_uiHandler");
        this.LIZIZ = transmitHandler;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x005a A[PHI: r8
      0x005a: PHI (r8v1 boolean) = (r8v0 boolean), (r8v3 boolean), (r8v3 boolean), (r8v3 boolean), (r8v3 boolean) binds: [B:34:0x0058, B:22:0x003e, B:24:0x0044, B:26:0x004a, B:28:0x0050] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x005c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    @Override // X.InterfaceC19850012el
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ() {
        /*
            r10 = this;
            X.12ei r0 = X.C19849712ei.LIZLLL()
            android.content.Context r3 = r0.LIZ
            boolean r9 = X.C436430GxC.LIZ(r3)
            r2 = 1
            if (r3 == 0) goto L57
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r3.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            if (r0 == 0) goto L57
            android.net.NetworkInfo r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(r0)
            if (r1 == 0) goto L57
            boolean r0 = r1.isConnected()
            if (r0 == 0) goto L57
            int r1 = r1.getType()
            if (r1 == 0) goto L35
            r0 = 2
            if (r1 == r0) goto L35
            r0 = 3
            if (r1 == r0) goto L35
            r0 = 4
            if (r1 == r0) goto L35
            r0 = 5
            if (r1 != r0) goto L57
        L35:
            r8 = 1
        L36:
            java.lang.String r0 = "connectivity"
            java.lang.Object r0 = r3.getSystemService(r0)
            android.net.ConnectivityManager r0 = (android.net.ConnectivityManager) r0
            if (r0 == 0) goto L5a
            android.net.NetworkInfo r1 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_network_ConnecttivityManagerLancet_getActiveNetworkInfo(r0)
            if (r1 == 0) goto L5a
            boolean r0 = r1.isConnected()
            if (r0 == 0) goto L5a
            int r0 = r1.getType()
            if (r0 != r2) goto L5a
            r7 = 1
        L53:
            java.util.List<X.12et> r6 = r10.LIZ
            monitor-enter(r6)
            goto L5c
        L57:
            r8 = 0
            if (r3 != 0) goto L36
        L5a:
            r7 = 0
            goto L53
        L5c:
            java.util.List<X.12et> r0 = r10.LIZ     // Catch: java.lang.Throwable -> La2
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Throwable -> La2
            java.util.Iterator r5 = r0.iterator()     // Catch: java.lang.Throwable -> La2
        L64:
            boolean r0 = r5.hasNext()     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto La0
            java.lang.Object r4 = r5.next()     // Catch: java.lang.Throwable -> La2
            X.12et r4 = (X.RunnableC19850812et) r4     // Catch: java.lang.Throwable -> La2
            r3 = 0
            if (r4 == 0) goto L64
            com.ixigua.downloader.pojo.Task r2 = r4.a     // Catch: java.lang.Throwable -> La2
            r1 = 6
            if (r2 == 0) goto L64
            if (r9 == 0) goto L8a
            if (r7 == 0) goto L8a
            int r0 = r4.h     // Catch: java.lang.Throwable -> La2
            if (r0 != r1) goto L8a
            boolean r0 = X.C19850112em.LIZ(r2)     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L64
            LIZIZ(r4)     // Catch: java.lang.Throwable -> La2
            goto L64
        L8a:
            boolean r0 = r2.isOnlyWifi     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L64
            if (r8 == 0) goto L64
            boolean r0 = r4.isRunning()     // Catch: java.lang.Throwable -> La2
            if (r0 == 0) goto L64
            r0 = 30
            java.util.Map r0 = r4.LJ(r0, r3, r3)     // Catch: java.lang.Throwable -> La2
            r4.LJIILIIL(r1, r0)     // Catch: java.lang.Throwable -> La2
            goto L64
        La0:
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La2
            return
        La2:
            r0 = move-exception
            monitor-exit(r6)     // Catch: java.lang.Throwable -> La2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19850412ep.LIZ():void");
    }

    public final void LJ(RunnableC19850812et runnableC19850812et) {
        synchronized (this.LIZ) {
            ((ArrayList) this.LIZ).remove(runnableC19850812et);
        }
    }

    public static void LIZIZ(RunnableC19850812et runnableC19850812et) {
        ExecutorService executorServiceLIZ;
        runnableC19850812et.LJIILIIL(1, null);
        C19849712ei c19849712eiLIZLLL = C19849712ei.LIZLLL();
        if (c19849712eiLIZLLL.LIZIZ != null) {
            executorServiceLIZ = c19849712eiLIZLLL.LIZIZ.LIZ;
        } else {
            executorServiceLIZ = C19850212en.LIZ();
        }
        executorServiceLIZ.execute(runnableC19850812et);
    }

    public static void LIZJ(Task task) {
        Set<InterfaceC19850612er> setLIZ;
        if (task == null || (setLIZ = C19849712ei.LIZLLL().LIZ(task)) == null) {
            return;
        }
        Iterator<InterfaceC19850612er> it = setLIZ.iterator();
        while (it.hasNext()) {
            it.next().LJFF();
        }
    }

    public final RunnableC19850812et LIZLLL(Task task) {
        if (task != null) {
            synchronized (this.LIZ) {
                Iterator it = ((ArrayList) this.LIZ).iterator();
                while (it.hasNext()) {
                    RunnableC19850812et runnableC19850812et = (RunnableC19850812et) it.next();
                    if (runnableC19850812et != null && task.equals(runnableC19850812et.a)) {
                        return runnableC19850812et;
                    }
                }
                return null;
            }
        }
        return null;
    }

    public final void LJFF(Task task) {
        if (task != null) {
            RunnableC19850812et runnableC19850812etLIZLLL = LIZLLL(task);
            if (runnableC19850812etLIZLLL != null) {
                Logger.debug();
                if (runnableC19850812etLIZLLL.h == 6 || runnableC19850812etLIZLLL.h == 3) {
                    runnableC19850812etLIZLLL.a = task;
                    LIZIZ(runnableC19850812etLIZLLL);
                    return;
                }
                return;
            }
            RunnableC19850812et runnableC19850812et = new RunnableC19850812et(task, new C19850512eq(this));
            synchronized (this.LIZ) {
                ((ArrayList) this.LIZ).add(runnableC19850812et);
            }
            LIZIZ(runnableC19850812et);
        }
    }
}
