package X;

import Y.ACListenerS40S0100000_2;
import Y.ACListenerS51S0100000_14;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.plugin.PluginResourcesKt;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.livesdk.livecommerce.iron.listheader.entry.IronListHeaderEntryView;
import com.bytedance.android.livesdk.livecommerce.iron.widgets.BubbleLayout;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.heytap.mcssdk.constant.MessageConstant;
import com.ss.android.ugc.aweme.R;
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

/* renamed from: X.0OAI, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OAI extends PopupWindow {
    public static int LJIJJ;
    public BubbleLayout LIZ;
    public final Activity LIZIZ;
    public TextView LIZJ;
    public final boolean LIZLLL;
    public int LJ;
    public int LJFF;
    public boolean LJI;
    public int LJII;
    public int LJIIIIZZ;
    public int LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public int LJIIL;
    public boolean LJIILIIL;
    public long LJIILJJIL;
    public AnimatorSet LJIILL;
    public Runnable LJIILLIIL;
    public final C0OAL LJIIZILJ;
    public long LJIJ;
    public long LJIJI;

    @Override // android.widget.PopupWindow
    public final void dismiss() {
        if (!this.LJIIJ) {
            LIZLLL(this.LJIIJJI, false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIIZILJ);
            this.LJII = 0;
            this.LJIIIIZZ = 0;
        }
        Runnable runnable = this.LJIILLIIL;
        if (runnable != null) {
            runnable.run();
        }
    }

    public static void LIZJ(PopupWindow popupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(popupWindow);
        }
        super.dismiss();
    }

    public final void LJ(View view) {
        BubbleLayout bubbleLayout = new BubbleLayout(this.LIZIZ);
        this.LIZ = bubbleLayout;
        bubbleLayout.setBackgroundColor(0);
        this.LIZ.addView(view);
        this.LIZ.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZ, new ViewGroup.MarginLayoutParams(-2, -2));
        this.LIZ.setVisibility(8);
        int i = this.LJIIL;
        if (i != 0) {
            this.LIZ.setBgColor(i);
        }
        this.LIZ.setNeedPath(this.LJIILIIL);
        this.LIZ.setNeedPressFade(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LIZ, new ACListenerS40S0100000_2(this, 813));
        if (this.LIZLLL) {
            setContentView(this.LIZ);
            return;
        }
        FrameLayout frameLayout = new FrameLayout(this.LIZIZ);
        frameLayout.addView(this.LIZ);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(frameLayout, new ACListenerS51S0100000_14(this, 7));
        setContentView(frameLayout);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0OAL] */
    public C0OAI(Activity activity) {
        super(activity);
        this.LJIILIIL = true;
        this.LJIILJJIL = 7000L;
        this.LJIIZILJ = new Runnable() { // from class: X.0OAL
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
            }
        };
        this.LJIJ = 800L;
        this.LJIJI = 200L;
        this.LIZIZ = activity;
        this.LIZLLL = true;
        LJIJJ = (int) ((activity.getResources().getDisplayMetrics().density * 3.0f) + 0.5f);
        setWidth(-2);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(false);
        setClippingEnabled(false);
        setBackgroundDrawable(new ColorDrawable(0));
        setInputMethodMode(1);
        setSoftInputMode(16);
        TextView textView = new TextView(activity);
        this.LIZJ = textView;
        textView.setTextColor(PluginResourcesKt.color(activity, R.color.__res_0x7f060acb));
        this.LIZJ.setTextSize(13.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.LIZJ, new ViewGroup.LayoutParams(-2, -2));
        this.LIZJ.setMaxLines(2);
        this.LIZJ.setGravity(17);
        LJ(this.LIZJ);
        this.LJI = true;
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final void LIZLLL(int i, boolean z) {
        BubbleLayout bubbleLayout = this.LIZ;
        if (bubbleLayout == null) {
            return;
        }
        if (!z) {
            this.LJIIJ = true;
        }
        AnimatorSet animatorSet = this.LJIILL;
        if (animatorSet == null) {
            this.LJIILL = new AnimatorSet();
        } else {
            animatorSet.removeAllListeners();
            this.LJIILL.cancel();
        }
        TimonTransmit.android_view_View_post(bubbleLayout, new C0OAJ(this, i, bubbleLayout, z));
    }

    public final void LJFF(int i, int i2, IronListHeaderEntryView ironListHeaderEntryView) {
        ViewGroup.LayoutParams layoutParams;
        this.LJII = i2;
        this.LJIIIIZZ = -9;
        this.LJIIIZ = i;
        if (!this.LIZIZ.isFinishing() && ironListHeaderEntryView.getWindowToken() != null) {
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.LJIIZILJ);
            this.LJIIJJI = 80;
            if (!isShowing()) {
                int i3 = this.LJ;
                if (i3 != 0 && this.LJFF != 0) {
                    getContentView().measure(View.MeasureSpec.makeMeasureSpec(i3, 1073741824), View.MeasureSpec.makeMeasureSpec(this.LJFF, 1073741824));
                } else {
                    getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
                }
                int measuredWidth = getContentView().getMeasuredWidth() / 2;
                BubbleLayout bubbleLayout = this.LIZ;
                if (bubbleLayout != null) {
                    bubbleLayout.o = measuredWidth + this.LJIIIZ;
                    bubbleLayout.p = 0;
                }
                int[] iArr = new int[2];
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationInWindow(ironListHeaderEntryView, iArr);
                int measuredWidth2 = this.LJII + ((ironListHeaderEntryView.getMeasuredWidth() - getContentView().getMeasuredWidth()) / 2);
                int i4 = LJIJJ + this.LJIIIIZZ;
                if (this.LIZLLL) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAsDropDown_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAsDropDown_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAsDropDown(this, ironListHeaderEntryView, measuredWidth2, i4);
                } else {
                    int i5 = measuredWidth2 + iArr[0];
                    int height = i4 + iArr[1] + ironListHeaderEntryView.getHeight();
                    BubbleLayout bubbleLayout2 = this.LIZ;
                    if (bubbleLayout2 == null) {
                        layoutParams = null;
                    } else {
                        layoutParams = bubbleLayout2.getLayoutParams();
                    }
                    if (layoutParams instanceof ViewGroup.MarginLayoutParams) {
                        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
                        marginLayoutParams.leftMargin = i5;
                        marginLayoutParams.topMargin = height;
                    }
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, ironListHeaderEntryView, 0, 0, 0);
                }
                LIZLLL(80, true);
                this.LJIIJ = false;
                if (this.LJIILJJIL > 0) {
                    TimonTransmit.android_view_View_postDelayed(getContentView(), this.LJIIZILJ, this.LJIILJJIL);
                }
                if (this.LJI) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(getContentView(), MessageConstant.MessageType.MESSAGE_LAUNCH_ALARM);
                    return;
                }
                return;
            }
            LIZJ(this);
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAsDropDown(View view, int i, int i2, int i3) {
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view, i, i2, i3);
                return;
            }
            ModalEventMonitor.record(2, C0OAI.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZIZ(this, view);
            }
            LIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.bub4", "sasdrodow1", "java/lang/Exception", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
        }
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZIZ(this, view, i, i2, i3);
                return;
            }
            ModalEventMonitor.record(2, C0OAI.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.liv.ir.wid.bub4", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
            ECEventService.INSTANCE.monitorALog(e);
        }
    }

    public static void LIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
        Intrinsics.checkNotNull(popupWindow, "null cannot be cast to non-null type android.widget.PopupWindow");
        if (HomeGrayConfigMigrateExp.INSTANCE.getEnable()) {
            GlobalGrayManagerOp.INSTANCE.tryApplyToPopupWindow(popupWindow);
        } else {
            GlobalGrayManager.INSTANCE.tryApplyToPopupWindow(popupWindow);
        }
        super.showAsDropDown(view, i, i2, i3);
        C1254800ieJ.LIZ(popupWindow);
        TeenInnerServiceProxy.INSTANCE.monitorPopupWindowShow(popupWindow, view);
    }

    public static void LIZIZ(PopupWindow popupWindow, View view, int i, int i2, int i3) {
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
