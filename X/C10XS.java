package X;

import Y.ACListenerS40S0100000_2;
import android.animation.AnimatorSet;
import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.view.ViewGroup;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManager;
import com.ss.android.ugc.aweme.globalgray.GlobalGrayManagerOp;
import com.ss.android.ugc.aweme.homepage.experiment.HomeGrayConfigMigrateExp;
import com.ss.android.ugc.aweme.juggle.log.ModalEventMonitor;
import com.ss.android.ugc.aweme.lancet.view.PopupWindowLeakHelper;
import com.ss.android.ugc.aweme.poi.widget.BubbleLayout;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.teen.api.TeenInnerServiceProxy;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.10XS, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10XS extends PopupWindow implements InterfaceC20742415zP {
    public static int r;
    public BubbleLayout a;
    public final Activity b;
    public DmtTextView c;
    public int d;
    public int e;
    public boolean f;
    public int g;
    public int h;
    public boolean i;
    public int j;
    public final boolean k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public AnimatorSet f3927m;
    public final RunnableC1488590ojO n;
    public long o;
    public long p;
    public C059X q;

    @Override // android.widget.PopupWindow, X.InterfaceC20742415zP
    public final void dismiss() {
        if (!this.i) {
            LIZJ(this.j, false);
            TimonTransmit.android_view_View_removeCallbacks(getContentView(), this.n);
            this.g = 0;
            this.h = 0;
        }
    }

    public static void LIZIZ(C10XS c10xs) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(c10xs);
        }
        super.dismiss();
    }

    public final void LIZLLL(View view) {
        BubbleLayout bubbleLayout = new BubbleLayout(this.b);
        this.a = bubbleLayout;
        bubbleLayout.setBackgroundColor(0);
        this.a.addView(view);
        this.a.setGravity(17);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.a, new ViewGroup.MarginLayoutParams(-2, -2));
        this.a.setVisibility(8);
        this.a.setNeedPath(this.k);
        this.a.setNeedPressFade(false);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.a, new ACListenerS40S0100000_2(this, 3438));
        setContentView(this.a);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0ojO] */
    public C10XS(Activity activity) {
        super(activity);
        this.k = true;
        this.l = 7000L;
        this.n = new Runnable() { // from class: X.0ojO
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C10XS c10xs = this.a;
                c10xs.LIZJ(c10xs.j, false);
            }
        };
        this.o = 800L;
        this.p = 200L;
        this.b = activity;
        r = (int) ((activity.getResources().getDisplayMetrics().density * 3.0f) + 0.5f);
        setWidth(-2);
        setHeight(-2);
        setFocusable(false);
        setOutsideTouchable(false);
        setClippingEnabled(false);
        setBackgroundDrawable(new ColorDrawable(0));
        setInputMethodMode(1);
        setSoftInputMode(16);
        DmtTextView dmtTextView = new DmtTextView(activity);
        this.c = dmtTextView;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(activity.getResources(), R.color.ConstTextInverse));
        this.c.setTextSize(13.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.c, new ViewGroup.LayoutParams(-2, -2));
        this.c.setMaxLines(2);
        this.c.setGravity(17);
        LIZLLL(this.c);
        this.f = true;
        getContentView().measure(Integer.MIN_VALUE, Integer.MIN_VALUE);
    }

    public final void LIZJ(int i, boolean z) {
        BubbleLayout bubbleLayout = this.a;
        if (!z) {
            this.i = true;
        }
        AnimatorSet animatorSet = this.f3927m;
        if (animatorSet == null) {
            this.f3927m = new AnimatorSet();
        } else {
            animatorSet.removeAllListeners();
            this.f3927m.cancel();
        }
        TimonTransmit.android_view_View_post(bubbleLayout, new C10XV(this, i, bubbleLayout, z));
    }

    @Override // android.widget.PopupWindow
    public final void showAtLocation(View view, int i, int i2, int i3) {
        try {
            if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
                LIZ(this, view, i, i2, i3);
                return;
            }
            ModalEventMonitor.record(2, C10XS.class.getName());
            if (C1261570ipE.LIZIZ()) {
                C851540XLx.LIZJ(this, view);
            }
            LIZ(this, view, i, i2, i3);
            PopupWindowLeakHelper.INSTANCE.tryRegisterPopupOwner(this);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.p.w.poi59", "satloc1", "java/lang/Exception", ProfileManager.VERSION);
            CrashlyticsWrapper.catchException(e);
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
