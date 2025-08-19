package X;

import O.O;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.os.RemoteException;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.bdptask.BdpPool;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.bdpbase.ipc.BdpIPC;
import com.bytedance.bdp.bdpbase.ipc.IDispatcher;
import com.bytedance.bdp.bdpbase.ipc.ITransfer;
import com.bytedance.bdp.bdpbase.ipc.extention.MainDefaultIpcService;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.bdpbase.util.ProcessUtil;
import com.bytedance.bdp.bdpbase.util.ServiceUtil;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpInfoService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.ipc.MiniGameMainIpcService;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1DmR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270041DmR implements BdpIPC {
    public final C2269901DmD LIZIZ;
    public final Context LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final IDispatcher LJI;
    public final BinderC2269871DmA LJII;
    public volatile ITransfer LJIIIZ;
    public BdpIPC.BindCallback LJIILIIL;
    public BdpIPC.IntentConfig LJIILJJIL;
    public C2270081DmV LJIILL;
    public final boolean LJIJI;
    public final boolean LJIJJ;
    public final TransmitHandler LJIJJLI;
    public final String LJIL;
    public final Map<Method, C2270021DmP> LIZ = new ConcurrentHashMap();
    public final Object LJIIIIZZ = new Object();
    public long LJIIJ = -1;
    public long LJIIJJI = -1;
    public final AtomicInteger LJIIL = new AtomicInteger(0);
    public volatile boolean LJIILLIIL = false;
    public volatile boolean LJIIZILJ = false;
    public final C2270061DmT LJIJ = new C2270061DmT(this);
    public final ArrayList<C2269981DmL> LJJ = new ArrayList<>();
    public final Object LJJI = new Object();
    public final C2270001DmN LJJIFFI = new C2270001DmN(this);

    @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC
    public final boolean isConnected() {
        if (this.LJIIIZ != null) {
            return true;
        }
        return false;
    }

    public final boolean LJ() {
        if (this.LJIIIZ != null && this.LJIIIZ.asBinder().isBinderAlive()) {
            return true;
        }
        return false;
    }

    public final boolean LIZ() {
        if (this.LJIJI) {
            if (!this.LJIJJ) {
                Context context = this.LIZJ;
                StringBuilder sb = StringBuilderCache.get();
                sb.append(this.LIZJ.getPackageName());
                sb.append(":miniappX");
                return ProcessUtil.checkProcessExist(context, StringBuilderCache.release(sb));
            }
            return true;
        }
        Context context2 = this.LIZJ;
        return ProcessUtil.checkProcessExist(context2, context2.getPackageName());
    }

    public final Intent LIZJ() {
        Intent intent = new Intent();
        if (!C2270161Dmd.LJIIJ(this.LJ)) {
            intent.setAction(this.LJ);
        } else if (!C2270161Dmd.LJIIJ(this.LJFF)) {
            intent.setClassName(this.LIZLLL, this.LJFF);
        }
        intent.setPackage(this.LIZLLL);
        BdpIPC.IntentConfig intentConfig = this.LJIILJJIL;
        if (intentConfig != null) {
            intentConfig.config(intent);
        }
        return intent;
    }

    public final void LIZLLL() {
        synchronized (this.LJIIIIZZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#handleOnBinderDied (onDeathRecipient) target=");
            sb.append(this.LJIL);
            BdpLogger.e("IPC_BdpIPC", StringBuilderCache.release(sb));
            LJI(this.LJIIIZ);
            this.LJIIIZ = null;
            this.LJIIJ = -1L;
            this.LJIIJJI = -1L;
            this.LJIIZILJ = false;
        }
        this.LIZIZ.LIZJ();
        BdpIPC.BindCallback bindCallback = this.LJIILIIL;
        if (bindCallback != null) {
            bindCallback.binderDied();
        }
    }

    @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC
    public final void bind() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#bind (1. connection start) target=");
        sb.append(this.LJIL);
        BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb));
        synchronized (this.LJIIIIZZ) {
            if (LJ()) {
                BdpLogger.i("IPC_BdpIPC", "#bind (2. return: alive binder)");
                return;
            }
            if (this.LJIIZILJ) {
                BdpLogger.i("IPC_BdpIPC", "#bind (2. return: binding)");
                return;
            }
            this.LJIIZILJ = true;
            final int iIncrementAndGet = this.LJIIL.incrementAndGet();
            Intent intentLIZJ = LIZJ();
            this.LJIJ.a.compareAndSet(false, true);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#bind (2. real call) bindId=");
            sb2.append(iIncrementAndGet);
            BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb2));
            long jCurrentTimeMillis = System.currentTimeMillis();
            this.LJIIJ = jCurrentTimeMillis;
            this.LJIIJJI = jCurrentTimeMillis - ((BdpInfoService) BdpManager.getInst().getService(BdpInfoService.class)).getHostInfo().getHostStartUpElapsedRealtime();
            ServiceUtil.safeStartService(this.LIZJ, intentLIZJ, this.LJIJ);
            BdpPool.postLogic(ImSdkSlowDbOpCostLimitSettings.DEFAULT, new Runnable() { // from class: X.1DmU
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    boolean z;
                    if (iIncrementAndGet == this.b.LJIIL.get() && !this.b.isConnected()) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("#bind (4. still not bind success after bindOverTime) bindId=");
                        sb3.append(iIncrementAndGet);
                        sb3.append(" target=");
                        sb3.append(this.b.LJIL);
                        BdpLogger.e("IPC_BdpIPC", StringBuilderCache.release(sb3));
                        synchronized (this.b.LJIIIIZZ) {
                            this.b.LJIIZILJ = false;
                        }
                        C2270041DmR c2270041DmR = this.b;
                        c2270041DmR.getClass();
                        long jCurrentTimeMillis2 = System.currentTimeMillis();
                        boolean zLIZ = c2270041DmR.LIZ();
                        long j = jCurrentTimeMillis2 - c2270041DmR.LJIIJ;
                        StringBuilder sb4 = StringBuilderCache.get();
                        sb4.append("#monitorBindFailResult target=");
                        sb4.append(c2270041DmR.LJIL);
                        sb4.append(" targetProcessAlive=");
                        sb4.append(zLIZ);
                        sb4.append(" dur=");
                        sb4.append(j);
                        BdpLogger.e("IPC_BdpIPC", StringBuilderCache.release(sb4));
                        String str = c2270041DmR.LJIL;
                        if (c2270041DmR.LJIIL.get() == 1) {
                            z = true;
                        } else {
                            z = false;
                        }
                        C2270161Dmd.LJIILIIL(j, c2270041DmR.LJIIJJI, str, "fail", "bind_overtime_check", false, z, zLIZ);
                    }
                }
            });
            BdpLogger.i("IPC_BdpIPC", "#bind (3. connection finish)");
        }
    }

    @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC
    public final void unbind() {
        if (!this.LJIJ.a.compareAndSet(true, false)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("#unbind (return: connection is not bind) target=");
            sb.append(this.LJIL);
            BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb));
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("#unbind (start) target=");
        sb2.append(this.LJIL);
        BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb2));
        ServiceUtil.safeStopService(this.LIZJ, LIZJ(), this.LJIJ);
        synchronized (this.LJIIIIZZ) {
            if (LJ()) {
                try {
                    this.LJIIIZ.unRegister(this.LJII);
                } catch (RemoteException e) {
                    CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.bdp22", "unb", "android/os/RemoteException", ProfileManager.VERSION);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("#unbind (unRegister catch error) target=");
                    sb3.append(this.LJIL);
                    BdpLogger.e("IPC_BdpIPC", StringBuilderCache.release(sb3), e);
                }
                LJI(this.LJIIIZ);
                this.LJIIIZ = null;
                this.LJIIJ = -1L;
                this.LJIIJJI = -1L;
                this.LJIIZILJ = false;
                this.LJIIIIZZ.notifyAll();
            } else {
                LJI(this.LJIIIZ);
                this.LJIIIZ = null;
                this.LJIIJ = -1L;
                this.LJIIJJI = -1L;
                this.LJIIZILJ = false;
                this.LJIIIIZZ.notifyAll();
            }
        }
        this.LIZIZ.LIZIZ();
        BdpIPC.BindCallback bindCallback = this.LJIILIIL;
        if (bindCallback != null) {
            bindCallback.onUnBind();
        }
    }

    @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC
    public final void setBindCallback(BdpIPC.BindCallback bindCallback) {
        this.LJIILIIL = bindCallback;
    }

    @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC
    public final void setIntentConfig(BdpIPC.IntentConfig intentConfig) {
        this.LJIILJJIL = intentConfig;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.1DmV] */
    public final void LJFF(ITransfer iTransfer) throws RemoteException {
        LJI(iTransfer);
        if (this.LJIILL == null) {
            this.LJIILL = new IBinder.DeathRecipient() { // from class: X.1DmV
                @Override // android.os.IBinder.DeathRecipient
                public final void binderDied() {
                    synchronized (this.a.LJIIIIZZ) {
                        if (this.a.LJ()) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("#binderDied (checking alive) mTransfer is alive, not handleOnBinderDied, target=");
                            sb.append(this.a.LJIL);
                            BdpLogger.e("IPC_BdpIPC", StringBuilderCache.release(sb));
                            return;
                        }
                        this.a.LIZLLL();
                    }
                }
            };
            try {
                iTransfer.asBinder().linkToDeath(this.LJIILL, 0);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("#linkToDeathMonitor target=");
                sb.append(this.LJIL);
                BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb));
            } catch (RemoteException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.bdp22", "lintdea1mo", "android/os/RemoteException", ProfileManager.VERSION);
                this.LJIILL = null;
            }
        }
    }

    public final void LJI(ITransfer iTransfer) {
        if (iTransfer != null && this.LJIILL != null) {
            try {
                iTransfer.asBinder().unlinkToDeath(this.LJIILL, 0);
            } catch (NoSuchElementException e) {
                CatcherTrace.reportThrowable(e, "c.b.bd.bdp.ip.bdp22", "unl4tdea1mo", "java/util/NoSuchElementException", ProfileManager.VERSION);
                boolean z = C2270161Dmd.LIZ;
                BdpLogger.e("IPC_BdpIPC", e.getMessage());
                if (C2270161Dmd.LJIIIZ()) {
                    throw new NoSuchElementException(e.getMessage());
                }
            }
            this.LJIILL = null;
            BdpLogger.i("IPC_BdpIPC", O.C("#unlinkToDeathMonitor target=", this.LJIL));
        }
    }

    public final void LIZIZ(boolean z) {
        ArrayList arrayList;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("#flushRemoteCall (1. start) success=");
        sb.append(z);
        sb.append(" target=");
        sb.append(this.LJIL);
        BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb));
        synchronized (this.LJJI) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("#flushRemoteCall (2. get lock) WaitingList.size=");
            sb2.append(this.LJJ.size());
            BdpLogger.i("IPC_BdpIPC", StringBuilderCache.release(sb2));
            arrayList = new ArrayList(this.LJJ);
            this.LJJ.clear();
        }
        if (z) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                final C2269981DmL c2269981DmL = (C2269981DmL) it.next();
                this.LJI.enqueue(new Runnable() { // from class: X.1DmY
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() throws JSONException, SecurityException {
                        c2269981DmL.LIZIZ(this.b.LJIIIZ);
                    }
                });
            }
            return;
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            final C2269981DmL c2269981DmL2 = (C2269981DmL) it2.next();
            this.LJI.enqueue(new Runnable() { // from class: X.1DmX
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    C2269981DmL c2269981DmL3 = c2269981DmL2;
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("get iTransfer of ");
                    sb3.append(this.b.LJIL);
                    sb3.append(" fail, iTransfer is null");
                    c2269981DmL3.LIZJ("null_binder_in_service_connected", StringBuilderCache.release(sb3), this.b.LJIL);
                }
            });
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (r2 != null) goto L15;
     */
    @Override // com.bytedance.bdp.bdpbase.ipc.BdpIPC
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final <T extends com.bytedance.bdp.bdpbase.ipc.IpcInterface> T create(java.lang.Class<T> r9) {
        /*
            r8 = this;
            X.C2270161Dmd.LJIJI(r9)
            boolean r0 = r8.LJIJJ
            r5 = 1
            r4 = 0
            if (r0 == 0) goto L99
            android.util.Pair r7 = X.C2270161Dmd.LJIIZILJ(r9, r4)
            com.bytedance.bdp.bdpbase.ipc.extention.BdpIPCCenter r1 = com.bytedance.bdp.bdpbase.ipc.extention.BdpIPCCenter.getInst()
            java.lang.Object r0 = r7.first
            java.lang.String r0 = (java.lang.String) r0
            com.bytedance.bdp.bdpbase.ipc.IpcInterface r2 = r1.getImplementObj(r0)
            r6 = 2
            java.lang.String r3 = "IPC_BdpIPC"
            if (r2 != 0) goto L54
            java.lang.Object r0 = r7.second
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L68
            java.lang.Object r0 = r7.second
            java.lang.String r0 = (java.lang.String) r0
            java.lang.Object r2 = X.C2270161Dmd.LJ(r0)
            if (r2 == 0) goto L68
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG
            if (r0 == 0) goto L45
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "local ipc, get implement object of"
            r1[r4] = r0
            java.lang.String r0 = r9.getName()
            r1[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r1)
        L45:
            com.bytedance.bdp.bdpbase.ipc.IpcInterface r2 = (com.bytedance.bdp.bdpbase.ipc.IpcInterface) r2
            com.bytedance.bdp.bdpbase.ipc.extention.BdpIPCCenter r1 = com.bytedance.bdp.bdpbase.ipc.extention.BdpIPCCenter.getInst()
            java.lang.Object r0 = r7.first
            java.lang.String r0 = (java.lang.String) r0
            r1.registerToHolder(r0, r2)
            if (r2 == 0) goto L68
        L54:
            boolean r0 = com.bytedance.bdp.appbase.debug.DebugUtil.DEBUGLOG
            if (r0 == 0) goto L67
            java.lang.Object[] r1 = new java.lang.Object[r6]
            java.lang.String r0 = "local ipc, find implementObj of"
            r1[r4] = r0
            java.lang.String r0 = r9.getName()
            r1[r5] = r0
            com.bytedance.bdp.appbase.base.log.BdpLogger.d(r3, r1)
        L67:
            return r2
        L68:
            java.lang.String r3 = r9.getSimpleName()
            java.lang.String r2 = ""
            r1 = 0
            java.lang.String r0 = "method_interface_reflect_fail"
            X.C2270161Dmd.LJIILJJIL(r0, r3, r2, r1)
            boolean r0 = X.C2270161Dmd.LJIIIZ()
            if (r0 == 0) goto L99
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "local IPC cannot find implement object of class "
            r1.append(r0)
            java.lang.String r0 = r9.getName()
            r1.append(r0)
            java.lang.String r0 = "! please check the annotation."
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2.<init>(r0)
            throw r2
        L99:
            java.lang.ClassLoader r2 = com.bytedance.bdp.bdpbase.util.ClassLoaderUtil.getApplicationClassLoader()
            java.lang.Class[] r1 = new java.lang.Class[r5]
            r1[r4] = r9
            X.1DmM r0 = new X.1DmM
            r0.<init>()
            java.lang.Object r0 = com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(r2, r1, r0)
            com.bytedance.bdp.bdpbase.ipc.IpcInterface r0 = (com.bytedance.bdp.bdpbase.ipc.IpcInterface) r0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2270041DmR.create(java.lang.Class):com.bytedance.bdp.bdpbase.ipc.IpcInterface");
    }

    public C2270041DmR(Context context, String str, String target, String str2, IDispatcher iDispatcher) {
        boolean z = false;
        this.LIZJ = context;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BdpIPCImpl_<init>_mMainHandler");
        this.LJIJJLI = transmitHandler;
        this.LIZLLL = str;
        this.LJ = target;
        this.LJFF = str2;
        this.LJI = iDispatcher;
        this.LJII = new BinderC2269871DmA(this);
        target = C2270161Dmd.LJIIJ(str2) ? target : str2;
        this.LJIL = target;
        boolean zIsMainProcess = ProcessUtil.isMainProcess(context);
        this.LJIJI = zIsMainProcess;
        if (str2 != null && ((str2.equals(MainDefaultIpcService.class.getName()) || str2.equals(MiniGameMainIpcService.class.getName())) && zIsMainProcess)) {
            z = true;
        }
        this.LJIJJ = z;
        Intrinsics.checkNotNullParameter(target, "target");
        ConcurrentHashMap<String, C2269901DmD> concurrentHashMap = C0UXF.LIZ;
        C2269901DmD c2269901DmD = concurrentHashMap.get(target);
        if (c2269901DmD == null) {
            c2269901DmD = new C2269901DmD();
            concurrentHashMap.put(target, c2269901DmD);
        }
        this.LIZIZ = c2269901DmD;
    }
}
