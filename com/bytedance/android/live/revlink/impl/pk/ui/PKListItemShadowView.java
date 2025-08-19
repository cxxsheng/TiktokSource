package com.bytedance.android.live.revlink.impl.pk.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import defpackage.v2;

/* loaded from: classes12.dex */
public class PKListItemShadowView extends ConstraintLayout {
    public int a;
    public float b;
    public float c;
    public float d;
    public float e;
    public boolean f;
    public boolean g;
    public boolean h;
    public boolean i;
    public boolean j;
    public boolean k;

    @Override // android.view.View
    public int getSuggestedMinimumHeight() {
        return 0;
    }

    @Override // android.view.View
    public int getSuggestedMinimumWidth() {
        return 0;
    }

    public void setInvalidateShadowOnSizeChanged(boolean z) {
        this.j = z;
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
                CatcherTrace.reportThrowable(e, "c.b.a.l.rev.im.pk.ui.PKListItemShadowView", "com_bytedance_android_live_revlink_impl_pk_ui_PKListItemShadowView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public PKListItemShadowView(Context context, AttributeSet attributeSet) {
        int i;
        int i2;
        super(context, attributeSet);
        this.j = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f0402b5, R.attr.__res_0x7f04034b, R.attr.__res_0x7f040551, R.attr.__res_0x7f040552, R.attr.__res_0x7f04082a, R.attr.__res_0x7f040b09, R.attr.__res_0x7f040c12, R.attr.__res_0x7f040c18, R.attr.__res_0x7f040e0f}, 0, 0);
        if (typedArrayObtainStyledAttributes != null) {
            try {
                this.f = typedArrayObtainStyledAttributes.getBoolean(4, true);
                this.g = typedArrayObtainStyledAttributes.getBoolean(5, true);
                this.i = typedArrayObtainStyledAttributes.getBoolean(0, true);
                this.h = typedArrayObtainStyledAttributes.getBoolean(8, true);
                this.c = typedArrayObtainStyledAttributes.getDimension(1, 0.0f);
                this.b = typedArrayObtainStyledAttributes.getDimension(7, 0.0f);
                this.d = typedArrayObtainStyledAttributes.getDimension(2, 0.0f);
                this.e = typedArrayObtainStyledAttributes.getDimension(3, 0.0f);
                this.a = typedArrayObtainStyledAttributes.getColor(6, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(getResources(), R.color.__res_0x7f062166));
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        int iAbs = (int) (this.b + Math.abs(this.d));
        int iAbs2 = (int) (this.b + Math.abs(this.e));
        if (this.f) {
            i = iAbs;
        } else {
            i = 0;
        }
        if (this.h) {
            i2 = iAbs2;
        } else {
            i2 = 0;
        }
        setPadding(i, i2, this.g ? iAbs : 0, this.i ? iAbs2 : 0);
    }

    public final void D1(int i, int i2) {
        float f = this.c;
        float f2 = this.b;
        float f3 = this.d;
        float f4 = this.e;
        int i3 = this.a;
        Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(i, i2, Bitmap.Config.ARGB_8888);
        Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
        RectF rectF = new RectF(f2, f2, i - f2, i2 - f2);
        if (f4 > 0.0f) {
            rectF.top += f4;
            rectF.bottom -= f4;
        } else if (f4 < 0.0f) {
            rectF.top += Math.abs(f4);
            rectF.bottom -= Math.abs(f4);
        }
        if (f3 > 0.0f) {
            rectF.left += f3;
            rectF.right -= f3;
        } else if (f3 < 0.0f) {
            rectF.left += Math.abs(f3);
            rectF.right -= Math.abs(f3);
        }
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        paint.setColor(0);
        paint.setStyle(Paint.Style.FILL);
        if (!isInEditMode()) {
            paint.setShadowLayer(f2, f3, f4, i3);
        }
        canvas.drawRoundRect(rectF, f, f, paint);
        setBackground(new BitmapDrawable(getResources(), bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap));
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        if (i > 0 && i2 > 0) {
            if (getBackground() == null || this.j || this.k) {
                this.k = false;
                D1(i, i2);
            }
        }
    }

    @Override // androidx.constraintlayout.widget.ConstraintLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        if (this.k) {
            this.k = false;
            D1(i3 - i, i4 - i2);
        }
    }
}
