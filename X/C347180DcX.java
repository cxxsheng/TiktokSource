package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.drawable.DrawableCompat;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0DcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347180DcX extends C347170DcW {
    public final int a;
    public final int b;
    public final int c;
    public final int d;
    public int e;
    public Drawable f;
    public final boolean g;
    public boolean h;
    public boolean i;
    public int j;

    public final boolean getIsAlwaysDark() {
        return this.i;
    }

    public final boolean getIsAlwaysLight() {
        return this.h;
    }

    public final int getStyle() {
        return this.e;
    }

    public final void LIZ() {
        int i;
        Drawable drawableMutate;
        if (!isEnabled()) {
            return;
        }
        if (this.e == 1) {
            setMinHeight(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 36, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        } else {
            setMinHeight(-1);
        }
        boolean zIsSelected = isSelected();
        int i2 = R.color.Transparent;
        if (zIsSelected) {
            if (this.h) {
                i = R.color.__res_0x7f060156;
                this.j = R.color.__res_0x7f060156;
                i2 = R.color.__res_0x7f060018;
            } else {
                if (this.i) {
                    this.j = R.color.__res_0x7f060095;
                    i2 = R.color.__res_0x7f060078;
                } else if (this.e == 1) {
                    i = R.color.__res_0x7f060180;
                    this.j = R.color.__res_0x7f060180;
                } else {
                    this.j = R.color.TextPrimary;
                    i2 = R.color.BGInput;
                }
                i = i2;
            }
        } else if (this.h) {
            this.j = R.color.TextReverse;
            i = R.color.LineReverse2;
        } else {
            if (this.i) {
                this.j = R.color.__res_0x7f060097;
                i2 = R.color.__res_0x7f0607d9;
            } else if (this.e == 1) {
                this.j = R.color.TextPrimary;
                i = R.color.__res_0x7f0600f3;
            } else {
                this.j = R.color.__res_0x7f060198;
                i2 = R.color.__res_0x7f060040;
            }
            i = i2;
        }
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(0);
        gradientDrawable.setCornerRadius(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())));
        if (this.e == 1) {
            gradientDrawable.setStroke(MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, (float) 0.5d, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i));
        }
        gradientDrawable.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), i2));
        setBackground(gradientDrawable);
        setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), this.j));
        if (this.g) {
            if (this.f == null) {
                Drawable drawable = ContextCompat.getDrawable(getContext(), R.drawable.__res_0x7f0817ef);
                if (drawable != null) {
                    drawableMutate = drawable.mutate();
                } else {
                    drawableMutate = null;
                }
                this.f = drawableMutate;
            }
            Drawable drawable2 = this.f;
            Intrinsics.checkNotNull(drawable2);
            DrawableCompat.wrap(drawable2);
            Intrinsics.checkNotNullExpressionValue(drawable2, "wrap(...)");
            DrawableCompat.setTintMode(drawable2, PorterDuff.Mode.SRC_IN);
            DrawableCompat.setTint(drawable2, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(getContext(), this.j));
            drawable2.setBounds(0, 0, drawable2.getIntrinsicWidth(), drawable2.getIntrinsicHeight());
            setGravity(8388629);
            setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, drawable2, (Drawable) null);
            int i3 = this.c;
            int i4 = this.d;
            setPadding(i3, i4, i3, i4);
            return;
        }
        setCompoundDrawablesWithIntrinsicBounds((Drawable) null, (Drawable) null, (Drawable) null, (Drawable) null);
        int i5 = this.a;
        int i6 = this.b;
        setPadding(i5, i6, i5, i6);
        setGravity(17);
    }

    public final void setAlwaysDark(boolean z) {
        this.i = z;
        LIZ();
    }

    public final void setAlwaysLight(boolean z) {
        this.h = z;
        LIZ();
    }

    @Override // android.widget.TextView, android.view.View
    public void setSelected(boolean z) {
        super.setSelected(z);
        LIZ();
    }

    public final void setStyle(int i) {
        this.e = i;
        this.h = false;
        this.i = false;
        LIZ();
    }

    @Override // android.widget.TextView, android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        if (z) {
            setAlpha(1.0f);
            LIZ();
        } else {
            setAlpha(0.5f);
        }
    }

    @Override // X.C347170DcW, androidx.appcompat.widget.AppCompatButton, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.com.cus5.fi.PadFilter", "com_ss_android_ugc_aweme_pad_impl_common_custom_view_filter_PadFilter_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C347180DcX(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 12, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.b = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 5, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.c = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 16, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        this.d = MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 7, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics()));
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f04010c, R.attr.__res_0x7f0405c4, R.attr.__res_0x7f0405ce, R.attr.__res_0x7f04085e, R.attr.__res_0x7f040c41}, 0, 0);
        try {
            this.e = typedArrayObtainStyledAttributes.getInt(2, 0);
            this.g = typedArrayObtainStyledAttributes.getBoolean(4, false);
            this.h = typedArrayObtainStyledAttributes.getBoolean(1, false);
            this.i = typedArrayObtainStyledAttributes.getBoolean(0, false);
            typedArrayObtainStyledAttributes.recycle();
            setSingleLine();
            setTextSize(0, context.getResources().getDimension(R.dimen.__res_0x7f07050f));
            setCompoundDrawablePadding(context.getResources().getDimensionPixelSize(R.dimen.__res_0x7f07050e));
            setGravity(17);
            LIZ();
        } catch (Throwable th) {
            typedArrayObtainStyledAttributes.recycle();
            throw th;
        }
    }
}
