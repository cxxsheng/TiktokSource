package com.bytedance.android.live.core.widget.bubble;

import X.C0OA0;
import X.C0OAP;
import X.C1254800ieJ;
import X.C1261570ipE;
import X.C618950O9i;
import X.C851540XLx;
import X.InterfaceC619120O9z;
import X.RunnableC619110O9y;
import Y.ACListenerS40S0100000_2;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdk.popup.manager.LivePopupWindow;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* loaded from: classes7.dex */
public final class LiveBubbleView extends LivePopupWindow {
    public int LJI;
    public float LJII;
    public float LJIIIIZZ;
    public final int LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public boolean LJIILIIL;
    public int LJIILJJIL;
    public int LJIILL;
    public final long LJIILLIIL;
    public final int LJIIZILJ;
    public final int LJIJ;
    public final boolean LJIJI;
    public boolean LJIJJ;
    public C618950O9i LJIJJLI;
    public C0OAP LJIL;
    public boolean LJJ;
    public int LJJI;
    public AnimatorSet LJJIFFI;
    public final Activity LJJII;
    public final View LJJIII;
    public final C0OA0 LJJIIJ;
    public final InterfaceC619120O9z LJJIIJZLJL;
    public final RunnableC619110O9y LJJIIZ;

    public final int LJI() {
        LJII();
        return getContentView().getMeasuredWidth();
    }

    @Override // com.bytedance.android.livesdk.popup.manager.LivePopupWindow, android.widget.PopupWindow
    public final void dismiss() {
        if (!this.LJJ) {
            LJFF(false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJJIIZ);
            this.LJIILJJIL = 0;
            this.LJIILL = 0;
        }
    }

