package X;

import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.floatwindow.LiveFloatView;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS304S0300000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nnF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452540nnF {
    public static final /* synthetic */ int LJIILL = 0;
    public final TransmitHandler LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final List<InterfaceC1452630nnO> LJFF;
    public final LinkedHashMap<String, InterfaceC1452640nnP> LJI;
    public C1452550nnG LJII;
    public final C1452610nnM LJIIIIZZ;
    public final C1452600nnL LJIIIZ;
    public final C1452590nnK LJIIJ;
    public final C1452620nnN LJIIJJI;
    public long LJIIL;
    public final C1452570nnI LJIILIIL;
    public final C1452560nnH LJIILJJIL;

    public final int LJI() {
        InterfaceC1452640nnP interfaceC1452640nnP = this.LJI.get("control_view");
        if (interfaceC1452640nnP != null) {
            return interfaceC1452640nnP.getWidth() + this.LJ;
        }
        return 0;
    }

    public final boolean LJ() {
        int x;
        LiveFloatWindow liveFloatWindowLJIIJ;
        LiveFloatView floatView;
        InterfaceC1452640nnP interfaceC1452640nnP = this.LJI.get("control_view");
        if (interfaceC1452640nnP != null && (liveFloatWindowLJIIJ = interfaceC1452640nnP.LJIIJ()) != null && (floatView = liveFloatWindowLJIIJ.getFloatView()) != null) {
            x = floatView.getX();
        } else {
            x = 0;
        }
        if (x >= this.LIZLLL) {
            return false;
        }
        return true;
    }

    /* JADX WARN: Type inference failed for: r0v11, types: [X.0nnM] */
    /* JADX WARN: Type inference failed for: r0v12, types: [X.0nnL] */
    /* JADX WARN: Type inference failed for: r0v13, types: [X.0nnK] */
    /* JADX WARN: Type inference failed for: r0v14, types: [X.0nnN] */
    /* JADX WARN: Type inference failed for: r0v15, types: [X.0nnI] */
    /* JADX WARN: Type inference failed for: r0v16, types: [X.0nnH] */
    public C1452540nnF() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "GameUiStateMachine_<init>_mainHandler");
        this.LIZ = transmitHandler;
        int iLIZJ = C1621630sBy.LIZJ(10.0f);
        this.LIZIZ = iLIZJ;
        this.LIZJ = UIUtils.getStatusBarHeight(C1621630sBy.LJI()) + iLIZJ;
        this.LIZLLL = iLIZJ;
        this.LJ = UtilityKotlinExtentionsKt.LJIIJ(6);
        this.LJFF = new ArrayList();
        this.LJI = new LinkedHashMap<>();
        this.LJII = new C1452550nnG(this, "default");
        this.LJIIIIZZ = new C1452550nnG() { // from class: X.0nnM
            public boolean LIZLLL;

            {
                super(this.LJ, "initState");
            }

            @Override // X.C1452550nnG
            public final void LIZ(C1452550nnG oldState, C1452550nnG currentState) {
                LiveFloatWindow liveFloatWindowLJIIJ;
                Intrinsics.checkNotNullParameter(oldState, "oldState");
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                super.LIZ(oldState, currentState);
                if (!this.LIZLLL) {
                    Iterator it = ((ArrayList) this.LJ.LJFF).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1452630nnO) it.next()).onInit();
                    }
                    for (Map.Entry<String, InterfaceC1452640nnP> entry : this.LJ.LJI.entrySet()) {
                        InterfaceC1452640nnP interfaceC1452640nnP = this.LJ.LJI.get("control_view");
                        if (interfaceC1452640nnP != null) {
                            liveFloatWindowLJIIJ = interfaceC1452640nnP.LJIIJ();
                        } else {
                            liveFloatWindowLJIIJ = null;
                        }
                        LiveFloatWindow liveFloatWindowLJIIJ2 = entry.getValue().LJIIJ();
                        int iLJI = this.LJ.LJI();
                        this.LJ.getClass();
                        C1452540nnF.LIZLLL(liveFloatWindowLJIIJ, liveFloatWindowLJIIJ2, iLJI);
                        entry.getValue().hide();
                    }
                    this.LIZLLL = true;
                }
            }
        };
        this.LJIIIZ = new C1452550nnG() { // from class: X.0nnL
            {
                super(this.LIZLLL, "hiddenState");
            }

            @Override // X.C1452550nnG
            public final boolean LIZJ(Command cmd) {
                Intrinsics.checkNotNullParameter(cmd, "cmd");
                if (C1452470nn8.LIZ[cmd.ordinal()] == 1) {
                    return true;
                }
                return super.LIZJ(cmd);
            }

            @Override // X.C1452550nnG
            public final void LIZ(C1452550nnG oldState, C1452550nnG currentState) {
                Intrinsics.checkNotNullParameter(oldState, "oldState");
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                super.LIZ(oldState, currentState);
                Iterator it = ((ArrayList) this.LIZLLL.LJFF).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1452630nnO) it.next()).onHidden();
                }
            }

            @Override // X.C1452550nnG
            public final void LIZIZ(C1452550nnG currentState, C1452550nnG newState) {
                InterfaceC1452640nnP interfaceC1452640nnP;
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                Intrinsics.checkNotNullParameter(newState, "newState");
                super.LIZIZ(currentState, newState);
                if (Intrinsics.areEqual(newState, this.LIZLLL.LJIIJ) && (interfaceC1452640nnP = this.LIZLLL.LJI.get("control_view")) != null) {
                    interfaceC1452640nnP.show();
                }
            }
        };
        this.LJIIJ = new C1452550nnG() { // from class: X.0nnK
            {
                super(this.LIZLLL, "floatingState");
            }

            @Override // X.C1452550nnG
            public final boolean LIZJ(Command cmd) {
                Intrinsics.checkNotNullParameter(cmd, "cmd");
                switch (C1452320nmt.LIZ[cmd.ordinal()]) {
                    case 1:
                        Iterator it = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1452630nnO) it.next()).LIZIZ(cmd);
                        }
                        C1452540nnF c1452540nnF = this.LIZLLL;
                        C1452540nnF.LJIIJJI(c1452540nnF, c1452540nnF.LJIILIIL, null, 6);
                        return true;
                    case 2:
                        Iterator it2 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC1452630nnO) it2.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 3:
                        Iterator it3 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC1452630nnO) it3.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 4:
                        Iterator it4 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC1452630nnO) it4.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 5:
                    case 6:
                        C1452540nnF c1452540nnF2 = this.LIZLLL;
                        C1452540nnF.LJIIJJI(c1452540nnF2, c1452540nnF2.LJIILJJIL, null, 6);
                        Iterator it5 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it5.hasNext()) {
                            ((InterfaceC1452630nnO) it5.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 7:
                        Iterator it6 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it6.hasNext()) {
                            ((InterfaceC1452630nnO) it6.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 8:
                        Iterator it7 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it7.hasNext()) {
                            ((InterfaceC1452630nnO) it7.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 9:
                        C1452540nnF c1452540nnF3 = this.LIZLLL;
                        C1452540nnF.LJIIJJI(c1452540nnF3, c1452540nnF3.LJIILIIL, null, 6);
                        Iterator it8 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it8.hasNext()) {
                            ((InterfaceC1452630nnO) it8.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 10:
                        InterfaceC1452640nnP interfaceC1452640nnP = this.LIZLLL.LJI.get("link_mic_view");
                        if (interfaceC1452640nnP != null && !interfaceC1452640nnP.isShowing()) {
                            Iterator it9 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                            while (it9.hasNext()) {
                                ((InterfaceC1452630nnO) it9.next()).LIZIZ(cmd);
                            }
                        }
                        return true;
                    case 11:
                        Iterator it10 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it10.hasNext()) {
                            ((InterfaceC1452630nnO) it10.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 12:
                    case 13:
                        Iterator it11 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it11.hasNext()) {
                            ((InterfaceC1452630nnO) it11.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 14:
                        Iterator it12 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it12.hasNext()) {
                            ((InterfaceC1452630nnO) it12.next()).LIZIZ(cmd);
                        }
                        return true;
                    default:
                        return super.LIZJ(cmd);
                }
            }

            @Override // X.C1452550nnG
            public final void LIZ(C1452550nnG oldState, C1452550nnG currentState) {
                Intrinsics.checkNotNullParameter(oldState, "oldState");
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                super.LIZ(oldState, currentState);
                Iterator it = ((ArrayList) this.LIZLLL.LJFF).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1452630nnO) it.next()).LIZ();
                }
            }
        };
        this.LJIIJJI = new C1452550nnG() { // from class: X.0nnN
            {
                super(this.LIZLLL, "destroyState");
            }

            @Override // X.C1452550nnG
            public final void LIZ(C1452550nnG oldState, C1452550nnG currentState) {
                Intrinsics.checkNotNullParameter(oldState, "oldState");
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                super.LIZ(oldState, currentState);
                Iterator it = ((ArrayList) this.LIZLLL.LJFF).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1452630nnO) it.next()).onDestroyed();
                }
            }
        };
        this.LJIILIIL = new C1452550nnG() { // from class: X.0nnI
            {
                super(this.LIZLLL, "snappedState");
            }

            @Override // X.C1452550nnG
            public final boolean LIZJ(Command cmd) {
                C1452660nnR c1452660nnR;
                Intrinsics.checkNotNullParameter(cmd, "cmd");
                switch (C1452340nmv.LIZ[cmd.ordinal()]) {
                    case 1:
                        Iterator it = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1452630nnO) it.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 2:
                        Iterator it2 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC1452630nnO) it2.next()).LIZIZ(cmd);
                        }
                        C1452540nnF c1452540nnF = this.LIZLLL;
                        C1452540nnF.LJIIJJI(c1452540nnF, c1452540nnF.LJIILJJIL, null, 6);
                        return true;
                    case 3:
                        Iterator it3 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC1452630nnO) it3.next()).LIZIZ(cmd);
                        }
                        Object param = cmd.getParam();
                        if ((param instanceof C1452660nnR) && (c1452660nnR = (C1452660nnR) param) != null) {
                            this.LIZLLL.LJIIL(c1452660nnR.LIZIZ, c1452660nnR.LIZJ, c1452660nnR.LIZ);
                        }
                        C1452540nnF c1452540nnF2 = this.LIZLLL;
                        C1452540nnF.LJIIJJI(c1452540nnF2, c1452540nnF2.LJIILJJIL, null, 2);
                        return true;
                    case 4:
                        Iterator it4 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC1452630nnO) it4.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 5:
                        Iterator it5 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it5.hasNext()) {
                            ((InterfaceC1452630nnO) it5.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 6:
                        Iterator it6 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it6.hasNext()) {
                            ((InterfaceC1452630nnO) it6.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 7:
                        Iterator it7 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it7.hasNext()) {
                            ((InterfaceC1452630nnO) it7.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 8:
                        Iterator it8 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it8.hasNext()) {
                            ((InterfaceC1452630nnO) it8.next()).LIZIZ(cmd);
                        }
                        C1452540nnF c1452540nnF3 = this.LIZLLL;
                        C1452540nnF.LJIIJJI(c1452540nnF3, c1452540nnF3.LJIIJ, null, 6);
                        return true;
                    case 9:
                        Iterator it9 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it9.hasNext()) {
                            ((InterfaceC1452630nnO) it9.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 10:
                        Iterator it10 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it10.hasNext()) {
                            ((InterfaceC1452630nnO) it10.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 11:
                        Iterator it11 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it11.hasNext()) {
                            ((InterfaceC1452630nnO) it11.next()).LIZIZ(cmd);
                        }
                        return true;
                    default:
                        return super.LIZJ(cmd);
                }
            }

            @Override // X.C1452550nnG
            public final void LIZIZ(C1452550nnG currentState, C1452550nnG newState) {
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                Intrinsics.checkNotNullParameter(newState, "newState");
                super.LIZIZ(currentState, newState);
                this.LIZLLL.LJIIL = SystemClock.uptimeMillis();
            }

            @Override // X.C1452550nnG
            public final void LIZ(C1452550nnG oldState, C1452550nnG currentState) {
                Intrinsics.checkNotNullParameter(oldState, "oldState");
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                super.LIZ(oldState, currentState);
                Iterator it = ((ArrayList) this.LIZLLL.LJFF).iterator();
                while (it.hasNext()) {
                    ((InterfaceC1452630nnO) it.next()).LJIILLIIL();
                }
            }
        };
        this.LJIILJJIL = new C1452550nnG() { // from class: X.0nnH
            {
                super(this.LIZLLL, "draggingState");
            }

            @Override // X.C1452550nnG
            public final boolean LIZJ(Command cmd) {
                C1452660nnR c1452660nnR;
                Intrinsics.checkNotNullParameter(cmd, "cmd");
                switch (C1452350nmw.LIZ[cmd.ordinal()]) {
                    case 1:
                        Iterator it = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1452630nnO) it.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 2:
                        Iterator it2 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it2.hasNext()) {
                            ((InterfaceC1452630nnO) it2.next()).LIZIZ(cmd);
                        }
                        C1452540nnF c1452540nnF = this.LIZLLL;
                        C1452540nnF.LJIIJJI(c1452540nnF, c1452540nnF.LJIILIIL, null, 6);
                        return true;
                    case 3:
                        Iterator it3 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it3.hasNext()) {
                            ((InterfaceC1452630nnO) it3.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 4:
                        Iterator it4 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it4.hasNext()) {
                            ((InterfaceC1452630nnO) it4.next()).LIZIZ(cmd);
                        }
                        Object param = cmd.getParam();
                        if ((param instanceof C1452660nnR) && (c1452660nnR = (C1452660nnR) param) != null) {
                            this.LIZLLL.LJIIL(c1452660nnR.LIZIZ, c1452660nnR.LIZJ, c1452660nnR.LIZ);
                            return true;
                        }
                        return true;
                    case 5:
                        InterfaceC1452640nnP interfaceC1452640nnP = this.LIZLLL.LJI.get("link_mic_view");
                        if (interfaceC1452640nnP != null && !interfaceC1452640nnP.isShowing()) {
                            Iterator it5 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                            while (it5.hasNext()) {
                                ((InterfaceC1452630nnO) it5.next()).LIZIZ(cmd);
                            }
                            C1452540nnF c1452540nnF2 = this.LIZLLL;
                            C1452540nnF.LJIIJJI(c1452540nnF2, c1452540nnF2.LJIIJ, cmd, 4);
                            return true;
                        }
                        return true;
                    case 6:
                        Iterator it6 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it6.hasNext()) {
                            ((InterfaceC1452630nnO) it6.next()).LIZIZ(cmd);
                        }
                        if (this.LIZLLL.LJ()) {
                            C1452540nnF c1452540nnF3 = this.LIZLLL;
                            C1452540nnF.LJIIJJI(c1452540nnF3, c1452540nnF3.LJIILIIL, null, 6);
                            return true;
                        }
                        C1452540nnF c1452540nnF4 = this.LIZLLL;
                        C1452540nnF.LJIIJJI(c1452540nnF4, c1452540nnF4.LJIIJ, null, 6);
                        return true;
                    case 7:
                    case 8:
                        Iterator it7 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it7.hasNext()) {
                            ((InterfaceC1452630nnO) it7.next()).LIZIZ(cmd);
                        }
                        return true;
                    case 9:
                        Iterator it8 = ((ArrayList) this.LIZLLL.LJFF).iterator();
                        while (it8.hasNext()) {
                            ((InterfaceC1452630nnO) it8.next()).LIZIZ(cmd);
                        }
                        return true;
                    default:
                        return super.LIZJ(cmd);
                }
            }

            @Override // X.C1452550nnG
            public final void LIZ(C1452550nnG oldState, C1452550nnG currentState) {
                Intrinsics.checkNotNullParameter(oldState, "oldState");
                Intrinsics.checkNotNullParameter(currentState, "currentState");
                super.LIZ(oldState, currentState);
            }
        };
    }

    public final void LIZIZ() {
        for (Map.Entry<String, InterfaceC1452640nnP> entry : this.LJI.entrySet()) {
            if (!TextUtils.equals(entry.getKey(), "control_view") && !TextUtils.equals(entry.getKey(), "tray_view")) {
                LIZJ(entry.getValue().LJIIJ(), LJI());
            }
        }
    }

    public final void LJII() {
        InterfaceC1452680nnT interfaceC1452680nnT;
        for (Map.Entry<String, InterfaceC1452640nnP> entry : this.LJI.entrySet()) {
            String key = entry.getKey();
            if (Intrinsics.areEqual(key, "control_view")) {
                InterfaceC1452640nnP interfaceC1452640nnP = this.LJI.get(entry.getKey());
                if ((interfaceC1452640nnP instanceof InterfaceC1452680nnT) && (interfaceC1452680nnT = (InterfaceC1452680nnT) interfaceC1452640nnP) != null) {
                    interfaceC1452680nnT.LJIIL();
                }
            } else if (!Intrinsics.areEqual(key, "tray_view")) {
                entry.getValue().hide();
            }
        }
    }

    public final void LIZ(InterfaceC1452630nnO l) {
        Intrinsics.checkNotNullParameter(l, "l");
        ((ArrayList) this.LJFF).add(l);
    }

    public final void LJFF(final LiveFloatWindow liveFloatWindow) {
        this.LIZ.postDelayed(new Runnable() { // from class: X.0nnJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                LiveFloatWindow liveFloatWindowLJIIJ;
                int width;
                InterfaceC1452640nnP interfaceC1452640nnP;
                LiveFloatWindow liveFloatWindowLJIIJ2;
                LiveFloatView floatView;
                LiveFloatWindow liveFloatWindowLJIIJ3;
                LiveFloatView floatView2;
                LiveFloatWindow liveFloatWindowLJIIJ4;
                View view;
                boolean z;
                int iLJIIJ;
                LiveFloatWindow liveFloatWindowLJIIJ5;
                LiveFloatWindow liveFloatWindow2 = liveFloatWindow;
                int x = 0;
                if (liveFloatWindow2 != null) {
                    C1452540nnF c1452540nnF = this;
                    if (Intrinsics.areEqual(c1452540nnF.LJII, c1452540nnF.LJIIJJI)) {
                        return;
                    }
                    int screenWidth = UIUtils.getScreenWidth(C1621630sBy.LJI());
                    int screenHeight = UIUtils.getScreenHeight(C1621630sBy.LJI());
                    int width2 = (screenWidth - liveFloatWindow2.getView().getWidth()) - UtilityKotlinExtentionsKt.LJIIJ(10);
                    if (liveFloatWindow2.getFloatView().getX() > width2) {
                        liveFloatWindow2.getFloatView().updateX(width2);
                        z = true;
                    } else {
                        z = false;
                    }
                    if (screenHeight > screenWidth) {
                        iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(40);
                    } else {
                        iLJIIJ = UtilityKotlinExtentionsKt.LJIIJ(10);
                    }
                    int height = (screenHeight - liveFloatWindow2.getView().getHeight()) - iLJIIJ;
                    if (liveFloatWindow2.getFloatView().getY() > height) {
                        liveFloatWindow2.getFloatView().updateY(height);
                    } else if (z) {
                    }
                    InterfaceC1452640nnP interfaceC1452640nnP2 = c1452540nnF.LJI.get("control_view");
                    if (interfaceC1452640nnP2 != null) {
                        liveFloatWindowLJIIJ5 = interfaceC1452640nnP2.LJIIJ();
                    } else {
                        liveFloatWindowLJIIJ5 = null;
                    }
                    C1452540nnF.LIZLLL(liveFloatWindow2, liveFloatWindowLJIIJ5, -c1452540nnF.LJI());
                }
                InterfaceC1452640nnP interfaceC1452640nnP3 = this.LJI.get("control_view");
                if (interfaceC1452640nnP3 != null && (liveFloatWindowLJIIJ = interfaceC1452640nnP3.LJIIJ()) != null && liveFloatWindowLJIIJ.isShowing()) {
                    int screenWidth2 = UIUtils.getScreenWidth(C1621630sBy.LJI());
                    InterfaceC1452640nnP interfaceC1452640nnP4 = this.LJI.get("control_view");
                    if (interfaceC1452640nnP4 != null && (liveFloatWindowLJIIJ4 = interfaceC1452640nnP4.LJIIJ()) != null && (view = liveFloatWindowLJIIJ4.getView()) != null) {
                        width = view.getWidth();
                    } else {
                        width = 0;
                    }
                    int iLJIIJ2 = (screenWidth2 - width) - UtilityKotlinExtentionsKt.LJIIJ(10);
                    InterfaceC1452640nnP interfaceC1452640nnP5 = this.LJI.get("control_view");
                    if (interfaceC1452640nnP5 != null && (liveFloatWindowLJIIJ3 = interfaceC1452640nnP5.LJIIJ()) != null && (floatView2 = liveFloatWindowLJIIJ3.getFloatView()) != null) {
                        x = floatView2.getX();
                    }
                    if (x > iLJIIJ2 && (interfaceC1452640nnP = this.LJI.get("control_view")) != null && (liveFloatWindowLJIIJ2 = interfaceC1452640nnP.LJIIJ()) != null && (floatView = liveFloatWindowLJIIJ2.getFloatView()) != null) {
                        floatView.updateX(iLJIIJ2);
                    }
                }
            }
        }, 0L);
    }

    public final void LJIIJ(Command cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        if (Intrinsics.areEqual(this.LJII, this.LJIIJJI)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("stateMachine is destroy, cmd=");
            sb.append(cmd);
            ALogger.e("GameUiStateMachine", StringBuilderCache.release(sb));
            return;
        }
        cmd.setCurrentState(this.LJII);
        this.LJII.LIZJ(cmd);
    }

    public final void LJIIIIZZ(String tag, InterfaceC1452640nnP window) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Intrinsics.checkNotNullParameter(window, "window");
        if (!this.LJI.containsKey(tag)) {
            this.LJI.put(tag, window);
            window.onRegister();
        }
    }

    public final void LIZJ(LiveFloatWindow liveFloatWindow, int i) {
        LiveFloatWindow liveFloatWindowLJIIJ;
        InterfaceC1452640nnP interfaceC1452640nnP = this.LJI.get("control_view");
        if (interfaceC1452640nnP != null && (liveFloatWindowLJIIJ = interfaceC1452640nnP.LJIIJ()) != null && liveFloatWindowLJIIJ.isShowing() && liveFloatWindow != null && liveFloatWindow.isShowing()) {
            float x = liveFloatWindowLJIIJ.getFloatView().getX();
            float y = liveFloatWindowLJIIJ.getFloatView().getY();
            liveFloatWindow.getFloatView().updateX((int) (x + i));
            liveFloatWindow.getFloatView().updateY((int) (y + 0));
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /* JADX WARN: Removed duplicated region for block: B:11:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:51:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIZ(java.lang.Boolean r4, java.lang.String r5) {
        /*
            r3 = this;
            java.lang.String r0 = "windowTag"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.util.LinkedHashMap<java.lang.String, X.0nnP> r0 = r3.LJI
            boolean r0 = r0.containsKey(r5)
            if (r0 == 0) goto L1e
            java.util.LinkedHashMap<java.lang.String, X.0nnP> r0 = r3.LJI
            java.lang.Object r0 = r0.get(r5)
            X.0nnP r0 = (X.InterfaceC1452640nnP) r0
            r1 = 1
            if (r0 == 0) goto L1f
            boolean r0 = r0.isShowing()
            if (r0 != r1) goto L1f
        L1e:
            return
        L1f:
            int r0 = r5.hashCode()
            java.lang.String r2 = "open"
            r1 = 0
            switch(r0) {
                case -1622908857: goto L57;
                case -1283337053: goto L66;
                case 997561073: goto L75;
                case 1349587470: goto L84;
                case 2100296770: goto L93;
                default: goto L29;
            }
        L29:
            java.lang.String r0 = "unknown"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
        L2f:
            java.lang.Object r1 = r0.getFirst()
            java.lang.String r1 = (java.lang.String) r1
            java.lang.Object r0 = r0.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            X.C1456350ntO.LJIIIZ(r1, r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 == 0) goto La2
            r3.LJII()
            java.util.LinkedHashMap<java.lang.String, X.0nnP> r0 = r3.LJI
            java.lang.Object r0 = r0.get(r5)
            X.0nnP r0 = (X.InterfaceC1452640nnP) r0
            if (r0 == 0) goto L1e
            r0.show()
            return
        L57:
            java.lang.String r0 = "control_view"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L29
            java.lang.String r0 = "control_page"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            goto L2f
        L66:
            java.lang.String r0 = "msg_view"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L29
            java.lang.String r0 = "default"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            goto L2f
        L75:
            java.lang.String r0 = "game_promote_view"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L29
            java.lang.String r0 = "promote_page"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            goto L2f
        L84:
            java.lang.String r0 = "tray_view"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L29
            java.lang.String r0 = "stick_edge"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r0, r1)
            goto L2f
        L93:
            java.lang.String r0 = "link_mic_view"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L29
            java.lang.String r0 = "micro_page"
            kotlin.Pair r0 = kotlin.TuplesKt.to(r2, r0)
            goto L2f
        La2:
            java.util.LinkedHashMap<java.lang.String, X.0nnP> r0 = r3.LJI
            java.util.Set r0 = r0.entrySet()
            java.util.Iterator r2 = r0.iterator()
        Lac:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto Ld1
            java.lang.Object r1 = r2.next()
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1
            java.lang.Object r0 = r1.getKey()
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            boolean r0 = android.text.TextUtils.equals(r0, r5)
            if (r0 != 0) goto Ld1
            java.lang.Object r0 = r1.getValue()
            X.0nnP r0 = (X.InterfaceC1452640nnP) r0
            boolean r0 = r0.isShowing()
            if (r0 == 0) goto Lac
            return
        Ld1:
            r3.LJII()
            java.util.LinkedHashMap<java.lang.String, X.0nnP> r0 = r3.LJI
            java.lang.Object r0 = r0.get(r5)
            X.0nnP r0 = (X.InterfaceC1452640nnP) r0
            if (r0 == 0) goto L1e
            r0.show()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1452540nnF.LJIIIZ(java.lang.Boolean, java.lang.String):void");
    }

    public static void LIZLLL(LiveFloatWindow liveFloatWindow, LiveFloatWindow liveFloatWindow2, int i) {
        if (liveFloatWindow != null && liveFloatWindow.isShowing() && liveFloatWindow2 != null && liveFloatWindow2.isShowing()) {
            float x = liveFloatWindow.getFloatView().getX();
            float y = liveFloatWindow.getFloatView().getY();
            liveFloatWindow2.getFloatView().updateX((int) (x + i));
            liveFloatWindow2.getFloatView().updateY((int) (y + 0));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x0192 A[PHI: r3
      0x0192: PHI (r3v4 int) = (r3v3 int), (r3v6 int) binds: [B:76:0x018d, B:78:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIL(int r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 589
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1452540nnF.LJIIL(int, int, boolean):void");
    }

    public static void LJIIJJI(C1452540nnF c1452540nnF, C1452550nnG c1452550nnG, Command command, int i) {
        boolean z;
        if ((i & 2) != 0) {
            command = null;
        }
        if ((i & 4) != 0) {
            z = true;
        } else {
            z = false;
        }
        c1452540nnF.getClass();
        final ALambdaS304S0300000_30 aLambdaS304S0300000_30 = new ALambdaS304S0300000_30(c1452550nnG, command, c1452540nnF, 0);
        if (z) {
            c1452540nnF.LIZ.post(new Runnable(aLambdaS304S0300000_30) { // from class: X.0nnQ
                public CallbackRunnable _d_p;
                public final /* synthetic */ Function0 a;

                {
                    Intrinsics.checkNotNullParameter(aLambdaS304S0300000_30, "function");
                    this.a = aLambdaS304S0300000_30;
                }

                @Override // java.lang.Runnable
                public final /* synthetic */ void run() {
                    this.a.invoke();
                }
            });
        } else {
            aLambdaS304S0300000_30.invoke();
        }
    }
}
