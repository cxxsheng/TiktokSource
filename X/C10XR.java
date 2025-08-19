package X;

import Y.ACListenerS41S0100000_3;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.Point;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.common.utility.reflect.ReflectUtils;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Deprecated;
import kotlin.ReplaceWith;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

@Deprecated(message = "Use DuxPopover instead.", replaceWith = @ReplaceWith(expression = "DuxPopover", imports = {"com.bytedance.dux.popover.DuxPopover"}))
/* renamed from: X.10XR, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10XR extends PopupWindow {
    public static final C19303110Xa LJJIIZI = new Object() { // from class: X.10Xa
    };
    public static boolean LJJIJ;
    public int LIZ;
    public float LIZIZ;
    public float LIZJ;
    public final int LIZLLL;
    public final int LJ;
    public final boolean LJFF;
    public final boolean LJI;
    public boolean LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public final long LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public boolean LJIILIIL;
    public boolean LJIILJJIL;
    public final boolean LJIILL;
    public final boolean LJIILLIIL;
    public final float LJIIZILJ;
    public final boolean LJIJ;
    public C618970O9k LJIJI;
    public DmtTextView LJIJJ;
    public boolean LJIJJLI;
    public int LJIL;
    public AnimatorSet LJJ;
    public final Activity LJJI;
    public final View LJJIFFI;
    public final InterfaceC1649706Rg LJJII;
    public final InterfaceC1070660drJ LJJIII;
    public final InterfaceC1365760lXH LJJIIJ;
    public InterfaceC1669760tRb<Point> LJJIIJZLJL;
    public final C10XX LJJIIZ;

    public static int LJII(int i) {
        if (i == 3) {
            return 2;
        }
        if (i == 5) {
            return 1;
        }
        if (i != 48) {
            return i == 80 ? 0 : 1;
        }
        return 3;
    }

    public final int LJFF() {
        LJIIIZ();
        return getContentView().getMeasuredHeight();
    }

    public final int LJI() {
        LJIIIZ();
        return getContentView().getMeasuredWidth();
    }

    public final void LJIIIZ() {
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final int LJ() {
        LJIIIZ();
        int measuredWidth = getContentView().getMeasuredWidth();
        C618970O9k c618970O9k = this.LJIJI;
        if (c618970O9k == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k = null;
        }
        return measuredWidth - (c618970O9k.getPADDING() * 4);
    }

    public final boolean LJIIIIZZ() {
        try {
            Object objInvokeMethod = ReflectUtils.invokeMethod(PopupWindow.class, "hasDecorView", this);
            Intrinsics.checkNotNull(objInvokeMethod, "null cannot be cast to non-null type kotlin.Boolean");
            return ((Boolean) objInvokeMethod).booleanValue();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.bub1.dmt2", "hadec2", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.log("DmtBubbleView", "hasDecor failed.");
            return false;
        }
    }

    public final void LJIIJ() {
        AnimatorSet animatorSet = this.LJJ;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
        }
        AnimatorSet animatorSet2 = this.LJJ;
        if (animatorSet2 != null) {
            animatorSet2.cancel();
        }
        this.LJJ = null;
        if ((this.LJJI.isFinishing() || !isShowing()) && !LJJIJ) {
            return;
        }
        try {
            LIZIZ(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.bub1.dmt2", "for2dis", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(", dismiss(), isShowing: ");
        sb.append(isShowing());
        sb.append(", hasDecorView: ");
        sb.append(LJIIIIZZ());
        CrashlyticsWrapper.log("DmtBubbleView", StringBuilderCache.release(sb));
        if (!this.LJIJJLI) {
            LIZJ(false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJJIIZ);
            this.LJIIIIZZ = 0;
            this.LJIIIZ = 0;
        }
    }

    public final void LIZLLL() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this);
        sb.append(", dismissDirectly(), isShowing:");
        sb.append(isShowing());
        sb.append(", hasDecorView: ");
        sb.append(LJIIIIZZ());
        CrashlyticsWrapper.log("DmtBubbleView", StringBuilderCache.release(sb));
        if (!this.LJIJJLI) {
            C618970O9k c618970O9k = this.LJIJI;
            if (c618970O9k == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618970O9k = null;
            }
            c618970O9k.setVisibility(8);
            LJIIJ();
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJJIIZ);
            this.LJIIIIZZ = 0;
            this.LJIIIZ = 0;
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
        final C618970O9k c618970O9k = this.LJIJI;
        if (c618970O9k == null) {
            return;
        }
        if (!z) {
            this.LJIJJLI = true;
        }
        this.LJJ = new AnimatorSet();
        TimonTransmit.android_view_View_post(c618970O9k, new Runnable() { // from class: X.0lRU
            public CallbackRunnable _d_p;

            /* JADX WARN: Removed duplicated region for block: B:108:0x0209  */
            /* JADX WARN: Removed duplicated region for block: B:13:0x0035  */
            /* JADX WARN: Removed duplicated region for block: B:160:0x02e6  */
            /* JADX WARN: Removed duplicated region for block: B:161:0x02ea  */
            /* JADX WARN: Removed duplicated region for block: B:162:0x02ee  */
            /* JADX WARN: Removed duplicated region for block: B:163:0x02f2  */
            /* JADX WARN: Removed duplicated region for block: B:164:0x02f6  */
            /* JADX WARN: Removed duplicated region for block: B:165:0x02fa  */
            /* JADX WARN: Removed duplicated region for block: B:166:0x02fe  */
            /* JADX WARN: Removed duplicated region for block: B:167:0x0302  */
            /* JADX WARN: Removed duplicated region for block: B:168:0x0306  */
            /* JADX WARN: Removed duplicated region for block: B:169:0x0309  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x003a  */
            /* JADX WARN: Removed duplicated region for block: B:192:? A[RETURN, SYNTHETIC] */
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
            /* JADX WARN: Removed duplicated region for block: B:70:0x0154  */
            /* JADX WARN: Removed duplicated region for block: B:73:0x016d  */
            @Override // java.lang.Runnable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void run() {
                /*
                    Method dump skipped, instructions count: 952
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1362170lRU.run():void");
            }
        });
    }

    public final void LJIIJJI(View view) {
        C618970O9k c618970O9k = new C618970O9k(this.LJJI);
        this.LJIJI = c618970O9k;
        c618970O9k.setBackgroundColor(0);
        C618970O9k c618970O9k2 = this.LJIJI;
        C618970O9k c618970O9k3 = null;
        if (c618970O9k2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k2 = null;
        }
        c618970O9k2.addView(view);
        C618970O9k c618970O9k4 = this.LJIJI;
        if (c618970O9k4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k4 = null;
        }
        c618970O9k4.setGravity(17);
        ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams(-2, -2);
        C618970O9k c618970O9k5 = this.LJIJI;
        if (c618970O9k5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k5 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c618970O9k5, marginLayoutParams);
        C618970O9k c618970O9k6 = this.LJIJI;
        if (c618970O9k6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k6 = null;
        }
        c618970O9k6.setVisibility(8);
        if (this.LIZLLL != 0) {
            C618970O9k c618970O9k7 = this.LJIJI;
            if (c618970O9k7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618970O9k7 = null;
            }
            c618970O9k7.setMBgColor(this.LIZLLL);
        }
        if (this.LJ != 0) {
            C618970O9k c618970O9k8 = this.LJIJI;
            if (c618970O9k8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618970O9k8 = null;
            }
            c618970O9k8.setMBorderColor(this.LJ);
        }
        C618970O9k c618970O9k9 = this.LJIJI;
        if (c618970O9k9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k9 = null;
        }
        c618970O9k9.setMNeedPath(this.LJFF);
        C618970O9k c618970O9k10 = this.LJIJI;
        if (c618970O9k10 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k10 = null;
        }
        c618970O9k10.setMNeedArrow(this.LJIIJJI);
        C618970O9k c618970O9k11 = this.LJIJI;
        if (c618970O9k11 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k11 = null;
        }
        c618970O9k11.setMNeedPressFade(false);
        C618970O9k c618970O9k12 = this.LJIJI;
        if (c618970O9k12 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k12 = null;
        }
        c618970O9k12.setMNeedShadow(this.LJI);
        C618970O9k c618970O9k13 = this.LJIJI;
        if (c618970O9k13 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k13 = null;
        }
        c618970O9k13.setMShadowColor(0);
        C618970O9k c618970O9k14 = this.LJIJI;
        if (c618970O9k14 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k14 = null;
        }
        c618970O9k14.setCornerRadius(this.LJIIZILJ);
        C618970O9k c618970O9k15 = this.LJIJI;
        if (c618970O9k15 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k15 = null;
        }
        c618970O9k15.setMNeedFillet(this.LJIJ);
        C618970O9k c618970O9k16 = this.LJIJI;
        if (c618970O9k16 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k16 = null;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c618970O9k16, new ACListenerS41S0100000_3(this, 445));
        C618970O9k c618970O9k17 = this.LJIJI;
        if (c618970O9k17 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
        } else {
            c618970O9k3 = c618970O9k17;
        }
        setContentView(c618970O9k3);
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    /* JADX WARN: Type inference failed for: r0v40, types: [X.10XX] */
    public C10XR(C1668590tPi builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LJFF = true;
        this.LJIIJ = 5000L;
        this.LJIIJJI = true;
        this.LJIILJJIL = true;
        this.LJIILL = true;
        this.LJIILLIIL = true;
        this.LJIIZILJ = 8.0f;
        Activity activity = builder.LIZ;
        this.LJJI = activity;
        this.LIZ = 0;
        this.LIZJ = builder.LIZIZ;
        int i = builder.LIZJ;
        this.LIZLLL = i;
        int i2 = builder.LIZLLL;
        this.LJ = i2;
        boolean z = builder.LJ;
        this.LJFF = z;
        this.LJII = false;
        this.LJIIIIZZ = builder.LJFF;
        this.LJIIIZ = builder.LJI;
        this.LJIIJ = builder.LJII;
        boolean z2 = builder.LJIIIIZZ;
        View view = builder.LJIIIZ;
        this.LJJIFFI = view;
        String str = builder.LJIIJ;
        int i3 = builder.LJIIJJI;
        float f = builder.LJIIL;
        int i4 = builder.LJIILIIL;
        this.LJJII = builder.LJIILJJIL;
        this.LJJIIJ = builder.LJIILL;
        this.LJJIII = builder.LJIILLIIL;
        this.LJIIJJI = builder.LJIIZILJ;
        this.LJIIL = builder.LJJI;
        float f2 = builder.LJIJ;
        boolean z3 = builder.LJIJI;
        this.LJI = builder.LJIJJ;
        boolean z4 = builder.LJIJJLI;
        this.LJIILL = builder.LJIL;
        this.LJIILLIIL = builder.LJJ;
        this.LJIIZILJ = builder.LJJIFFI;
        this.LJIJ = builder.LJJII;
        UIUtils.dip2Px(activity, 3.0f);
        setWidth(-2);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(z3);
        setClippingEnabled(false);
        setBackgroundDrawable(new ColorDrawable(0));
        setInputMethodMode(1);
        setSoftInputMode(16);
        if (!z2 && view != null) {
            LJIIJJI(view);
            C618970O9k c618970O9k = this.LJIJI;
            if (c618970O9k == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618970O9k = null;
            }
            c618970O9k.setUseDefaultView(false);
        } else {
            DmtTextView dmtTextView = new DmtTextView(activity);
            this.LJIJJ = dmtTextView;
            if (i4 != 0) {
                dmtTextView.setTextColor(i4);
            } else {
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.__res_0x7f062420));
            }
            DmtTextView dmtTextView2 = this.LJIJJ;
            if (dmtTextView2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                dmtTextView2 = null;
            }
            dmtTextView2.setTextSize(1, 13.0f);
            DmtTextView dmtTextView3 = this.LJIJJ;
            if (dmtTextView3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                dmtTextView3 = null;
            }
            dmtTextView3.setTextAlignment(5);
            DmtTextView dmtTextView4 = this.LJIJJ;
            if (dmtTextView4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                dmtTextView4 = null;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(dmtTextView4, new ViewGroup.LayoutParams(-2, -2));
            DmtTextView dmtTextView5 = this.LJIJJ;
            if (dmtTextView5 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                dmtTextView5 = null;
            }
            dmtTextView5.setGravity(17);
            DmtTextView dmtTextView6 = this.LJIJJ;
            if (dmtTextView6 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                dmtTextView6 = null;
            }
            dmtTextView6.setMaxWidth((int) UIUtils.dip2Px(activity, 197.0f));
            DmtTextView dmtTextView7 = this.LJIJJ;
            if (dmtTextView7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                dmtTextView7 = null;
            }
            dmtTextView7.setMaxLines(2);
            DmtTextView dmtTextView8 = this.LJIJJ;
            if (dmtTextView8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                dmtTextView8 = null;
            }
            LJIIJJI(dmtTextView8);
            this.LJII = true;
            if (!TextUtils.isEmpty(str)) {
                DmtTextView dmtTextView9 = this.LJIJJ;
                if (dmtTextView9 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                    dmtTextView9 = null;
                }
                dmtTextView9.setText(str);
            }
            if (i3 != 0) {
                DmtTextView dmtTextView10 = this.LJIJJ;
                if (dmtTextView10 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                    dmtTextView10 = null;
                }
                dmtTextView10.setText(i3);
            }
            if (f != 0.0f) {
                DmtTextView dmtTextView11 = this.LJIJJ;
                if (dmtTextView11 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("mTextView");
                    dmtTextView11 = null;
                }
                dmtTextView11.setTextSize(1, f);
            }
            getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
        }
        if (this.LJII) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(getContentView(), MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
        }
        if (i != 0) {
            C618970O9k c618970O9k2 = this.LJIJI;
            if (c618970O9k2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618970O9k2 = null;
            }
            c618970O9k2.setMBgColor(i);
        }
        if (i2 != 0) {
            C618970O9k c618970O9k3 = this.LJIJI;
            if (c618970O9k3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618970O9k3 = null;
            }
            c618970O9k3.setMBorderColor(i2);
        }
        if (!z4) {
            C618970O9k c618970O9k4 = this.LJIJI;
            if (c618970O9k4 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618970O9k4 = null;
            }
            c618970O9k4.setNeedAddColor(false);
        }
        C618970O9k c618970O9k5 = this.LJIJI;
        if (c618970O9k5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k5 = null;
        }
        c618970O9k5.setMNeedPath(z);
        C618970O9k c618970O9k6 = this.LJIJI;
        if (c618970O9k6 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
            c618970O9k6 = null;
        }
        c618970O9k6.setBubbleOrientation(LJII(this.LIZ));
        if (f2 != 0.0f) {
            C618970O9k c618970O9k7 = this.LJIJI;
            if (c618970O9k7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDmtBubbleLayout");
                c618970O9k7 = null;
            }
            c618970O9k7.setMPadding(f2);
        }
        this.LJJIIZ = new Runnable() { // from class: X.10XX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C10XR c10xr = this.a;
                if (c10xr.LJIILJJIL) {
                    c10xr.LIZJ(false);
                }
            }
        };
    }

    /* JADX WARN: Removed duplicated region for block: B:65:0x021c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIILIIL(android.view.View r13, int r14, boolean r15) {
        /*
            Method dump skipped, instructions count: 580
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10XR.LJIILIIL(android.view.View, int, boolean):void");
    }

    public final void LJIIL(View view, int i, float f, int i2) {
        if (i == 48 || i == 80) {
            this.LJIIIIZZ = i2;
        }
        this.LIZIZ = f;
        LJIILIIL(view, i, false);
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View parent, int i, int i2, int i3) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, parent, i, i2, i3);
            } else {
                ModalEventMonitor.record(2, C10XR.class.getName());
                if (C1261570ipE.LIZIZ()) {
                    C851540XLx.LIZJ(this, parent);
                }
                LIZ(this, parent, i, i2, i3);
                PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
            }
            LIZJ(true);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.ie.dm.ui.bub1.dmt2", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
        }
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
