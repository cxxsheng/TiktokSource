package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.bgbroadcast.game.Command;
import com.bytedance.android.livesdk.floatwindow.LiveFloatWindow;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0nn2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1452410nn2 extends C1452490nnA implements InterfaceC1452640nnP, InterfaceC1452670nnS {
    public final C1452540nnF a;
    public C1452730nnY b;

    @Override // X.InterfaceC1452640nnP
    public final boolean LJI() {
        return true;
    }

    @Override // X.InterfaceC1452640nnP
    public final LiveFloatWindow LJIIJ() {
        return null;
    }

    @Override // X.InterfaceC1452640nnP
    public final boolean isShowing() {
        return false;
    }

    @Override // X.InterfaceC1452640nnP
    public final void dismiss() {
        C1452730nnY c1452730nnY = this.b;
        if (c1452730nnY != null) {
            c1452730nnY.dismiss();
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void hide() {
        C1452730nnY c1452730nnY = this.b;
        if (c1452730nnY != null) {
            c1452730nnY.LIZ();
        }
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void onDestroyed() {
        C1452730nnY c1452730nnY = this.b;
        if (c1452730nnY != null) {
            c1452730nnY.dismiss();
        }
    }

    @Override // X.InterfaceC1452640nnP
    public final void onRegister() {
        C1452540nnF c1452540nnF = this.a;
        if (c1452540nnF != null) {
            c1452540nnF.LIZ(this);
        }
    }

    @Override // X.InterfaceC1452670nnS
    public final int LJFF() {
        C1452730nnY c1452730nnY = this.b;
        if (c1452730nnY != null) {
            return c1452730nnY.LJIIIIZZ - c1452730nnY.LJII;
        }
        return 0;
    }

    @Override // X.InterfaceC1452640nnP
    public final int getWidth() {
        View view;
        C1452730nnY c1452730nnY = this.b;
        if (c1452730nnY != null && (view = c1452730nnY.getView()) != null) {
            return view.getWidth();
        }
        return 0;
    }

    @Override // X.InterfaceC1452640nnP
    public final void show() {
        C1452730nnY c1452730nnY = this.b;
        if (c1452730nnY != null && c1452730nnY.getX() < (-c1452730nnY.LJII)) {
            c1452730nnY.LIZIZ(c1452730nnY, c1452730nnY.getX(), -c1452730nnY.LJII, true);
        }
        C1456350ntO.LJIIL("tray_view");
    }

    public final void LJIIZILJ() {
        int y;
        LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
        InterfaceC1452640nnP interfaceC1452640nnP;
        LiveFloatWindow liveFloatWindowLJIIJ;
        C1452540nnF c1452540nnF = this.a;
        if (c1452540nnF != null && (linkedHashMap = c1452540nnF.LJI) != null && (interfaceC1452640nnP = linkedHashMap.get("control_view")) != null && (liveFloatWindowLJIIJ = interfaceC1452640nnP.LJIIJ()) != null) {
            y = liveFloatWindowLJIIJ.getY();
        } else {
            y = 0;
        }
        C1452730nnY c1452730nnY = this.b;
        if (c1452730nnY != null) {
            Integer numValueOf = Integer.valueOf(c1452730nnY.LJIIIIZZ);
            Intrinsics.checkNotNull(numValueOf);
            c1452730nnY.updateY(y - numValueOf.intValue());
        }
        C1452730nnY c1452730nnY2 = this.b;
        if (c1452730nnY2 != null && c1452730nnY2.getX() < (-c1452730nnY2.LJII)) {
            c1452730nnY2.LIZIZ(c1452730nnY2, c1452730nnY2.getX(), 0 - c1452730nnY2.LJII, true);
        }
        C1456350ntO.LJIIL("tray_view");
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LIZIZ(Command cmd) {
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        super.LIZIZ(cmd);
        if (C1452430nn4.LIZ[cmd.ordinal()] == 1) {
            LJIILL(cmd);
            LJIIZILJ();
        }
    }

    @Override // X.InterfaceC1452670nnS
    public final void LJIILL(Command cmd) {
        C1452100nmX c1452100nmX;
        C1452730nnY c1452730nnY;
        C1452730nnY c1452730nnY2;
        Intrinsics.checkNotNullParameter(cmd, "cmd");
        Object param = cmd.getParam();
        if ((param instanceof C1452100nmX) && (c1452100nmX = (C1452100nmX) param) != null && (c1452730nnY = this.b) != null) {
            int[] iArr = new int[2];
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(c1452730nnY.getContentView(), iArr);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(c1452730nnY.getContentView(), new int[2]);
            if (((c1452100nmX.LIZ && ((-iArr[0]) + c1452100nmX.LIZIZ == C1621630sBy.LIZJ(40.0f) || iArr[0] > 0)) || (!c1452100nmX.LIZ && iArr[0] < 0)) && (c1452730nnY2 = this.b) != null) {
                int i = c1452100nmX.LIZIZ;
                if (i > 0) {
                    c1452730nnY2.updateX(c1452730nnY2.getX() - i);
                } else {
                    c1452730nnY2.updateX(c1452730nnY2.getX() + c1452730nnY2.LJII);
                }
                c1452730nnY2.LJII = i;
            }
        }
    }

    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LJIILIIL(C1452550nnG currentState, C1452550nnG newState) {
        C1452730nnY c1452730nnY;
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        Intrinsics.checkNotNullParameter(newState, "newState");
        super.LJIILIIL(currentState, newState);
        if (Intrinsics.areEqual(currentState.LIZ, "snappedState") && (c1452730nnY = this.b) != null) {
            c1452730nnY.LIZ();
        }
    }

    public C1452410nn2(FragmentActivity context, C1452540nnF c1452540nnF) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = c1452540nnF;
        if (this.b == null) {
            View viewInflate = LayoutInflater.from(C1621630sBy.LJI()).inflate(R.layout.__res_0x7f0d427d, (ViewGroup) null);
            Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
            viewInflate.setClickable(false);
            Context applicationContext = C1621630sBy.LJI().getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(applicationContext, "getApplicationContext(...)");
            this.b = new C1452730nnY(applicationContext, viewInflate);
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // X.C1452490nnA, X.InterfaceC1452630nnO
    public final void LJIILJJIL(C1452550nnG oldState, C1452550nnG currentState) {
        C1452730nnY c1452730nnY;
        C1452730nnY c1452730nnY2;
        C1452730nnY c1452730nnY3;
        View view;
        Intrinsics.checkNotNullParameter(oldState, "oldState");
        Intrinsics.checkNotNullParameter(currentState, "currentState");
        super.LJIILJJIL(oldState, currentState);
        String str = currentState.LIZ;
        switch (str.hashCode()) {
            case -1611014101:
                if (str.equals("floatingState") && Intrinsics.areEqual(oldState.LIZ, "hiddenState") && (c1452730nnY3 = this.b) != null && (view = c1452730nnY3.getView()) != null) {
                    TimonTransmit.android_view_View_post(view, new Runnable() { // from class: X.0nn3
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            C1452540nnF c1452540nnF;
                            LinkedHashMap<String, InterfaceC1452640nnP> linkedHashMap;
                            InterfaceC1452640nnP interfaceC1452640nnP;
                            LiveFloatWindow liveFloatWindowLJIIJ;
                            View view2;
                            int height;
                            C1452410nn2 c1452410nn2 = this.a;
                            C1452730nnY c1452730nnY4 = c1452410nn2.b;
                            if (c1452730nnY4 != null && (c1452540nnF = c1452410nn2.a) != null && (linkedHashMap = c1452540nnF.LJI) != null && (interfaceC1452640nnP = linkedHashMap.get("control_view")) != null && (liveFloatWindowLJIIJ = interfaceC1452640nnP.LJIIJ()) != null && (view2 = liveFloatWindowLJIIJ.getView()) != null && 1 <= (height = view2.getHeight()) && height < c1452730nnY4.LJI) {
                                c1452730nnY4.LJIIIIZZ = (c1452730nnY4.LJI - height) / 2;
                            }
                        }
                    });
                    break;
                }
                break;
            case -1325719369:
                if (str.equals("destroyState") && (c1452730nnY2 = this.b) != null) {
                    c1452730nnY2.dismiss();
                    break;
                }
                break;
            case -854904569:
                if (str.equals("hiddenState") && (c1452730nnY = this.b) != null) {
                    c1452730nnY.LIZ();
                    break;
                }
                break;
            case -576980340:
                if (str.equals("snappedState")) {
                    LJIIZILJ();
                    C1456350ntO.LJIIIZ("stick_edge", null);
                    break;
                }
                break;
        }
    }
}
