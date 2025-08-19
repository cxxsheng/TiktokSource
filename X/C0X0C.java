package X;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import defpackage.v2;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X0C, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X0C extends FrameLayout {
    public static final /* synthetic */ int l = 0;
    public final SmartImageView a;
    public final DmtTextView b;
    public final DmtTextView c;
    public final DuxBadgeView d;
    public View e;
    public final int f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final int k;

    public final View getMCustomSubTitleLayout() {
        return this.e;
    }

    public final SmartImageView getMIconView() {
        return this.a;
    }

    public final DmtTextView getMSubtitleText() {
        return this.c;
    }

    public final DmtTextView getMTitleText() {
        return this.b;
    }

    public final View getMYellowPoint() {
        return this.d;
    }

    public final int getPADDING() {
        return this.f;
    }

    public final int getPADDIN_TEXT() {
        return this.g;
    }

    public final int getSUBTITLE_TEXT_MAX_WIDTH() {
        return this.j;
    }

    public final int getTEXT_MARGIN_WITH_ICON() {
        return this.k;
    }

    public final int getTEXT_MAX_WIDTH() {
        return this.i;
    }

    public final int getYELLOW_POINT_SIZE() {
        return this.h;
    }

    public final void setMCustomSubTitleLayout(View view) {
        this.e = view;
    }

    public final void setCustomSubTitle(View view) {
        C931360aEd.LIZJ(this.c);
        this.e = view;
        addView(view, this.c.getLayoutParams());
    }

    @Override // android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.pan.ut.PandaUtils$CommonCardView", "com_ss_android_ugc_aweme_profile_panda_utils_PandaUtils$CommonCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v43, types: [T, kotlin.Unit] */
    public C0X0C(FragmentActivity context, int i) {
        int iLJIIJJI;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        int iDp2px = UnitUtils.dp2px(8.0d);
        this.f = iDp2px;
        int iDp2px2 = UnitUtils.dp2px(1.0d);
        this.g = iDp2px2;
        this.h = UnitUtils.dp2px(6.0d);
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.getClass();
        this.i = ProfileLargeFontModeUtil.LJIIJJI(100);
        this.j = ProfileLargeFontModeUtil.LJIIJJI(115);
        int iDp2px3 = UnitUtils.dp2px(8.0d);
        this.k = iDp2px3;
        SmartImageView smartImageView = new SmartImageView(context);
        RoundingParams roundingParams = new RoundingParams();
        roundingParams.setCornersRadius(ProfileLargeFontModeUtil.LJIJ());
        smartImageView.getHierarchy().setRoundingParams(roundingParams);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(C0X0D.LIZ(), C0X0D.LIZ());
        layoutParams.gravity = 16;
        addView(smartImageView, layoutParams);
        this.a = smartImageView;
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams2.setMargins(C0X0D.LIZ() + iDp2px3, iDp2px2, 0, 0);
        layoutParams2.gravity = 48;
        addView(constraintLayout, layoutParams2);
        DmtTextView dmtTextView = new DmtTextView(context);
        dmtTextView.setId(R.id.uv__res_0x7f0a8900);
        SceneContextHookUtil.setViewInvokePoint(dmtTextView, "com.ss.android.ugc.aweme.profile.panda.utils.PandaUtils$CommonCardView.<init>()");
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.TextPrimary));
        dmtTextView.setAlpha(0.9f);
        dmtTextView.setMaxLines(1);
        dmtTextView.setMaxWidth(C10RI.LJIIIIZZ(i));
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        if (ProfileLargeFontRefineExp.LIZ()) {
            dmtTextView.setTypeface(null, 1);
        }
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIIJJI = profileLargeFontModeUtil.LIZIZ(14, 2, 3);
        } else {
            iLJIIJJI = ProfileLargeFontModeUtil.LJIIJJI(14);
        }
        dmtTextView.setTextSize(0, iLJIIJJI);
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams3.startToStart = 0;
        layoutParams3.topToTop = 0;
        constraintLayout.addView(dmtTextView, layoutParams3);
        this.b = dmtTextView;
        DuxBadgeView duxBadgeView = new DuxBadgeView(context, null, 30);
        duxBadgeView.setId(R.id.uv9);
        SceneContextHookUtil.setViewInvokePoint(duxBadgeView, "com.ss.android.ugc.aweme.profile.panda.utils.PandaUtils$CommonCardView.<init>()");
        duxBadgeView.setVisibility(8);
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams4.startToEnd = R.id.uv__res_0x7f0a8900;
        layoutParams4.topToTop = 0;
        layoutParams4.setMargins(iDp2px2, 0, iDp2px, 0);
        constraintLayout.addView(duxBadgeView, layoutParams4);
        this.d = duxBadgeView;
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        DmtTextView dmtTextView2 = new DmtTextView(context);
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f060198));
        dmtTextView2.setMaxLines(1);
        dmtTextView2.setMaxWidth(C10RI.LJIIIIZZ(i));
        dmtTextView2.setEllipsize(TextUtils.TruncateAt.END);
        FrameLayout.LayoutParams layoutParams5 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams5.setMargins(C0X0D.LIZ() + iDp2px3, 0, 0, iDp2px2);
        layoutParams5.gravity = 80;
        dmtTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIJJI(12));
        addView(dmtTextView2, layoutParams5);
        this.c = dmtTextView2;
    }
}
