package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.experiment.ProfileLargeFontRefineExp;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WtP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841760WtP extends ConstraintLayout {
    public static final int i;
    public static final int j;
    public static final int k;
    public final SmartImageView a;
    public final DmtTextView b;
    public final DuxBadgeView c;
    public final SmartImageView d;
    public final DmtTextView e;
    public final RelativeLayout f;
    public final View g;
    public final ImageView h;

    public final ImageView getEditIcon() {
        return this.h;
    }

    public final View getFakeIconView() {
        return this.g;
    }

    public final SmartImageView getIconView() {
        return this.a;
    }

    public final SmartImageView getNoticeIconView() {
        return this.d;
    }

    public final DmtTextView getNoticeTitleText() {
        return this.e;
    }

    public final RelativeLayout getTitleLayout() {
        return this.f;
    }

    public final DmtTextView getTitleText() {
        return this.b;
    }

    public final View getYellowPoint() {
        return this.c;
    }

    static {
        int iLJIILL;
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIILL = ProfileLargeFontModeUtil.LIZ.LIZIZ(24, 2, 2);
        } else {
            ProfileLargeFontModeUtil.LIZ.getClass();
            iLJIILL = ProfileLargeFontModeUtil.LJIILL(24);
        }
        i = iLJIILL;
        j = UnitUtils.dp2px(4.0d);
        k = UnitUtils.dp2px(10.0d);
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.cardmanage.FunctionCardView", "com_ss_android_ugc_aweme_profile_cardentry_cardmanage_FunctionCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C841760WtP(Context context) {
        int iLJIIZILJ;
        int iLJIIZILJ2;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        this.a = smartImageView;
        int i2 = i;
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(i2, i2);
        layoutParams.startToStart = 0;
        layoutParams.endToEnd = 0;
        layoutParams.topToTop = 0;
        int i3 = k;
        ((ViewGroup.MarginLayoutParams) layoutParams).topMargin = i3;
        addView(smartImageView, layoutParams);
        View view = new View(context);
        this.g = view;
        view.setId(R.id.icon);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.profile.cardentry.cardmanage.FunctionCardView.<init>()");
        ConstraintLayout.LayoutParams layoutParams2 = new ConstraintLayout.LayoutParams(i2, i2);
        layoutParams2.startToStart = 0;
        layoutParams2.endToEnd = 0;
        layoutParams2.topToTop = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams2).topMargin = i3;
        addView(view, layoutParams2);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.f = relativeLayout;
        ConstraintLayout.LayoutParams layoutParams3 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(0, j + i2 + i3, 0, 0);
        layoutParams3.startToStart = 0;
        layoutParams3.endToEnd = 0;
        layoutParams3.topToTop = 0;
        addView(relativeLayout, layoutParams3);
        DmtTextView dmtTextView = new DmtTextView(context);
        this.b = dmtTextView;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        dmtTextView.setSingleLine();
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setMaxLines(1);
        dmtTextView.setGravity(1);
        ProfileLargeFontModeUtil profileLargeFontModeUtil = ProfileLargeFontModeUtil.LIZ;
        profileLargeFontModeUtil.getClass();
        dmtTextView.setMaxWidth(ProfileLargeFontModeUtil.LJIIZILJ(67));
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIIZILJ = profileLargeFontModeUtil.LIZIZ(13, 2, 3);
        } else {
            iLJIIZILJ = ProfileLargeFontModeUtil.LJIIZILJ(13);
        }
        dmtTextView.setTextSize(0, iLJIIZILJ);
        ConstraintLayout.LayoutParams layoutParams4 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams4.startToStart = 0;
        layoutParams4.endToEnd = 0;
        layoutParams4.topToTop = 0;
        relativeLayout.addView(dmtTextView, layoutParams4);
        SmartImageView smartImageView2 = new SmartImageView(context);
        this.d = smartImageView2;
        ConstraintLayout.LayoutParams layoutParams5 = new ConstraintLayout.LayoutParams(i2, i2);
        layoutParams5.startToStart = 0;
        layoutParams5.endToEnd = 0;
        layoutParams5.topToTop = 0;
        ((ViewGroup.MarginLayoutParams) layoutParams5).topMargin = i3;
        addView(smartImageView2, layoutParams5);
        DmtTextView dmtTextView2 = new DmtTextView(context);
        this.e = dmtTextView2;
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        dmtTextView2.setMaxLines(1);
        dmtTextView2.setSingleLine();
        dmtTextView2.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView2.setMaxWidth(ProfileLargeFontModeUtil.LJIIZILJ(67));
        dmtTextView2.setGravity(1);
        if (ProfileLargeFontRefineExp.LIZ()) {
            iLJIIZILJ2 = profileLargeFontModeUtil.LIZIZ(13, 2, 3);
        } else {
            iLJIIZILJ2 = ProfileLargeFontModeUtil.LJIIZILJ(13);
        }
        dmtTextView2.setTextSize(0, iLJIIZILJ2);
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(14);
        relativeLayout.addView(dmtTextView2, layoutParams6);
        DuxBadgeView duxBadgeView = new DuxBadgeView(context, null, 30);
        this.c = duxBadgeView;
        duxBadgeView.setVisibility(8);
        ConstraintLayout.LayoutParams layoutParams7 = new ConstraintLayout.LayoutParams(-2, -2);
        layoutParams7.circleAngle = 45.0f;
        layoutParams7.circleRadius = (int) Math.sqrt((i2 * i2) / 2);
        layoutParams7.circleConstraint = R.id.icon;
        addView(duxBadgeView, layoutParams7);
        ImageView imageView = new ImageView(context);
        ConstraintLayout.LayoutParams layoutParams8 = new ConstraintLayout.LayoutParams(ProfileLargeFontModeUtil.LJIIZILJ(20), ProfileLargeFontModeUtil.LJIIZILJ(20));
        layoutParams8.startToStart = R.id.icon;
        layoutParams8.bottomToBottom = R.id.icon;
        layoutParams8.setMargins(ProfileLargeFontModeUtil.LJIIZILJ(12), 0, 0, ProfileLargeFontModeUtil.LJIIZILJ(12));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams8);
        ViewExtensionsKt.makeGone(imageView);
        addView(imageView);
        this.h = imageView;
    }
}
