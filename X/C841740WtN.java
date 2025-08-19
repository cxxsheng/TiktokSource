package X;

import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.widget.RelativeLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.badge.DuxBadgeView;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.bytedance.lighten.loader.SmartImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C841740WtN extends RelativeLayout {
    public static int h;
    public static int i;
    public static int j;
    public final SmartImageView a;
    public final DmtTextView b;
    public final DuxBadgeView c;
    public final SmartImageView d;
    public final DmtTextView e;
    public final RelativeLayout f;
    public final View g;

    public final View getMFakeIconView() {
        return this.g;
    }

    public final SmartImageView getMIconView() {
        return this.a;
    }

    public final SmartImageView getMNoticeIconView() {
        return this.d;
    }

    public final DmtTextView getMNoticeTitleText() {
        return this.e;
    }

    public final RelativeLayout getMTitleLayout() {
        return this.f;
    }

    public final DmtTextView getMTitleText() {
        return this.b;
    }

    public final View getMYellowPoint() {
        return this.c;
    }

    static {
        ProfileLargeFontModeUtil.LIZ.getClass();
        h = ProfileLargeFontModeUtil.LJIILL(24);
        i = UnitUtils.dp2px(4.0d);
        UnitUtils.dp2px(7.0d);
        j = -UnitUtils.dp2px(7.0d);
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.car1.DiamondCardEntryUtils$DiamondCardView", "com_ss_android_ugc_aweme_profile_cardentry_DiamondCardEntryUtils$DiamondCardView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C841740WtN(FragmentActivity context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        SmartImageView smartImageView = new SmartImageView(context);
        this.a = smartImageView;
        int i2 = h;
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(i2, i2);
        layoutParams.addRule(14);
        addView(smartImageView, layoutParams);
        View view = new View(context);
        this.g = view;
        view.setId(R.id.icon);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.profile.cardentry.DiamondCardEntryUtils$DiamondCardView.<init>()");
        int i3 = h;
        RelativeLayout.LayoutParams layoutParams2 = new RelativeLayout.LayoutParams(i3, i3);
        layoutParams2.addRule(14);
        addView(view, layoutParams2);
        RelativeLayout relativeLayout = new RelativeLayout(context);
        this.f = relativeLayout;
        RelativeLayout.LayoutParams layoutParams3 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams3.setMargins(0, h + i, 0, 0);
        layoutParams3.addRule(14);
        addView(relativeLayout, layoutParams3);
        DmtTextView dmtTextView = new DmtTextView(context);
        this.b = dmtTextView;
        dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        dmtTextView.setSingleLine();
        dmtTextView.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView.setMaxLines(1);
        dmtTextView.setGravity(1);
        ProfileLargeFontModeUtil.LIZ.getClass();
        dmtTextView.setMaxWidth(ProfileLargeFontModeUtil.LJIIJJI(67));
        dmtTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIJJI(13));
        RelativeLayout.LayoutParams layoutParams4 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams4.addRule(14);
        relativeLayout.addView(dmtTextView, layoutParams4);
        SmartImageView smartImageView2 = new SmartImageView(context);
        this.d = smartImageView2;
        int i4 = h;
        RelativeLayout.LayoutParams layoutParams5 = new RelativeLayout.LayoutParams(i4, i4);
        layoutParams5.addRule(14);
        addView(smartImageView2, layoutParams5);
        DmtTextView dmtTextView2 = new DmtTextView(context);
        this.e = dmtTextView2;
        dmtTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.TextPrimary));
        dmtTextView2.setMaxLines(1);
        dmtTextView2.setSingleLine();
        dmtTextView2.setEllipsize(TextUtils.TruncateAt.END);
        dmtTextView2.setMaxWidth(ProfileLargeFontModeUtil.LJIIJJI(67));
        dmtTextView2.setGravity(1);
        dmtTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIJJI(13));
        RelativeLayout.LayoutParams layoutParams6 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams6.addRule(14);
        relativeLayout.addView(dmtTextView2, layoutParams6);
        DuxBadgeView duxBadgeView = new DuxBadgeView(context, null, 30);
        this.c = duxBadgeView;
        duxBadgeView.setVisibility(8);
        RelativeLayout.LayoutParams layoutParams7 = new RelativeLayout.LayoutParams(-2, -2);
        layoutParams7.addRule(1, R.id.icon);
        layoutParams7.addRule(2, R.id.icon);
        int i5 = j;
        layoutParams7.setMargins(i5, 0, 0, i5);
        addView(duxBadgeView, layoutParams7);
    }
}
