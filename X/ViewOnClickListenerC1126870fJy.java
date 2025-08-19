package X;

import android.app.Activity;
import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.IUgLargeFontService;
import com.ss.android.ugc.aweme.goldbooster_api.large_font.UgLargeFontServiceDefaultImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0fJy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnClickListenerC1126870fJy extends C1126880fJz implements View.OnClickListener {
    public View.OnClickListener C;

    public final View.OnClickListener getClickListener() {
        return this.C;
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.C = onClickListener;
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public void setOnContentClickListener(View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.C = listener;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1126870fJy(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            a(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1126870fJy.class.getName());
            a(this, view);
        }
    }

    @Override // X.C1126880fJz, X.C1130750fQE, android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.DefaultVideoPendant", "com_ss_android_ugc_pendant_base_view_DefaultVideoPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.C1126880fJz, X.C1130750fQE
    public final void LLZLLLL(Context context) {
        float fPendantScale;
        Intrinsics.checkNotNullParameter(context, "context");
        IUgLargeFontService.LIZ.getClass();
        IUgLargeFontService iUgLargeFontServiceLIZ = UgLargeFontServiceDefaultImpl.LIZ();
        if (iUgLargeFontServiceLIZ != null) {
            fPendantScale = iUgLargeFontServiceLIZ.pendantScale();
        } else {
            fPendantScale = 1.0f;
        }
        int iRoundToInt = MathKt__MathJVMKt.roundToInt(fPendantScale * 48.0f);
        float f = 12;
        setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setBackgroundResource(R.drawable.__res_0x7f087360);
        duxImageView.setImageResource(R.drawable.__res_0x7f084e2c);
        duxImageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        float f2 = iRoundToInt;
        addView(duxImageView, new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()))));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
    }

    public static void a(ViewOnClickListenerC1126870fJy viewOnClickListenerC1126870fJy, View v) {
        viewOnClickListenerC1126870fJy.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        UGAllLinksManager uGAllLinksManager = UGAllLinksManager.INSTANCE;
        UGAllLinksManager.ID id = UGAllLinksManager.ID.DYLITE_PENDANT;
        uGAllLinksManager.getClass();
        UGAllLinksManager.LJ(id);
        IComplianceBusinessService iComplianceBusinessServiceLIZ = ComplianceBusinessServiceImpl.LIZ();
        Intrinsics.checkNotNullExpressionValue(iComplianceBusinessServiceLIZ, "getService(...)");
        boolean z = true;
        if (!iComplianceBusinessServiceLIZ.isGuestMode()) {
            z = false;
        }
        if (z) {
            C779860Ubl.LIZ("VideoCountPendant", "VideoPendant click: in guest mode, showExitGuestModeDialog");
            UGAllLinksManager.LJI(id, "VideoPendant click: in guest mode, showExitGuestModeDialog");
            Activity currentActivity = AppMonitor.INSTANCE.getCurrentActivity();
            if (currentActivity != null) {
                iComplianceBusinessServiceLIZ.showExitGuestModeDialog(currentActivity);
            }
        } else if (!PrivacyPolicyAgreementUtils.isUserAgreePrivacyPolicy()) {
            C779860Ubl.LIZ("VideoCountPendant", "VideoPendant click: isUserAgreePrivacyPolicy=false, click not response");
            UGAllLinksManager.LJI(id, "VideoPendant click: isUserAgreePrivacyPolicy=false, click not response");
        } else {
            View.OnClickListener onClickListener = viewOnClickListenerC1126870fJy.C;
            if (onClickListener != null) {
                onClickListener.onClick(v);
            } else {
                UGAllLinksManager.LJI(id, "VideoPendant clickListener is null");
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1126870fJy.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.v.DefaultVideoPendant", "com_ss_android_ugc_pendant_base_view_DefaultVideoPendant_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
