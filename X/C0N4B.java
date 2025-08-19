package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.view.ViewCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.list.util.ECDensityUtil;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.mall.homepage.card.headercard.widget.BadgeView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N4B, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N4B extends C2234751CRy {
    public final View q;
    public final SimpleDraweeView r;
    public final TextView s;

    /* renamed from: t, reason: collision with root package name */
    public final BadgeView f1819t;
    public final View u;
    public final View v;
    public final View w;
    public final View x;

    public final View getAnchorView() {
        return this.u;
    }

    public final View getAnchorViewBottomLeft() {
        return this.x;
    }

    public final View getAnchorViewLeft() {
        return this.w;
    }

    public final View getAnchorViewRight() {
        return this.v;
    }

    public final BadgeView getBadeView() {
        return this.f1819t;
    }

    public final SimpleDraweeView getIconSdView() {
        return this.r;
    }

    public final TextView getTitleTextView() {
        return this.s;
    }

    @Override // X.C2234751CRy, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.sh.ma.ho.car.hea1.too11.ToolItemView", "com_bytedance_android_shopping_mall_homepage_card_headercard_toolarea_ToolItemView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0N4B(Context context) {
        super(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        View view = new View(context);
        view.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(view, "com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolItemView.<init>()");
        this.q = view;
        ECDensityUtil eCDensityUtil = ECDensityUtil.INSTANCE;
        Context context2 = getContext();
        eCDensityUtil.getClass();
        int iLIZJ = ECDensityUtil.LIZJ(1, context2, true);
        int iLIZJ2 = ECDensityUtil.LIZJ(4, getContext(), true);
        int iLIZJ3 = ECDensityUtil.LIZJ(10, getContext(), true);
        SimpleDraweeView simpleDraweeView = new SimpleDraweeView(context);
        this.r = simpleDraweeView;
        TextView textView = new TextView(context);
        textView.setSingleLine();
        textView.setTextAlignment(4);
        textView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0619df));
        textView.setTextSize(0, ECDensityUtil.LIZJ(11, getContext(), true));
        textView.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(textView, "com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolItemView.<init>()");
        this.s = textView;
        BadgeView badgeView = new BadgeView(context, null, 0);
        C0N3M.LIZLLL(badgeView);
        badgeView.setVisibility(8);
        this.f1819t = badgeView;
        View view2 = new View(context);
        this.u = view2;
        View view3 = new View(context);
        this.v = view3;
        View view4 = new View(context);
        view4.setId(ViewCompat.generateViewId());
        SceneContextHookUtil.setViewInvokePoint(view4, "com.bytedance.android.shopping.mall.homepage.card.headercard.toolarea.ToolItemView.<init>()");
        this.w = view4;
        View view5 = new View(context);
        this.x = view5;
        setVisibility(8);
        C1CS1 c1cs1 = new C1CS1(ECDensityUtil.LIZJ(44, getContext(), true), ECDensityUtil.LIZJ(48, getContext(), true));
        ((ViewGroup.MarginLayoutParams) c1cs1).topMargin = ECDensityUtil.LIZJ(8, getContext(), true);
        c1cs1.LIZ(10, -1);
        c1cs1.LIZ(14, -1);
        addView(view, c1cs1);
        C1CS1 c1cs12 = new C1CS1(ECDensityUtil.LIZJ(36, getContext(), true), ECDensityUtil.LIZJ(36, getContext(), true));
        c1cs12.LIZ(14, -1);
        c1cs12.LIZ(10, -1);
        ((ViewGroup.MarginLayoutParams) c1cs12).topMargin = iLIZJ2;
        addView(simpleDraweeView, c1cs12);
        C1CS1 c1cs13 = new C1CS1(-2, ECDensityUtil.LIZJ(18, getContext(), true));
        c1cs13.LIZ(14, -1);
        c1cs13.LIZ(8, view.getId());
        addView(textView, c1cs13);
        C1CS1 c1cs14 = new C1CS1(-2, ECDensityUtil.LIZJ(14, getContext(), true));
        c1cs14.LIZ(18, view.getId());
        c1cs14.LIZ(10, -1);
        ((ViewGroup.MarginLayoutParams) c1cs14).topMargin = ECDensityUtil.LIZJ(6, getContext(), true);
        addView(badgeView, c1cs14);
        C1CS1 c1cs15 = new C1CS1(iLIZJ, iLIZJ);
        c1cs15.LIZ(14, -1);
        c1cs15.LIZ(12, -1);
        ((ViewGroup.MarginLayoutParams) c1cs15).bottomMargin = iLIZJ3;
        addView(view2, c1cs15);
        C1CS1 c1cs16 = new C1CS1(iLIZJ, iLIZJ);
        c1cs16.LIZ(21, -1);
        c1cs16.LIZ(12, -1);
        c1cs16.setMarginEnd(iLIZJ3);
        ((ViewGroup.MarginLayoutParams) c1cs16).bottomMargin = iLIZJ3;
        addView(view3, c1cs16);
        C1CS1 c1cs17 = new C1CS1(iLIZJ, iLIZJ);
        c1cs17.LIZ(20, -1);
        c1cs17.LIZ(12, -1);
        c1cs17.setMarginStart(iLIZJ3);
        ((ViewGroup.MarginLayoutParams) c1cs17).bottomMargin = iLIZJ3;
        addView(view4, c1cs17);
        C1CS1 c1cs18 = new C1CS1(iLIZJ, iLIZJ);
        c1cs18.LIZ(18, view4.getId());
        c1cs18.LIZ(6, view4.getId());
        ((ViewGroup.MarginLayoutParams) c1cs18).topMargin = ECDensityUtil.LIZJ(4, getContext(), true);
        addView(view5, c1cs18);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new C1CS1(ECDensityUtil.LIZJ(71, getContext(), true), ECDensityUtil.LIZJ(66, getContext(), true)));
    }
}
