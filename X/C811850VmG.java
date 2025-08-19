package X;

import Y.ACListenerS40S0100000_2;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.bytedance.lighten.core.Lighten;
import com.bytedance.lighten.core.LightenImageRequestBuilder;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.douyin.IUITrackerService;
import com.bytedance.timon.douyin.service.UITrackerServiceImpl;
import com.bytedance.timon.douyin.uitracker.model.OnClickListenerDelegate;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.lancet.AdViewOnClickDelegate;
import com.ss.android.ugc.aweme.lancet.ViewClickLancet;
import com.ss.android.ugc.aweme.local_test.LocalTest;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VmG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C811850VmG extends AbstractC19412610qP {
    public final View g;
    public final ImageView h;
    public final SmartImageView i;
    public final DmtTextView j;
    public final DmtTextView k;
    public final ImageView l;

    /* renamed from: m, reason: collision with root package name */
    public View.OnClickListener f2349m;

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIIL(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public final void LJIILLIIL(boolean z) {
    }

    @Override // X.AbstractC19412610qP, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView
    public boolean getPointVisible() {
        return false;
    }

    @Override // X.AbstractC19412610qP
    public SmartImageView getIconView() {
        return this.i;
    }

    @Override // X.AbstractC19412610qP
    public DmtTextView getSubTitle() {
        return this.k;
    }

    @Override // X.AbstractC19412610qP
    public final void LJIL(CharSequence charSequence) {
        this.k.setText(charSequence);
    }

    @Override // X.AbstractC19412610qP
    public final void LJJ(CharSequence charSequence) {
        this.j.setText(charSequence);
    }

    public final void setDragIconTouchListener(View.OnTouchListener touchListener) {
        Intrinsics.checkNotNullParameter(touchListener, "touchListener");
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.l, touchListener);
    }

    public final void setIndicatorClickListener(View.OnClickListener clickListener) {
        Intrinsics.checkNotNullParameter(clickListener, "clickListener");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.h, clickListener);
        this.f2349m = clickListener;
    }

    @Override // X.AbstractC19412610qP
    public final void LJIJJLI(UrlModel urlModel) {
        LightenImageRequestBuilder lightenImageRequestBuilderLoad = Lighten.load(C2227308hI.LIZ(urlModel));
        lightenImageRequestBuilderLoad.autoPlayAnimations(true);
        lightenImageRequestBuilderLoad.LIZJ();
        lightenImageRequestBuilderLoad.into(this.i);
        lightenImageRequestBuilderLoad.display();
    }

    @Override // X.AbstractC19412610qP, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.EditCardEntryView", "com_ss_android_ugc_aweme_profile_cardentry_EditCardEntryView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        View.OnClickListener aCListenerS40S0100000_2 = new ACListenerS40S0100000_2(this, 3467);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && C1261570ipE.LIZIZ()) {
            aCListenerS40S0100000_2 = new C0E4J(this, aCListenerS40S0100000_2);
        }
        IUITrackerService iUITrackerServiceLIZ = UITrackerServiceImpl.LIZ();
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && (iUITrackerServiceLIZ.enableClickHook() || ViewClickLancet.isUserMonkeyFunc(iUITrackerServiceLIZ))) {
            aCListenerS40S0100000_2 = new OnClickListenerDelegate(this, aCListenerS40S0100000_2);
        }
        View.OnClickListener viewOnClickListenerC823720WCx = new ViewOnClickListenerC823720WCx(aCListenerS40S0100000_2);
        if (!PreinstallUtils.LIZIZ(ApplicationHolder.getApplication()) && LocalTest.get().isAdSnapShotInited()) {
            viewOnClickListenerC823720WCx = new AdViewOnClickDelegate(viewOnClickListenerC823720WCx);
        }
        if (C1254720ieB.LIZIZ) {
            viewOnClickListenerC823720WCx = new ViewOnClickListenerC303160Bnj(viewOnClickListenerC823720WCx);
        }
        super.setOnClickListener(viewOnClickListenerC823720WCx);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C811850VmG(FragmentActivity context, IProfileCardEntryView.CardAppearance appearance, int i) {
        super(i, context, appearance, null);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(appearance, "appearance");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.__res_0x7f0d2b03, this);
        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
        this.g = viewInflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.lqm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.h = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.c41);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.i = (SmartImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.title);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.j = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.uvg);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.k = (DmtTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewInflate, R.id.gii);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        ImageView imageView = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        this.l = imageView;
        imageView.setVisibility(0);
    }
}