    public final void LJII() {
        int i = this.LJIIZILJ;
        if (i != 0 && this.LJIJ != 0) {
            getContentView().measure(View.MeasureSpec.makeMeasureSpec(i, 1073741824), View.MeasureSpec.makeMeasureSpec(this.LJIJ, 1073741824));
            return;
        }
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final void LJIIIIZZ() {
        AnimatorSet animatorSet = this.LJJIFFI;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.LJJIFFI;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LJJIFFI = null;
        if (!this.LJJII.isFinishing() && isShowing()) {
            try {
                LJ(this);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.co.w.bub.liv239", "odes", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
    }

    public static class Builder {
        public final Activity LIZ;
        public int LIZIZ;
        public boolean LIZJ;
        public int LIZLLL;
        public int LJ;
        public long LJFF;
        public boolean LJI;
        public View LJII;
        public int LJIIIIZZ;
        public int LJIIIZ;
        public String LJIIJ;
        public int LJIIJJI;
        public float LJIIL;
        public final float LJIILIIL;
        public int LJIILJJIL;
        public InterfaceC619120O9z LJIILL;
        public C0OA0 LJIILLIIL;
        public boolean LJIIZILJ;
        public float LJIJ;
        public boolean LJIJI;
        public boolean LJIJJ;
        public final boolean LJIJJLI;
        public final float LJIL;
        public final int LJJ;
        public final int LJJI;

        public final Builder setNeedArrow(boolean z) {
            this.LJIIZILJ = z;
            return this;
        }

        public final Builder setPadding(float f) {
            this.LJIJ = f;
            return this;
        }

        public final void LIZ(int i) {
            this.LJIIIIZZ = i + ((int) UIUtils.dip2Px(this.LIZ, 14.0f));
        }

        public Builder(Activity activity) {
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.LIZ = activity;
            this.LIZJ = true;
            this.LJFF = 5000L;
            this.LJI = true;
            this.LJIIJ = "";
            this.LJIIL = 197.0f;
            this.LJIILIIL = 13.0f;
            this.LJIIZILJ = true;
            this.LJIJ = 12.0f;
            this.LJIJI = true;
            this.LJIJJLI = true;
            this.LJIL = UIUtils.dip2Px(activity, 8.0f);
            this.LJJ = (int) UIUtils.dip2Px(activity, 56.0f);
            this.LJJI = (int) UIUtils.dip2Px(activity, 7.0f);
        }
    }

    public static void LJ(LivePopupWindow livePopupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(livePopupWindow);
        }
        super.dismiss();
    }

    public final void LJFF(final boolean z) {
        final C618950O9i c618950O9i = this.LJIJJLI;
        if (c618950O9i == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i = null;
        }
        if (!z) {
            this.LJJ = true;
        }
        this.LJJIFFI = new AnimatorSet();
        TimonTransmit.android_view_View_post(c618950O9i, new Runnable() { // from class: X.0O9w
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:128:0x023b  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
            /* JADX WARN: Removed duplicated region for block: B:19:0x0052  */
            /* JADX WARN: Removed duplicated region for block: B:200:0x034c  */
            /* JADX WARN: Removed duplicated region for block: B:201:0x0350  */
            /* JADX WARN: Removed duplicated region for block: B:202:0x0354  */
            /* JADX WARN: Removed duplicated region for block: B:203:0x0358  */
            /* JADX WARN: Removed duplicated region for block: B:204:0x035c  */
            /* JADX WARN: Removed duplicated region for block: B:205:0x0360  */
            /* JADX WARN: Removed duplicated region for block: B:206:0x0364  */
            /* JADX WARN: Removed duplicated region for block: B:207:0x0368  */
            /* JADX WARN: Removed duplicated region for block: B:208:0x036c  */
            /* JADX WARN: Removed duplicated region for block: B:209:0x036f  */
            /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
            /* JADX WARN: Removed duplicated region for block: B:232:? A[RETURN, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:25:0x0073  */
            /* JADX WARN: Removed duplicated region for block: B:28:0x0086  */
            /* JADX WARN: Removed duplicated region for block: B:31:0x009b  */
            /* JADX WARN: Removed duplicated region for block: B:34:0x00ae  */
            /* JADX WARN: Removed duplicated region for block: B:37:0x00c2  */
            /* JADX WARN: Removed duplicated region for block: B:40:0x00d6  */
            /* JADX WARN: Removed duplicated region for block: B:43:0x00ea  */
            /* JADX WARN: Removed duplicated region for block: B:46:0x00fe  */
            /* JADX WARN: Removed duplicated region for block: B:49:0x010c  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x0152  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x016b  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 1054
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC619090O9w.run():void");
            }
        });
    }

    public final void LJIIIZ(View view) {
        C618950O9i c618950O9i = new C618950O9i(this.LJJII);
        this.LJIJJLI = c618950O9i;
        c618950O9i.setBackgroundColor(0);
        C618950O9i c618950O9i2 = this.LJIJJLI;
        C618950O9i c618950O9i3 = null;
        if (c618950O9i2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i2 = null;
        }
        c618950O9i2.addView(view);
        C618950O9i c618950O9i4 = this.LJIJJLI;
        if (c618950O9i4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i4 = null;
        }
        c618950O9i4.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        C618950O9i c618950O9i5 = this.LJIJJLI;
        if (c618950O9i5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c618950O9i5, marginLayoutParams);
        C618950O9i c618950O9i6 = this.LJIJJLI;
        if (c618950O9i6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i6 = null;
        }
        c618950O9i6.setVisibility(8);
        if (this.LJIIIZ != 0) {
            C618950O9i c618950O9i7 = this.LJIJJLI;
            if (c618950O9i7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618950O9i7 = null;
            }
            c618950O9i7.setMBgColor(this.LJIIIZ);
        }
        C618950O9i c618950O9i8 = this.LJIJJLI;
        if (c618950O9i8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i8 = null;
        }
        c618950O9i8.setMNeedPath(this.LJIIJ);
        C618950O9i c618950O9i9 = this.LJIJJLI;
        if (c618950O9i9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i9 = null;
        }
        c618950O9i9.setMNeedArrow(this.LJIJI);
        C618950O9i c618950O9i10 = this.LJIJJLI;
        if (c618950O9i10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i10 = null;
        }
        c618950O9i10.setMNeedPressFade(false);
        C618950O9i c618950O9i11 = this.LJIJJLI;
        if (c618950O9i11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i11 = null;
        }
        c618950O9i11.setMNeedShadow(this.LJIIL);
        C618950O9i c618950O9i12 = this.LJIJJLI;
        if (c618950O9i12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i12 = null;
        }
        c618950O9i12.setMShadowColor(0);
        C618950O9i c618950O9i13 = this.LJIJJLI;
        if (c618950O9i13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618950O9i13 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c618950O9i13, new ACListenerS40S0100000_2(this, 312));
        C618950O9i c618950O9i14 = this.LJIJJLI;
        if (c618950O9i14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
        } else {
            c618950O9i3 = c618950O9i14;
        }
        setContentView(c618950O9i3);
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX WARN: Removed duplicated region for block: B:57:0x015a  */
    /* JADX WARN: Type inference failed for: r0v24, types: [X.0O9y] */
    /* JADX WARN: Type inference failed for: r15v1, types: [X.0OAP, android.widget.TextView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public LiveBubbleView(com.bytedance.android.live.core.widget.bubble.LiveBubbleView.Builder r23) {
        /*
            Method dump skipped, instructions count: 545
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.widget.bubble.LiveBubbleView.<init>(com.bytedance.android.live.core.widget.bubble.LiveBubbleView$Builder):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:64:0x01a7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIJJI(android.view.View r14, int r15, boolean r16) {
        /*
            Method dump skipped, instructions count: 433
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.core.widget.bubble.LiveBubbleView.LJIIJJI(android.view.View, int, boolean):void");
    }

    public final void LJIIJ(View view, int i, float f, int i2) {
        if (i == 48 || i == 80) {
            this.LJIILJJIL = i2;
        }
        this.LJII = f;
        LJIIJJI(view, i, false);
    }

    @Override // com.bytedance.android.livesdk.popup.manager.LivePopupWindow, android.widget.PopupWindow
    public final void showAtLocation(View parent, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZLLL(this, parent, i, i2, i3);
            } else {
                ModalEventMonitor.record(2, LiveBubbleView.class.getName());
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZJ(this, parent);
                }
                LIZLLL(this, parent, i, i2, i3);
                PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
            }
            LJFF(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.co.w.bub.liv239", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(LivePopupWindow livePopupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(livePopupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(livePopupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(livePopupWindow);
        }
        super.showAtLocation(view, i, i2, i3);
        C1254800ieJ.LIZ(livePopupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(livePopupWindow, view);
    }
}
