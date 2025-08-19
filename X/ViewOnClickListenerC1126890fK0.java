package X;

import android.animation.Animator;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.services.businesses.IComplianceBusinessService;
import com.ss.android.ugc.aweme.compliance.business.ComplianceBusinessServiceImpl;
import com.ss.android.ugc.aweme.juggle.log.OperateMonitor;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.utils.PrivacyPolicyAgreementUtils;
import com.ss.android.ugc.campaign.log.UGAllLinksManager;
import com.ss.android.ugc.pendant.IEcomPendant;
import com.ss.android.ugc.pendant_base.quick.ecom.EcomPendantImpl;
import com.ss.android.ugc.route_monitor.impl.ViewEventTracker;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fK0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class ViewOnClickListenerC1126890fK0 extends C1130750fQE implements InterfaceC1128660fMr, View.OnClickListener {
    public final boolean C;
    public long D;
    public boolean E;
    public View.OnClickListener F;
    public boolean G;

    @Override // X.InterfaceC1128660fMr
    public final void LJ(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
    }

    public final View.OnClickListener getClickListener() {
        return this.F;
    }

    public final boolean getExtending() {
        return this.E;
    }

    public final long getTotalCount() {
        return this.D;
    }

    public final View getLayoutView() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d1f5d, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate);
        return viewInflate;
    }

    public final void setClickListener(View.OnClickListener onClickListener) {
        this.F = onClickListener;
    }

    public final void setExtending(boolean z) {
        this.E = z;
    }

    public final void setLowTransfer(boolean z) {
        this.G = z;
    }

    public final void setTotalCount(long j) {
        this.D = j;
    }

    @Override // X.C1130750fQE, X.InterfaceC1130900fQT
    public void setOnContentClickListener(View.OnClickListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
        this.F = l;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ViewEventTracker.onViewClick(view);
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            a(this, view);
        } else {
            OperateMonitor.onClick(view, ViewOnClickListenerC1126890fK0.class.getName());
            a(this, view);
        }
    }

    @Override // X.C1130750fQE, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.pen.q.eco.EcomPendantView", "com_ss_android_ugc_pendant_base_quick_ecom_EcomPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC1128660fMr
    public final void updateProgress(float f) {
        MutableLiveData<String> mutableLiveData;
        MutableLiveData<String> mutableLiveData2;
        if (!this.C) {
            return;
        }
        C993903nq c993903nqLIZ = C920303by.LIZ();
        if (c993903nqLIZ != null) {
            c993903nqLIZ.c.setValue(Float.valueOf(f));
        }
        String str = "";
        if (this.D > 0 && !this.E) {
            int iCeil = (int) Math.ceil((1 - f) * r4);
            String string = getContext().getString(R.string.__res_0x7f110dbd, Integer.valueOf(iCeil));
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            if (iCeil <= 0) {
                string = getContext().getString(R.string.__res_0x7f110dc6);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            }
            if (!this.G || iCeil <= 3) {
                str = string;
            }
            C920603c1 c920603c1LIZ = C920503c0.LIZ();
            if (c920603c1LIZ != null && (mutableLiveData2 = c920603c1LIZ.a) != null) {
                mutableLiveData2.postValue(str);
                return;
            }
            return;
        }
        C920603c1 c920603c1LIZ2 = C920503c0.LIZ();
        if (c920603c1LIZ2 == null || (mutableLiveData = c920603c1LIZ2.a) == null) {
            return;
        }
        mutableLiveData.postValue("");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewOnClickListenerC1126890fK0(Context context, boolean z) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.C = z;
        addView(getLayoutView());
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this, this);
    }

    @Override // X.InterfaceC1128660fMr
    public final void LLIFFJFJJ(C1129790fOg config, Animator.AnimatorListener animatorListener) {
        Intrinsics.checkNotNullParameter(config, "config");
        if (animatorListener != null) {
            animatorListener.onAnimationEnd(ValueAnimator.ofInt(new int[0]));
        }
    }

    public static void a(ViewOnClickListenerC1126890fK0 viewOnClickListenerC1126890fK0, View v) {
        C1130850fQO c1130850fQOLJFF;
        View.OnClickListener onClickListener;
        viewOnClickListenerC1126890fK0.getClass();
        Intrinsics.checkNotNullParameter(v, "v");
        if (viewOnClickListenerC1126890fK0.C) {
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
                View.OnClickListener onClickListener2 = viewOnClickListenerC1126890fK0.F;
                if (onClickListener2 != null) {
                    onClickListener2.onClick(v);
                } else {
                    UGAllLinksManager.LJI(id, "VideoPendant clickListener is null");
                }
            }
        } else {
            View.OnClickListener onClickListener3 = viewOnClickListenerC1126890fK0.F;
            if (onClickListener3 != null) {
                onClickListener3.onClick(v);
            } else {
                IEcomPendant iEcomPendantLJIIL = EcomPendantImpl.LJIIL();
                if (iEcomPendantLJIIL != null && (c1130850fQOLJFF = iEcomPendantLJIIL.LJFF()) != null && (onClickListener = c1130850fQOLJFF.LJIILL) != null) {
                    onClickListener.onClick(v);
                }
            }
        }
        try {
            if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                C0XNL.LIZJ.LIZ(System.currentTimeMillis() + ",2," + viewOnClickListenerC1126890fK0.toString() + ',' + v.getClass().getSimpleName() + ',' + v2.LIZ());
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.pen.q.eco.EcomPendantView", "com_ss_android_ugc_pendant_base_quick_ecom_EcomPendantView_com_bytedance_android_replay_business_touch_TouchEventLancet_onClick", "java/lang/Exception", ProfileManager.VERSION);
        }
    }
}
