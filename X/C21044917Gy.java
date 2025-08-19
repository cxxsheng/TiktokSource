package X;

import Y.AObjectS39S0000000_32;
import Y.ARunnableS379S0100000_43;
import android.os.HandlerThread;
import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.revlink.api.service.IDegradeTask;
import com.bytedance.android.livehostapi.platform.IHostPerformanceMonitor;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.convergence.handler.HandlerHub;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21044917Gy implements InterfaceC20899716jg, C0BUY {
    public TransmitHandler LIZ;
    public TransmitHandler LIZIZ;
    public HandlerThread LIZJ;
    public IHostPerformanceMonitor LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public int LJII = -1;
    public final C17H2 LJIIIIZZ = new C17H2();
    public final C21044817Gx LJIIIZ = new C21044817Gx();
    public boolean LJIIJ = true;
    public String LJIIJJI = "";
    public final Lazy LJIIL = LazyKt__LazyJVMKt.lazy(new AObjectS39S0000000_32(2));
    public String LJIILIIL = "";
    public final boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final long LJIIZILJ;
    public final float LJIJ;
    public final Lazy LJIJI;
    public boolean LJIJJ;
    public final Lazy LJIJJLI;
    public final C17H0 LJIL;
    public final C17H3 LJJ;
    public final RunnableC21045017Gz LJJI;

    @Override // com.bytedance.android.live.revlink.api.service.ILinkDegradeManager
    public final void LIZ() {
        this.LJIIIZ.LIZ();
    }

    @Override // X.InterfaceC20899716jg
    public final void LJ() {
        LJIILJJIL(2);
    }

    @Override // X.InterfaceC20899716jg
    public final void LJII() {
        LJIILLIIL(2);
    }

    @Override // X.InterfaceC20899716jg
    public final void LJIIIIZZ() {
        LJIILJJIL(1);
        LJIIIZ();
    }

    @Override // X.InterfaceC20899716jg
    public final int getBatteryLevel() {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) this.LJIJI.getValue();
        if (iPerformanceManager != null) {
            return iPerformanceManager.getBatteryLevel();
        }
        return 0;
    }

    @Override // X.C0BUY
    public final void onForeground() {
        this.LJIIJ = true;
        if (this.LJ && LJIIJ()) {
            LJIILL();
        }
    }

    public final void LJIIIZ() {
        InterfaceC20862716di interfaceC20862716diLIZLLL;
        C20991216yR c20991216yRLJLJLJ;
        if (this.LJIILJJIL && !this.LJIJJ && (interfaceC20862716diLIZLLL = C20901916k2.LIZLLL()) != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null) {
            this.LJIJJ = true;
            c20991216yRLJLJLJ.LLIZ((InterfaceC20991816yX) this.LJIJJLI.getValue());
        }
    }

    public final void LJIILL() {
        C17H2 c17h2 = this.LJIIIIZZ;
        c17h2.LJFF.clear();
        c17h2.LJI.clear();
        c17h2.LIZLLL = 0L;
        if (this.LJII == 1) {
            C21044817Gx c21044817Gx = this.LJIIIZ;
            c21044817Gx.LIZJ = false;
            c21044817Gx.LIZ = -1L;
            c21044817Gx.LJ = -1L;
        }
        TransmitHandler transmitHandler = this.LIZIZ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.LJJ);
        }
        TransmitHandler transmitHandler2 = this.LIZIZ;
        if (transmitHandler2 != null) {
            transmitHandler2.post(this.LJJ);
        }
    }

    @Override // X.C0BUY
    public final void onBackground() {
        this.LJIIJ = false;
        if (this.LJ && LJIIJ()) {
            this.LJFF = 0;
            TransmitHandler transmitHandler = this.LIZIZ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, this.LJJI);
            }
            TransmitHandler transmitHandler2 = this.LIZIZ;
            if (transmitHandler2 != null) {
                QmiHandler.removeCallbacks2(transmitHandler2, this.LJJ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0034  */
    @Override // X.InterfaceC20899716jg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZLLL() {
        /*
            r7 = this;
            boolean r0 = r7.LJIILL
            r6 = 0
            if (r0 != 0) goto L6
            return r6
        L6:
            X.17Gx r0 = r7.LJIIIZ
            r0.getClass()
            boolean r1 = X.C21044817Gx.LJIIIZ()
            r0 = 1
            if (r1 == 0) goto L13
            return r0
        L13:
            java.lang.Class<com.bytedance.android.livesdkapi.service.IPerformanceManager> r0 = com.bytedance.android.livesdkapi.service.IPerformanceManager.class
            com.bytedance.android.live.base.IService r5 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.service.IPerformanceManager r5 = (com.bytedance.android.livesdkapi.service.IPerformanceManager) r5
            if (r5 == 0) goto L47
            long r3 = r7.LJIIZILJ
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L34
            long r3 = r5.getPssTotal()
            r0 = 1000(0x3e8, float:1.401E-42)
            long r0 = (long) r0
            long r3 = r3 / r0
            long r3 = r3 / r0
            long r1 = r7.LJIIZILJ
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 > 0) goto L46
        L34:
            float r1 = r7.LJIJ
            r0 = 0
            int r0 = (r1 > r0 ? 1 : (r1 == r0 ? 0 : -1))
            if (r0 <= 0) goto L47
            double r3 = r5.getCpuRate()
            float r0 = r7.LJIJ
            double r1 = (double) r0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 <= 0) goto L47
        L46:
            r6 = 1
        L47:
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21044917Gy.LIZLLL():boolean");
    }

    @Override // X.InterfaceC20899716jg
    public final boolean LJFF() {
        if (!this.LJIILL) {
            return false;
        }
        this.LJIIIZ.getClass();
        if (!C21044817Gx.LJIIIZ()) {
            C21000516zw c21000516zw = C21000516zw.LIZ;
            if (!C210256179n.LIZ(c21000516zw.LIZJ()) && !this.LJIIIZ.LIZJ && !C210256179n.LIZ(c21000516zw.LIZJ())) {
                Pair<Double, Long> pairLIZ = this.LJIIIIZZ.LIZ(7);
                if (pairLIZ == null) {
                    return false;
                }
                double dDoubleValue = pairLIZ.getFirst().doubleValue();
                long jLongValue = pairLIZ.getSecond().longValue();
                this.LJIIIZ.getClass();
                if (!C21044817Gx.LJIIJJI(dDoubleValue, false) || System.currentTimeMillis() - jLongValue > LJIIJJI(7)) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00b1  */
    /* JADX WARN: Type inference failed for: r0v19, types: [X.17H0] */
    /* JADX WARN: Type inference failed for: r0v20, types: [X.17H3] */
    /* JADX WARN: Type inference failed for: r0v21, types: [X.17Gz] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C21044917Gy() {
        /*
            r5 = this;
            r5.<init>()
            r0 = -1
            r5.LJII = r0
            X.17H2 r0 = new X.17H2
            r0.<init>()
            r5.LJIIIIZZ = r0
            X.17Gx r0 = new X.17Gx
            r0.<init>()
            r5.LJIIIZ = r0
            r4 = 1
            r5.LJIIJ = r4
            java.lang.String r2 = ""
            r5.LJIIJJI = r2
            Y.AObjectS39S0000000_32 r1 = new Y.AObjectS39S0000000_32
            r0 = 2
            r1.<init>(r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.LJIIL = r0
            r5.LJIILIIL = r2
            X.16zw r3 = X.C21000516zw.LIZ
            X.17H1 r0 = r3.LIZJ()
            boolean r0 = r0.getEnable()
            r5.LJIILJJIL = r0
            X.17H1 r1 = r3.LIZJ()
            java.lang.String r2 = "<this>"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            boolean r0 = r1.getEnable()
            if (r0 == 0) goto Lb3
            boolean r0 = r1.getDegradeEnable()
            if (r0 == 0) goto Lb3
            r0 = 1
        L4b:
            r5.LJIILL = r0
            X.17H1 r1 = r3.LIZJ()
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r1, r2)
            boolean r0 = r1.getEnable()
            if (r0 == 0) goto Lb1
            X.17H4 r0 = r1.getSceneConfig()
            if (r0 == 0) goto Lb1
            X.17H4 r0 = r1.getSceneConfig()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.getEnable()
            if (r0 == 0) goto Lb1
        L6d:
            r5.LJIILLIIL = r4
            X.17H1 r0 = r3.LIZJ()
            long r0 = r0.getMemThreshold()
            r5.LJIIZILJ = r0
            X.17H1 r0 = r3.LIZJ()
            float r0 = r0.getCpuThreshold()
            r5.LJIJ = r0
            Y.AObjectS30S0000000_22 r1 = new Y.AObjectS30S0000000_22
            r0 = 0
            r1.<init>(r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.LJIJI = r0
            Y.AObjectS521S0100000_43 r1 = new Y.AObjectS521S0100000_43
            r0 = 4
            r1.<init>(r5, r0)
            kotlin.Lazy r0 = kotlin.LazyKt__LazyJVMKt.lazy(r1)
            r5.LJIJJLI = r0
            X.17H0 r0 = new X.17H0
            r0.<init>()
            r5.LJIL = r0
            X.17H3 r0 = new X.17H3
            r0.<init>()
            r5.LJJ = r0
            X.17Gz r0 = new X.17Gz
            r0.<init>()
            r5.LJJI = r0
            return
        Lb1:
            r4 = 0
            goto L6d
        Lb3:
            r0 = 0
            goto L4b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21044917Gy.<init>():void");
    }

    public final boolean LJIIJ() {
        IRoom iRoomK6;
        Looper looper;
        HandlerThread handlerThread;
        HandlerThread handlerThread2;
        if (!this.LJIILJJIL) {
            return false;
        }
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        if (interfaceC1642330sjM == null || (iRoomK6 = interfaceC1642330sjM.k6()) == null || iRoomK6.isLiveTypeAudio()) {
            return false;
        }
        if (this.LIZLLL == null) {
            this.LIZLLL = ((InterfaceC1486170ofU) C658270Pl8.LIZ(InterfaceC1486170ofU.class)).uW();
        }
        if ((this.LIZIZ == null || this.LIZ == null || (handlerThread2 = this.LIZJ) == null || !ThreadMethodProxy.isAlive(handlerThread2)) && this.LJIILJJIL) {
            HandlerThread handlerThreadObtainReuseHandlerThreadForASM = HandlerHub.obtainReuseHandlerThreadForASM("LivePerformanceManagerThread", 0, 1);
            this.LIZJ = handlerThreadObtainReuseHandlerThreadForASM;
            if (handlerThreadObtainReuseHandlerThreadForASM != null) {
                ThreadMethodProxy.start(handlerThreadObtainReuseHandlerThreadForASM);
            }
            HandlerThread handlerThread3 = this.LIZJ;
            if (handlerThread3 != null) {
                looper = handlerThread3.getLooper();
            } else {
                looper = null;
            }
            Intrinsics.checkNotNull(looper);
            TransmitHandler transmitHandler = new TransmitHandler(looper);
            QmiHandler.setName2(transmitHandler, "LinkPerfManager_doInit_mWorkHandler");
            this.LIZIZ = transmitHandler;
            TransmitHandler transmitHandler2 = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler2, "LinkPerfManager_doInit_mMainHandler");
            this.LIZ = transmitHandler2;
            LJIIIZ();
        }
        if (this.LIZIZ == null || this.LIZ == null || (handlerThread = this.LIZJ) == null || !ThreadMethodProxy.isAlive(handlerThread)) {
            return false;
        }
        return true;
    }

    @Override // X.C0BUY
    public final void release() {
        C20991216yR c20991216yRLJLJLJ;
        TransmitHandler transmitHandler = this.LIZIZ;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacks2(transmitHandler, this.LJJ);
        }
        TransmitHandler transmitHandler2 = this.LIZIZ;
        if (transmitHandler2 != null) {
            QmiHandler.removeCallbacks2(transmitHandler2, this.LJJI);
        }
        TransmitHandler transmitHandler3 = this.LIZIZ;
        if (transmitHandler3 != null) {
            QmiHandler.removeCallbacks2(transmitHandler3, this.LJIL);
        }
        this.LJ = false;
        if (this.LJIJJ) {
            InterfaceC20862716di interfaceC20862716diLIZLLL = C20901916k2.LIZLLL();
            if (interfaceC20862716diLIZLLL != null && (c20991216yRLJLJLJ = interfaceC20862716diLIZLLL.LJLJLJ()) != null) {
                c20991216yRLJLJLJ.LJLILLLLZI((InterfaceC20991816yX) this.LJIJJLI.getValue());
            }
            this.LJIJJ = false;
        }
        C17H2 c17h2 = this.LJIIIIZZ;
        c17h2.LJFF.clear();
        c17h2.LJI.clear();
        c17h2.LIZLLL = 0L;
        c17h2.LJ.clear();
        String str = "";
        c17h2.LIZ = "";
        c17h2.LIZIZ = false;
        c17h2.LIZJ = null;
        C21044817Gx c21044817Gx = this.LJIIIZ;
        c21044817Gx.LIZJ = false;
        c21044817Gx.LIZ = -1L;
        c21044817Gx.LJ = -1L;
        ConcurrentHashMap<Integer, IDegradeTask> concurrentHashMap = c21044817Gx.LJII;
        if (concurrentHashMap != null) {
            Iterator<Map.Entry<Integer, IDegradeTask>> it = concurrentHashMap.entrySet().iterator();
            while (it.hasNext()) {
                IDegradeTask value = it.next().getValue();
                if (value != null) {
                    value.onClear();
                }
            }
        }
        c21044817Gx.LJII.clear();
        try {
            HandlerThread handlerThread = this.LIZJ;
            if (handlerThread != null) {
                handlerThread.quit();
            }
            this.LIZJ = null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.per1.lin49", "rel", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message != null) {
                str = message;
            }
            C21223317um.LIZJ(4, "HandlerThread", str, null);
        }
    }

    @Override // X.InterfaceC20899716jg
    public final void LJI(String str) {
        this.LJIIIZ.LJI("multi_linker");
    }

    @Override // com.bytedance.android.live.revlink.api.service.ILinkDegradeManager
    public final void LIZIZ(C20953316sK degradeTask) {
        Intrinsics.checkNotNullParameter(degradeTask, "degradeTask");
        this.LJIIIZ.LIZIZ(degradeTask);
    }

    public final void LJIILIIL(Runnable runnable) {
        Intrinsics.checkNotNullParameter(runnable, "runnable");
        if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
            runnable.run();
            return;
        }
        TransmitHandler transmitHandler = this.LIZ;
        if (transmitHandler == null) {
            return;
        }
        transmitHandler.post(runnable);
    }

    public final void LJIILJJIL(int i) {
        int i2;
        if (!LJIIJ()) {
            return;
        }
        if (this.LJ && i != (i2 = this.LJII) && i2 != -1 && i2 != 1) {
            LJIILIIL(new ARunnableS379S0100000_43(this, 0));
        }
        this.LJII = i;
        this.LJ = true;
        LJIILL();
    }

    public final void LJIILLIIL(int i) {
        int i2;
        if (LJIIJ() && this.LJ && (i2 = this.LJII) == i) {
            if (i2 == 2) {
                LJIILIIL(new ARunnableS379S0100000_43(this, 0));
            }
            this.LJII = -1;
            this.LJ = false;
            TransmitHandler transmitHandler = this.LIZIZ;
            if (transmitHandler != null) {
                QmiHandler.removeCallbacks2(transmitHandler, this.LJJ);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x002b A[RETURN] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final int LJIIL(int r4) {
        /*
            r3 = this;
            X.16zw r0 = X.C21000516zw.LIZ
            X.17H1 r2 = r0.LIZJ()
            r0 = 1
            r1 = 3
            if (r4 == r0) goto L48
            r0 = 2
            if (r4 == r0) goto L39
            if (r4 != r1) goto L57
            kotlin.Lazy r0 = r3.LJIIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto L2c
            if (r2 == 0) goto L57
            X.17H4 r0 = r2.getSceneConfig()
            if (r0 == 0) goto L57
            int r0 = r0.getSampleCountAudience()
        L29:
            if (r0 <= 0) goto L57
            return r0
        L2c:
            if (r2 == 0) goto L57
            X.17H4 r0 = r2.getSceneConfig()
            if (r0 == 0) goto L57
            int r0 = r0.getSampleCount()
            goto L29
        L39:
            if (r2 == 0) goto L57
            X.17H6 r0 = r2.getForeConConfig()
            if (r0 == 0) goto L57
            int r0 = r0.getSampleCount()
            if (r0 <= 0) goto L57
            return r0
        L48:
            if (r2 == 0) goto L57
            X.17H5 r0 = r2.getResidentConfig()
            if (r0 == 0) goto L57
            int r0 = r0.getSampleCount()
            if (r0 <= 0) goto L57
            return r0
        L57:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21044917Gy.LJIIL(int):int");
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00c9  */
    @Override // X.InterfaceC20899716jg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZJ(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "scene"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            java.lang.String r0 = r7.LJIIJJI
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r8)
            if (r0 != 0) goto L90
            X.17Gx r0 = r7.LJIIIZ
            r0.getClass()
            java.util.concurrent.ConcurrentHashMap<java.lang.Integer, com.bytedance.android.live.revlink.api.service.IDegradeTask> r0 = r0.LJII
            if (r0 == 0) goto L70
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r6 = r0.iterator()
        L1e:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L70
            java.lang.Object r5 = r6.next()
            java.util.Map$Entry r5 = (java.util.Map.Entry) r5
            java.lang.Object r0 = r5.getValue()     // Catch: java.lang.Exception -> L36
            com.bytedance.android.live.revlink.api.service.IDegradeTask r0 = (com.bytedance.android.live.revlink.api.service.IDegradeTask) r0     // Catch: java.lang.Exception -> L36
            if (r0 == 0) goto L1e
            r0.onSceneEnter(r8)     // Catch: java.lang.Exception -> L36
            goto L1e
        L36:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.l.rev.im.per1.lin11"
            java.lang.String r2 = "osceen"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "trigger scene enter：type = "
            r1.append(r0)
            java.lang.Object r0 = r5.getKey()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.append(r0)
            java.lang.String r0 = "; message = "
            r1.append(r0)
            java.lang.String r0 = r4.getMessage()
            r1.append(r0)
            java.lang.String r3 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r2 = 4
            java.lang.String r1 = "LinkDegradeManager"
            r0 = 0
            X.C21223317um.LIZJ(r2, r1, r3, r0)
            goto L1e
        L70:
            int r1 = r8.hashCode()
            r0 = -1942410259(0xffffffff8c392bed, float:-1.42651E-31)
            if (r1 == r0) goto Lc0
            r0 = 3579(0xdfb, float:5.015E-42)
            if (r1 == r0) goto Lb7
            r0 = 1544803905(0x5c13d641, float:1.66449585E17)
            if (r1 != r0) goto L8e
            java.lang.String r0 = "default"
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto L8e
            r0 = 1
            r7.LJIILLIIL(r0)
        L8e:
            r7.LJIIJJI = r8
        L90:
            boolean r0 = r7.LJIILLIIL
            if (r0 == 0) goto Lb6
            boolean r0 = r7.LJIIJ()
            if (r0 == 0) goto Lb6
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r1 = r7.LIZIZ
            if (r1 == 0) goto La3
            X.17H0 r0 = r7.LJIL
            com.bytedance.qmi.handler.base.QmiHandler.removeCallbacks2(r1, r0)
        La3:
            r7.LJIILIIL = r8
            r0 = 0
            r7.LJI = r0
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r3 = r7.LIZIZ
            if (r3 == 0) goto Lb6
            X.17H0 r2 = r7.LJIL
            r0 = 6
            long r0 = r7.LJIIJJI(r0)
            r3.postDelayed(r2, r0)
        Lb6:
            return
        Lb7:
            java.lang.String r0 = "pk"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto Lc9
            goto L8e
        Lc0:
            java.lang.String r0 = "multi_linker"
            boolean r0 = r8.equals(r0)
            if (r0 != 0) goto Lc9
            goto L8e
        Lc9:
            r7.LJIIIIZZ()
            goto L8e
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21044917Gy.LIZJ(java.lang.String):void");
    }

    /* JADX WARN: Code restructure failed: missing block: B:56:0x00a1, code lost:
    
        if (r0 <= 0) goto L62;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LJIIJJI(int r8) {
        /*
            r7 = this;
            X.16zw r0 = X.C21000516zw.LIZ
            X.17H1 r2 = r0.LIZJ()
            r3 = 10000(0x2710, double:4.9407E-320)
            r0 = 1000(0x3e8, double:4.94E-321)
            r5 = 0
            switch(r8) {
                case 1: goto Lb5;
                case 2: goto L74;
                case 3: goto L63;
                case 4: goto L58;
                case 5: goto L4a;
                case 6: goto L39;
                case 7: goto L24;
                case 8: goto L10;
                case 9: goto L85;
                default: goto Lf;
            }
        Lf:
            return r5
        L10:
            if (r2 == 0) goto L21
            X.17H5 r2 = r2.getResidentConfig()
            if (r2 == 0) goto L21
            long r2 = r2.getDur()
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 <= 0) goto L21
            return r2
        L21:
            r2 = 30
            goto L36
        L24:
            if (r2 == 0) goto L35
            X.17H6 r2 = r2.getForeConConfig()
            if (r2 == 0) goto L35
            long r2 = r2.getDur()
            int r4 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r4 <= 0) goto L35
            return r2
        L35:
            r2 = 5
        L36:
            long r2 = (long) r2
            long r2 = r2 * r0
            return r2
        L39:
            if (r2 == 0) goto Lc6
            X.17H4 r0 = r2.getSceneConfig()
            if (r0 == 0) goto Lc6
            long r1 = r0.getMonitorDelay()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto Lc6
            return r1
        L4a:
            if (r2 == 0) goto L55
            long r2 = r2.getForeMonitorDelay()
            int r0 = (r2 > r5 ? 1 : (r2 == r5 ? 0 : -1))
            if (r0 <= 0) goto L55
            return r2
        L55:
            r2 = 200(0xc8, double:9.9E-322)
            return r2
        L58:
            if (r2 == 0) goto La3
            long r3 = r2.getMonitorDelay()
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 <= 0) goto La3
            return r3
        L63:
            if (r2 == 0) goto La3
            X.17H6 r2 = r2.getForeConConfig()
            if (r2 == 0) goto La3
            long r3 = r2.getInterval()
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 <= 0) goto La3
            return r3
        L74:
            if (r2 == 0) goto La3
            X.17H5 r2 = r2.getResidentConfig()
            if (r2 == 0) goto La3
            long r3 = r2.getFpsSampleInterval()
            int r2 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r2 <= 0) goto La3
            return r3
        L85:
            kotlin.Lazy r0 = r7.LJIIL
            java.lang.Object r0 = r0.getValue()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != 0) goto La4
            if (r2 == 0) goto Lb1
            X.17H4 r0 = r2.getSceneConfig()
            if (r0 == 0) goto Lb1
            long r0 = r0.getIntervalAudience()
        L9f:
            int r2 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r2 <= 0) goto Lb1
        La3:
            return r0
        La4:
            if (r2 == 0) goto Lb1
            X.17H4 r0 = r2.getSceneConfig()
            if (r0 == 0) goto Lb1
            long r0 = r0.getInterval()
            goto L9f
        Lb1:
            r0 = 2
            long r0 = (long) r0
            long r0 = r0 * r3
            return r0
        Lb5:
            if (r2 == 0) goto Lc6
            X.17H5 r0 = r2.getResidentConfig()
            if (r0 == 0) goto Lc6
            long r1 = r0.getInterval()
            int r0 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r0 <= 0) goto Lc6
            return r1
        Lc6:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21044917Gy.LJIIJJI(int):long");
    }
}
