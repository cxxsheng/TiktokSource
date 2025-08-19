package X;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.view.ViewCompat;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Wpq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public class C839550Wpq extends AppCompatTextView {
    public final ColorStateList a;
    public final ColorStateList b;
    public final ColorStateList c;
    public final ColorStateList d;
    public final int e;
    public final int f;
    public final int g;
    public final int h;

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public void drawableStateChanged() {
        super.drawableStateChanged();
        LJIJJ();
    }

    public final void LJIJJ() {
        int i;
        int i2;
        int i3;
        int i4;
        Drawable[] compoundDrawables = getCompoundDrawables();
        Intrinsics.checkNotNullExpressionValue(compoundDrawables, "getCompoundDrawables(...)");
        Drawable drawable = compoundDrawables[0];
        if (drawable != null && (i4 = this.e) > 0) {
            drawable.setBounds(0, 0, i4, i4);
        }
        Drawable drawable2 = compoundDrawables[1];
        if (drawable2 != null && (i3 = this.f) > 0) {
            drawable2.setBounds(0, 0, i3, i3);
        }
        Drawable drawable3 = compoundDrawables[2];
        if (drawable3 != null && (i2 = this.g) > 0) {
            drawable3.setBounds(0, 0, i2, i2);
        }
        Drawable drawable4 = compoundDrawables[3];
        if (drawable4 != null && (i = this.h) > 0) {
            drawable4.setBounds(0, 0, i, i);
        }
        super.setCompoundDrawables(drawable, drawable2, drawable3, drawable4);
        ColorStateList colorStateList = this.a;
        if (colorStateList != null) {
            int colorForState = colorStateList.getColorForState(getDrawableState(), ViewCompat.MEASURED_STATE_MASK);
            Drawable drawable5 = getCompoundDrawables()[0];
            if (drawable5 != null) {
                drawable5.setColorFilter(new PorterDuffColorFilter(colorForState, PorterDuff.Mode.SRC_IN));
            }
        }
        ColorStateList colorStateList2 = this.b;
        if (colorStateList2 != null) {
            int colorForState2 = colorStateList2.getColorForState(getDrawableState(), ViewCompat.MEASURED_STATE_MASK);
            Drawable drawable6 = getCompoundDrawables()[1];
            if (drawable6 != null) {
                drawable6.setColorFilter(new PorterDuffColorFilter(colorForState2, PorterDuff.Mode.SRC_IN));
            }
        }
        ColorStateList colorStateList3 = this.c;
        if (colorStateList3 != null) {
            int colorForState3 = colorStateList3.getColorForState(getDrawableState(), ViewCompat.MEASURED_STATE_MASK);
            Drawable drawable7 = getCompoundDrawables()[2];
            if (drawable7 != null) {
                drawable7.setColorFilter(new PorterDuffColorFilter(colorForState3, PorterDuff.Mode.SRC_IN));
            }
        }
        ColorStateList colorStateList4 = this.d;
        if (colorStateList4 != null) {
            int colorForState4 = colorStateList4.getColorForState(getDrawableState(), ViewCompat.MEASURED_STATE_MASK);
            Drawable drawable8 = getCompoundDrawables()[3];
            if (drawable8 != null) {
                drawable8.setColorFilter(new PorterDuffColorFilter(colorForState4, PorterDuff.Mode.SRC_IN));
            }
        }
    }

    @Override // androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ui.ba.w.ic.IconTextView", "com_bytedance_android_ui_base_widget_icon_IconTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C839550Wpq(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C839550Wpq(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040568, R.attr.__res_0x7f040569, R.attr.__res_0x7f040699, R.attr.__res_0x7f04069a, R.attr.__res_0x7f0406a2, R.attr.__res_0x7f0406a3, R.attr.__res_0x7f0406a5, R.attr.__res_0x7f0406a6});
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            this.a = typedArrayObtainStyledAttributes.getColorStateList(4);
            this.b = typedArrayObtainStyledAttributes.getColorStateList(6);
            this.c = typedArrayObtainStyledAttributes.getColorStateList(0);
            this.d = typedArrayObtainStyledAttributes.getColorStateList(2);
            this.e = typedArrayObtainStyledAttributes.getDimensionPixelSize(5, 0);
            this.f = typedArrayObtainStyledAttributes.getDimensionPixelSize(7, 0);
            this.g = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, 0);
            this.h = typedArrayObtainStyledAttributes.getDimensionPixelSize(3, 0);
            typedArrayObtainStyledAttributes.recycle();
            LJIJJ();
        }
    }
}
