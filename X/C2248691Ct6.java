package X;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.poi.widget.BubblePopupWindow;
import com.ss.android.ugc.aweme.services.specialplus.PlusStatus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import t.TimonTransmit;

/* renamed from: X.1Ct6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2248691Ct6 implements InterfaceC2248301CsT {
    public BubblePopupWindow a;

    public static InterfaceC2248301CsT LIZ() {
        return (InterfaceC2248301CsT) C2209831BUc.LJIIJ("PUBLISH");
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJIIIIZZ() {
        InterfaceC2248301CsT interfaceC2248301CsTLIZ = LIZ();
        if (interfaceC2248301CsTLIZ != null) {
            interfaceC2248301CsTLIZ.LJIIIIZZ();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final boolean LJIIJ() {
        InterfaceC2248301CsT interfaceC2248301CsTLIZ = LIZ();
        if (interfaceC2248301CsTLIZ != null && interfaceC2248301CsTLIZ.LJIIJ()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2248301CsT
    public final boolean Td() {
        InterfaceC2248301CsT interfaceC2248301CsTLIZ = LIZ();
        if (interfaceC2248301CsTLIZ != null && interfaceC2248301CsTLIZ.Td()) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC2248301CsT
    public final boolean getSpecialPlusPopIsShowing() {
        BubblePopupWindow bubblePopupWindow = this.a;
        if (bubblePopupWindow != null) {
            return bubblePopupWindow.isShowing();
        }
        return false;
    }

    @Override // X.InterfaceC2248301CsT
    public final PlusStatus getSpecialPlusV2Status() {
        PlusStatus specialPlusV2Status;
        InterfaceC2248301CsT interfaceC2248301CsTLIZ = LIZ();
        if (interfaceC2248301CsTLIZ == null || (specialPlusV2Status = interfaceC2248301CsTLIZ.getSpecialPlusV2Status()) == null) {
            return PlusStatus.NONE;
        }
        return specialPlusV2Status;
    }

    @Override // X.InterfaceC2248301CsT
    public final void onDestroy() {
        InterfaceC2248301CsT interfaceC2248301CsTLIZ = LIZ();
        if (interfaceC2248301CsTLIZ != null) {
            interfaceC2248301CsTLIZ.onDestroy();
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void onPause() {
        C1BTA.LIZIZ.LJIILIIL(new Runnable() { // from class: X.1Ct9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                InterfaceC2248301CsT interfaceC2248301CsTLIZ = C2248691Ct6.LIZ();
                if (interfaceC2248301CsTLIZ != null) {
                    interfaceC2248301CsTLIZ.onPause();
                }
            }
        });
    }

    @Override // X.InterfaceC2248301CsT
    public final void onResume() {
        C1BTA.LIZIZ.LJIILIIL(new Runnable() { // from class: X.1CtA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.getClass();
                InterfaceC2248301CsT interfaceC2248301CsTLIZ = C2248691Ct6.LIZ();
                if (interfaceC2248301CsTLIZ != null) {
                    interfaceC2248301CsTLIZ.onResume();
                }
            }
        });
    }

    @Override // X.InterfaceC2248301CsT
    public final void LIZIZ() {
        BubblePopupWindow bubblePopupWindow;
        BubblePopupWindow bubblePopupWindow2 = this.a;
        if (bubblePopupWindow2 != null && bubblePopupWindow2.isShowing() && (bubblePopupWindow = this.a) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(bubblePopupWindow);
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJLLJ(boolean z) {
        InterfaceC2248301CsT interfaceC2248301CsTLIZ = LIZ();
        if (interfaceC2248301CsTLIZ != null) {
            interfaceC2248301CsTLIZ.LJLLJ(false);
        }
        LJLLL(false);
    }

    @Override // X.InterfaceC2248301CsT
    public final void LJLLL(boolean z) {
        InterfaceC2248301CsT interfaceC2248301CsTLIZ = LIZ();
        if (interfaceC2248301CsTLIZ != null) {
            interfaceC2248301CsTLIZ.LJLLL(z);
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void Rd(final String str, final Long l) {
        View viewLJIIJ;
        if (!LJIIJ() && (viewLJIIJ = C2209831BUc.LJIIJ("PUBLISH")) != null) {
            TimonTransmit.android_view_View_post(viewLJIIJ, new Runnable() { // from class: X.1Ct7
                public CallbackRunnable _d_p;
                public final /* synthetic */ InterfaceC1254304ok d = null;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewLJIIJ2 = C2209831BUc.LJIIJ("PUBLISH");
                    if (viewLJIIJ2 != null) {
                        this.a.LIZLLL(viewLJIIJ2, str, l, this.d);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void Sd(final String str, final Long l) {
        View viewLJIIJ;
        if (!Td() && (viewLJIIJ = C2209831BUc.LJIIJ("PUBLISH")) != null) {
            TimonTransmit.android_view_View_post(viewLJIIJ, new Runnable() { // from class: X.1Ct8
                public CallbackRunnable _d_p;
                public final /* synthetic */ InterfaceC1254304ok d = null;

                @Override // java.lang.Runnable
                public final void run() {
                    View viewLJIIJ2 = C2209831BUc.LJIIJ("PUBLISH");
                    if (viewLJIIJ2 != null) {
                        this.a.LIZLLL(viewLJIIJ2, str, l, this.d);
                    }
                }
            });
        }
    }

    @Override // X.InterfaceC2248301CsT
    public final void LIZJ(int i, String str, boolean z) {
        InterfaceC2248301CsT interfaceC2248301CsTLIZ = LIZ();
        if (interfaceC2248301CsTLIZ != null) {
            interfaceC2248301CsTLIZ.LIZJ(i, str, z);
        }
        LJLLL(true);
    }

    public final void LIZLLL(View view, String str, Long l, InterfaceC1254304ok interfaceC1254304ok) {
        Activity activity;
        long jLongValue;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        Context context = view.getContext();
        if ((context instanceof Activity) && (activity = (Activity) context) != null) {
            BubblePopupWindow bubblePopupWindow = new BubblePopupWindow(activity, true);
            this.a = bubblePopupWindow;
            bubblePopupWindow.LIZJ.setText(str);
            BubblePopupWindow bubblePopupWindow2 = this.a;
            if (bubblePopupWindow2 != null) {
                if (l != null) {
                    jLongValue = l.longValue();
                } else {
                    jLongValue = 5000;
                }
                bubblePopupWindow2.LJIILJJIL = jLongValue;
            }
            BubblePopupWindow bubblePopupWindow3 = this.a;
            if (bubblePopupWindow3 != null) {
                bubblePopupWindow3.LJIILIIL = true;
                bubblePopupWindow3.LJIILIIL(true);
            }
            BubblePopupWindow bubblePopupWindow4 = this.a;
            if (bubblePopupWindow4 != null) {
                bubblePopupWindow4.LJIIIIZZ();
            }
            BubblePopupWindow bubblePopupWindow5 = this.a;
            if (bubblePopupWindow5 != null) {
                bubblePopupWindow5.LJIILL(0.0f, 48, view, true);
            }
            BubblePopupWindow bubblePopupWindow6 = this.a;
            if (bubblePopupWindow6 != null) {
                bubblePopupWindow6.LJIJI = interfaceC1254304ok;
            }
        }
    }
}
