package X;

import android.content.Context;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.lighten.loader.SmartCircleImageView;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.generic.RoundingParams;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.ui.SmartAvatarBorderView;
import com.ss.android.ugc.aweme.profile.util.ProfileLargeFontModeUtil;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.08e5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2207408e5 extends FrameLayout {
    public final SmartAvatarBorderView a;
    public final SmartCircleImageView b;
    public final LinearLayout c;
    public final DuxImageView d;
    public final DuxTextView e;

    public final SmartCircleImageView getAvatarMask() {
        return this.b;
    }

    public final SmartAvatarBorderView getAvatarView() {
        return this.a;
    }

    public final LinearLayout getTipContainer() {
        return this.c;
    }

    public final DuxImageView getTipIcon() {
        return this.d;
    }

    /* renamed from: getTipText, reason: collision with other method in class */
    public final DuxTextView m2getTipText() {
        return this.e;
    }

    public final void LIZ() {
        this.e.setText(getTipText());
    }

    private final String getTipText() {
        String string = getContext().getString(R.string.__res_0x7f115e4d);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        return string;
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pr.edi.fra.v.ProfileEditAvatarView", "com_ss_android_ugc_aweme_profile_edit_fragment_view_ProfileEditAvatarView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2207408e5(Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        SmartAvatarBorderView smartAvatarBorderView = new SmartAvatarBorderView(context);
        smartAvatarBorderView.getHierarchy().setRoundingParams(RoundingParams.asCircle());
        smartAvatarBorderView.setBorderColor(R.color.BGPrimary);
        smartAvatarBorderView.setBorderWidth(3);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        layoutParams.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartAvatarBorderView, layoutParams);
        smartAvatarBorderView.setContentDescription(getTipText());
        smartAvatarBorderView.getHierarchy().setPlaceholderImage(R.color.__res_0x7f0603d9);
        addView(smartAvatarBorderView);
        this.a = smartAvatarBorderView;
        SmartCircleImageView smartCircleImageView = new SmartCircleImageView(context);
        float f = 120;
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        layoutParams2.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(smartCircleImageView, layoutParams2);
        smartCircleImageView.getHierarchy().setRoundingParams(RoundingParams.asCircle());
        smartCircleImageView.setPlaceholderImage(R.color.__res_0x7f060183);
        addView(smartCircleImageView);
        this.b = smartCircleImageView;
        LinearLayout linearLayout = new LinearLayout(context);
        linearLayout.setOrientation(1);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(-2, -2);
        layoutParams3.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(linearLayout, layoutParams3);
        addView(linearLayout);
        this.c = linearLayout;
        DuxImageView duxImageView = new DuxImageView(context, null, 6, 0);
        duxImageView.setImageResource(R.drawable.__res_0x7f085064);
        ProfileLargeFontModeUtil.LIZ.getClass();
        LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(ProfileLargeFontModeUtil.LJIIL(32), ProfileLargeFontModeUtil.LJIIL(32));
        layoutParams4.gravity = 17;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxImageView, layoutParams4);
        linearLayout.addView(duxImageView);
        this.d = duxImageView;
        DuxTextView duxTextView = new DuxTextView(context, null, 0);
        LinearLayout.LayoutParams layoutParams5 = new LinearLayout.LayoutParams(-2, -2);
        layoutParams5.gravity = 1;
        layoutParams5.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(duxTextView, layoutParams5);
        duxTextView.setTextSize(0, ProfileLargeFontModeUtil.LJIIL(16));
        duxTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#E5FFFFFF"));
        duxTextView.setText(getTipText());
        duxTextView.setImportantForAccessibility(2);
        linearLayout.addView(duxTextView);
        this.e = duxTextView;
    }
}
