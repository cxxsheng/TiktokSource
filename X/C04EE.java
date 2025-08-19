package X;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* renamed from: X.04EE, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C04EE extends View {
    public int a;
    public int b;
    public int c;
    public int d;
    public GradientDrawable e;

    public final void setCornerRadius(float f) {
        GradientDrawable gradientDrawable = this.e;
        if (gradientDrawable != null) {
            gradientDrawable.setCornerRadius(f);
        }
    }

    public final void setFillColor(int i) {
        GradientDrawable gradientDrawable = this.e;
        if (gradientDrawable != null) {
            gradientDrawable.setColor(i);
        }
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.de.ui.DetailFeedDmtGradientDrawableView", "com_ss_android_ugc_aweme_detail_ui_DetailFeedDmtGradientDrawableView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C04EE(Context context) {
        int color;
        int color2;
        int dimensionPixelSize;
        GradientDrawable gradientDrawable;
        int i;
        super(context, null, 0);
        TypedArray typedArrayObtainStyledAttributes = null;
        if (context != null && (typedArrayObtainStyledAttributes = context.obtainStyledAttributes((AttributeSet) null, new int[]{R.attr.__res_0x7f040408, R.attr.__res_0x7f040413, R.attr.__res_0x7f040414, R.attr.__res_0x7f040415, R.attr.__res_0x7f040418, R.attr.__res_0x7f040419, R.attr.__res_0x7f04041a})) != null) {
            color = typedArrayObtainStyledAttributes.getColor(2, 0);
        } else {
            color = 0;
        }
        this.a = color;
        if (typedArrayObtainStyledAttributes != null) {
            color2 = typedArrayObtainStyledAttributes.getColor(5, 0);
        } else {
            color2 = 0;
        }
        this.b = color2;
        if (typedArrayObtainStyledAttributes != null) {
            dimensionPixelSize = typedArrayObtainStyledAttributes.getDimensionPixelSize(6, 0);
        } else {
            dimensionPixelSize = 0;
        }
        this.c = dimensionPixelSize;
        this.d = typedArrayObtainStyledAttributes != null ? typedArrayObtainStyledAttributes.getDimensionPixelSize(0, 0) : 0;
        if (typedArrayObtainStyledAttributes != null) {
            typedArrayObtainStyledAttributes.recycle();
        }
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        this.e = gradientDrawable2;
        int i2 = this.c;
        if (i2 > 0 && (i = this.b) != 0) {
            gradientDrawable2.setStroke(i2, i);
        }
        int i3 = this.a;
        if (i3 != 0 && (gradientDrawable = this.e) != null) {
            gradientDrawable.setColor(i3);
        }
        GradientDrawable gradientDrawable3 = this.e;
        if (gradientDrawable3 != null) {
            gradientDrawable3.setCornerRadius(this.d);
        }
        setBackground(this.e);
    }

    public final void LIZ(int i, int i2) {
        if (i > 0 && i2 != 0) {
            this.c = i;
            this.b = i2;
            GradientDrawable gradientDrawable = this.e;
            if (gradientDrawable != null) {
                gradientDrawable.mutate();
            }
            GradientDrawable gradientDrawable2 = this.e;
            if (gradientDrawable2 != null) {
                gradientDrawable2.setStroke(i, i2);
            }
        }
    }
}
