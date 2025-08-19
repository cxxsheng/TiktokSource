package X;

import Y.ACListenerS40S0100000_2;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.tools.view.style.StyleTextView;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0OA2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OA2 extends PopupWindow {
    public int LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final int LIZLLL;
    public final boolean LJ;
    public final boolean LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public final long LJIIIZ;
    public final boolean LJIIJ;
    public boolean LJIIJJI;
    public C618930O9g LJIIL;
    public StyleTextView LJIILIIL;
    public boolean LJIILJJIL;
    public int LJIILL;
    public AnimatorSet LJIILLIIL;
    public final Activity LJIIZILJ;
    public final View LJIJ;
    public final C05CJ LJIJI;
    public final C0OA7 LJIJJ;
    public final C0OA6 LJIJJLI;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!this.LJIILJJIL) {
            LIZJ(false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIJJLI);
            this.LJII = 0;
            this.LJIIIIZZ = 0;
        }
    }

    public final void LIZLLL() {
        if (!this.LJIILJJIL) {
            C618930O9g c618930O9g = this.LJIIL;
            if (c618930O9g == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618930O9g = null;
            }
            c618930O9g.setVisibility(8);
            LJ();
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIJJLI);
            this.LJII = 0;
            this.LJIIIIZZ = 0;
        }
    }

    public final void LJ() {
        AnimatorSet animatorSet = this.LJIILLIIL;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.LJIILLIIL;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LJIILLIIL = null;
        if (!this.LJIIZILJ.isFinishing() && isShowing()) {
            LIZIZ(this);
        }
    }

    public static void LIZIZ(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        super.dismiss();
    }

    public final void LIZJ(final boolean z) {
        final C618930O9g c618930O9g = this.LJIIL;
        if (c618930O9g == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g = null;
        }
        if (!z) {
            this.LJIILJJIL = true;
        }
        this.LJIILLIIL = new AnimatorSet();
        TimonTransmit.android_view_View_post(c618930O9g, new Runnable() { // from class: X.0OA3
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:100:0x01f0  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
            /* JADX WARN: Removed duplicated region for block: B:144:0x02b5  */
            /* JADX WARN: Removed duplicated region for block: B:145:0x02b9  */
            /* JADX WARN: Removed duplicated region for block: B:146:0x02bd  */
            /* JADX WARN: Removed duplicated region for block: B:147:0x02c1  */
            /* JADX WARN: Removed duplicated region for block: B:148:0x02c5  */
            /* JADX WARN: Removed duplicated region for block: B:149:0x02c9  */
            /* JADX WARN: Removed duplicated region for block: B:150:0x02cd  */
            /* JADX WARN: Removed duplicated region for block: B:151:0x02d1  */
            /* JADX WARN: Removed duplicated region for block: B:152:0x02d5  */
            /* JADX WARN: Removed duplicated region for block: B:153:0x02d8  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
            /* JADX WARN: Removed duplicated region for block: B:176:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00d6  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x010c  */
            /* JADX WARN: Removed duplicated region for block: B:68:0x014e  */
            /* JADX WARN: Removed duplicated region for block: B:71:0x0167  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 904
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C0OA3.run():void");
            }
        });
    }

    public final void LJFF(View view) {
        C618930O9g c618930O9g = new C618930O9g(this.LJIIZILJ);
        this.LJIIL = c618930O9g;
        c618930O9g.setBackgroundColor(0);
        C618930O9g c618930O9g2 = this.LJIIL;
        C618930O9g c618930O9g3 = null;
        if (c618930O9g2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g2 = null;
        }
        c618930O9g2.addView(view);
        C618930O9g c618930O9g4 = this.LJIIL;
        if (c618930O9g4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g4 = null;
        }
        c618930O9g4.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        C618930O9g c618930O9g5 = this.LJIIL;
        if (c618930O9g5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c618930O9g5, marginLayoutParams);
        C618930O9g c618930O9g6 = this.LJIIL;
        if (c618930O9g6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g6 = null;
        }
        c618930O9g6.setVisibility(8);
        if (this.LIZLLL != 0) {
            C618930O9g c618930O9g7 = this.LJIIL;
            if (c618930O9g7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618930O9g7 = null;
            }
            c618930O9g7.setMBgColor(this.LIZLLL);
        }
        C618930O9g c618930O9g8 = this.LJIIL;
        if (c618930O9g8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g8 = null;
        }
        c618930O9g8.setMNeedPath(this.LJ);
        C618930O9g c618930O9g9 = this.LJIIL;
        if (c618930O9g9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g9 = null;
        }
        c618930O9g9.setMNeedArrow(this.LJIIJ);
        C618930O9g c618930O9g10 = this.LJIIL;
        if (c618930O9g10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g10 = null;
        }
        c618930O9g10.setMNeedPressFade(this.LJFF);
        C618930O9g c618930O9g11 = this.LJIIL;
        if (c618930O9g11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g11 = null;
        }
        c618930O9g11.setMNeedShadow(false);
        C618930O9g c618930O9g12 = this.LJIIL;
        if (c618930O9g12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g12 = null;
        }
        c618930O9g12.setMShadowColor(0);
        C618930O9g c618930O9g13 = this.LJIIL;
        if (c618930O9g13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618930O9g13 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c618930O9g13, new ACListenerS40S0100000_2(this, 4492));
        C618930O9g c618930O9g14 = this.LJIIL;
        if (c618930O9g14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
        } else {
            c618930O9g3 = c618930O9g14;
        }
        setContentView(c618930O9g3);
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
    /* JADX WARN: Type inference failed for: r0v39, types: [X.0OA6] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public C0OA2(X.C0OA4 r20) {
        /*
            Method dump skipped, instructions count: 456
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OA2.<init>(X.0OA4):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:61:0x01c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJI(android.view.View r14, int r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 462
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0OA2.LJI(android.view.View, int, boolean):void");
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View parent, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            LIZ(this, parent, i, i2, i3);
        } else {
            ModalEventMonitor.record(2, C0OA2.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, parent);
            }
            LIZ(this, parent, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        }
        LIZJ(true);
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }
}
