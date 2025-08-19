package X;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.SpannableStringBuilder;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.scenecontext.util.SceneContextHookUtil;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.profile.panda.utils.PandaViewUtils;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.aweme.views.AutoRTLImageView;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.095A, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C095A extends FrameLayout {
    public final FragmentActivity a;
    public final float b;
    public final float c;
    public final float d;
    public final ColorDrawable e;
    public final ColorDrawable f;
    public final C1CI9 g;
    public final C1CI9 h;
    public final GradientDrawable i;
    public final View j;
    public final FrameLayout k;
    public final AutoRTLImageView l;

    /* renamed from: m, reason: collision with root package name */
    public final DuxTextView f1312m;
    public final DuxTextView n;

    public final FragmentActivity getActivity() {
        return this.a;
    }

    public final AutoRTLImageView getBackBtn() {
        return this.l;
    }

    public final DuxTextView getChangeCoverBtn() {
        return this.n;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.v.ProfileEditTitleBarView", "com_ss_android_ugc_aweme_profile_edit_fragment_view_ProfileEditTitleBarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C095A(FragmentActivity fragmentActivity, Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = fragmentActivity;
        this.b = PandaViewUtils.LJIIL(82.0f);
        this.c = PandaViewUtils.LJIIL(120.0f);
        this.d = PandaViewUtils.LJIIL(152.0f);
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        this.e = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.BGPrimary));
        this.f = new ColorDrawable(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.SDQuaternary));
        this.g = C1CI9.LIZ(R.drawable.__res_0x7f084fc1, context);
        C1CI9 c1ci9LIZ = C1CI9.LIZ(R.drawable.__res_0x7f084fc3, context);
        this.h = c1ci9LIZ;
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setColors(new int[]{855638016, 0});
        this.i = gradientDrawable;
        View view = new View(getRootView().getContext());
        view.setId(R.id.y0k);
        SceneContextHookUtil.setViewInvokePoint(view, "com.ss.android.ugc.aweme.profile.edit.fragment.view.ProfileEditTitleBarView.<init>()");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(view, new FrameLayout.LayoutParams(-1, statusBarHeight));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setColors(new int[]{855638016, 0});
        view.setBackground(gradientDrawable2);
        addView(view);
        this.j = view;
        FrameLayout frameLayout = new FrameLayout(context);
        ProfileLargeFontModeUtil.LIZ.getClass();
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, ProfileLargeFontModeUtil.LJIIL(44));
        layoutParams.topMargin = statusBarHeight;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(frameLayout, layoutParams);
        float f = 6;
        frameLayout.setPadding(0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        addView(frameLayout);
        this.k = frameLayout;
        C2191008bR c2191008bR = null;
        AutoRTLImageView autoRTLImageView = new AutoRTLImageView(getRootView().getContext(), null);
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(ProfileLargeFontModeUtil.LJIIL(32), ProfileLargeFontModeUtil.LJIIL(32));
        layoutParams2.gravity = 48;
        float f2 = 16;
        layoutParams2.setMarginStart(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(autoRTLImageView, layoutParams2);
        autoRTLImageView.setContentDescription(context.getText(R.string.__res_0x7f1108d8));
        autoRTLImageView.setImageDrawable(c1ci9LIZ);
        frameLayout.addView(autoRTLImageView);
        this.l = autoRTLImageView;
        Context context2 = getRootView().getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        DuxTextView duxTextView = new DuxTextView(context2, null, 0);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams3);
        duxTextView.setText(R.string.__res_0x7f116e84);
        duxTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIL(17));
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView.getRootView().getContext(), R.color.TextPrimary));
        duxTextView.setVisibility(8);
        frameLayout.addView(duxTextView);
        this.f1312m = duxTextView;
        Context context3 = getRootView().getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        DuxTextView duxTextView2 = new DuxTextView(context3, null, 0);
        FrameLayout.LayoutParams layoutParams4 = new FrameLayout.LayoutParams(-2, ProfileLargeFontModeUtil.LJIIL(32));
        layoutParams4.gravity = 8388661;
        layoutParams4.setMarginEnd(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView2, layoutParams4);
        duxTextView2.setGravity(17);
        duxTextView2.setBackgroundResource(R.drawable.__res_0x7f084f37);
        duxTextView2.setTextSize(0, ProfileLargeFontModeUtil.LJIIL(14));
        duxTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxTextView2.getRootView().getContext(), R.color.ConstTextInverse));
        float f3 = 11;
        duxTextView2.setPadding(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0, MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), 0);
        Drawable drawable = ContextCompat.getDrawable(duxTextView2.getRootView().getContext(), R.drawable.__res_0x7f084fd3);
        if (drawable != null) {
            drawable.setBounds(0, 0, ProfileLargeFontModeUtil.LJIIL(20), ProfileLargeFontModeUtil.LJIIL(20));
            c2191008bR = new C2191008bR(drawable, 0);
        }
        CharSequence text = context.getText(R.string.__res_0x7f116d74);
        Intrinsics.checkNotNullExpressionValue(text, "getText(...)");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("  " + ((Object) text));
        spannableStringBuilder.setSpan(c2191008bR, 0, 1, 17);
        duxTextView2.setText(spannableStringBuilder);
        C564520LyJ.LIZ(duxTextView2);
        frameLayout.addView(duxTextView2);
        this.n = duxTextView2;
    }
}
