package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dux.image.DuxImageView;
import com.bytedance.dux.text.DuxTextView;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.bytedance.dux.widget.RadiusLayout;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.homepage.caption.view.SmartCircleWithBorderImageView;
import com.ss.android.ugc.aweme.sidebar.caption.experiment.SideBarCaptionMaxLengthExp;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.08ix, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2237608ix extends AbstractC2142408Kt {
    public boolean a;
    public boolean b;
    public final SmartCircleWithBorderImageView c;
    public final FrameLayout d;
    public final DuxImageView e;
    public final DuxImageView f;
    public final RadiusLayout g;
    public final DuxTextView h;
    public final DuxImageView i;
    public final View j;
    public int k;

    public final SmartCircleWithBorderImageView getAvatarView() {
        return this.c;
    }

    public final View getBackGroundView() {
        return this.g;
    }

    @Override // X.AbstractC2142408Kt
    public View getCloseView() {
        return this.i;
    }

    public final View getIconFromView() {
        return this.e;
    }

    public final View getIconLayoutView() {
        return this.d;
    }

    public final View getIconToView() {
        return this.f;
    }

    public final DuxTextView getTextView() {
        return this.h;
    }

    @Override // X.AbstractC2142408Kt
    public int getCaptionEndWidth() {
        String string;
        if (this.k <= 0) {
            CharSequence text = this.h.getText();
            if (text == null || (string = text.toString()) == null) {
                string = "";
            }
            setText(string);
        }
        return this.k;
    }

    private final int getOtherWidth() {
        return this.j.getLayoutParams().width + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) + this.i.getLayoutParams().width + MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    @Override // X.AbstractC2142408Kt
    public int getCaptionHeight() {
        float fX3;
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            fX3 = 36 * c1fj4.x3();
        } else {
            fX3 = 36;
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, RangesKt___RangesKt.coerceAtMost(fX3, 44.0f), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final int getStartWidth() {
        float fX3;
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            fX3 = 36 * c1fj4.x3();
        } else {
            fX3 = 36;
        }
        return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, fX3, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
    }

    public final void setTextColor(int i) {
        this.h.setTextColor(i);
    }

    public final void setToIcon(int i) {
        getIconToView().setBackgroundResource(i);
        this.a = true;
    }

    public final void setCloseColor(int i) {
        Drawable drawable = this.i.getDrawable();
        if (drawable == null) {
            return;
        }
        DrawableCompat.wrap(drawable);
        Drawable drawableMutate = drawable.mutate();
        Intrinsics.checkNotNullExpressionValue(drawableMutate, "mutate(...)");
        DrawableCompat.setTint(drawableMutate, i);
        this.i.setImageDrawable(drawableMutate);
    }

    @Override // X.AbstractC2142408Kt, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ho.cap1.v.SideBarCaptionView", "com_ss_android_ugc_aweme_homepage_caption_view_SideBarCaptionView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void setText(String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.h.setText(text);
        float fMeasureText = this.h.getPaint().measureText(text);
        int otherWidth = ((int) fMeasureText) + getOtherWidth() + 1;
        float fLIZ = SideBarCaptionMaxLengthExp.LIZ() * ScreenUtils.getScreenWidth(getContext());
        float f = otherWidth;
        if (f > fLIZ) {
            this.h.setMaxWidth((int) (fMeasureText - (f - fLIZ)));
            this.k = (int) fLIZ;
            return;
        }
        this.k = otherWidth;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2237608ix(Context context) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        FrameLayout.inflate(context, R.layout.__res_0x7f0d1593, this);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_avatar);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.c = (SmartCircleWithBorderImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tg0);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.i0i);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (FrameLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m57);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.m6b);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.wca);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        RadiusLayout radiusLayout = (RadiusLayout) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        this.g = radiusLayout;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.tv_text);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        DuxTextView duxTextView = (DuxTextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        this.h = duxTextView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.iv_close);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (DuxImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this, R.id.pk6);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        C1FJ4 c1fj4 = C1FJ4.LIZ;
        if (C1FJ4.LIZ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this, new FrameLayout.LayoutParams(-2, -2));
            radiusLayout.getLayoutParams().height = -2;
            ViewGroup.LayoutParams layoutParams = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9.getLayoutParams();
            if ((layoutParams instanceof ViewGroup.MarginLayoutParams) && (marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams) != null) {
                float f = 6;
                marginLayoutParams.topMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
                marginLayoutParams.bottomMargin = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
            }
            ViewExtensionsKt.LIZ(this, c1fj4.x3(), MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 44, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        }
        radiusLayout.setRadius((getCaptionHeight() / 2.0f) + 1);
        duxTextView.setText("请输入文案！");
    }
}
