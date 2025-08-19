package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.view;

import X.C0XNL;
import X.InterfaceC834920WiN;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.widget.LinearLayout;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes14.dex */
public final class GiftListEdgeTransparentView extends LinearLayout {
    public float a;
    public float b;
    public InterfaceC834920WiN c;
    public final Paint d;
    public int[] e;
    public float[] f;
    public float g;
    public float h;
    public final Paint i;
    public int[] j;
    public float[] k;
    public float l;

    public final float getTopDrawSize() {
        return this.h;
    }

    public final InterfaceC834920WiN getTouchInterceptor() {
        return this.c;
    }

    public final void LIZ() {
        Paint paint = this.d;
        if (paint != null) {
            float f = this.g;
            paint.setShader(new LinearGradient(0.0f, f, 0.0f, f + this.h, this.e, this.f, Shader.TileMode.CLAMP));
        }
    }

    public final void setTopDrawSize(float f) {
        this.h = f;
    }

    public final void setTouchInterceptor(InterfaceC834920WiN interfaceC834920WiN) {
        this.c = interfaceC834920WiN;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent ev) {
        Intrinsics.checkNotNullParameter(ev, "ev");
        InterfaceC834920WiN interfaceC834920WiN = this.c;
        if (interfaceC834920WiN != null && interfaceC834920WiN.LIZIZ(ev)) {
            return false;
        }
        return super.dispatchTouchEvent(ev);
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.gi.pla.bu.di.v3.v.GiftListEdgeTransparentView", "com_bytedance_android_livesdk_gift_platform_business_dialog_v3_view_GiftListEdgeTransparentView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftListEdgeTransparentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
        this.e = new int[]{-1, 0};
        this.f = new float[]{0.0f, 1.0f};
        this.j = new int[]{-1, 0};
        this.k = new float[]{0.0f, 1.0f};
        Paint paint = new Paint(1);
        this.d = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
        Paint paint2 = new Paint(1);
        this.i = paint2;
        paint2.setStyle(Paint.Style.FILL);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.DST_OUT));
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        Paint paint;
        Paint paint2;
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.h <= 0.0f && this.l <= 0.0f) {
            return super.drawChild(canvas, view, j);
        }
        int iSaveLayer = canvas.saveLayer(0.0f, 0.0f, getWidth(), getHeight(), null, 31);
        boolean zDrawChild = super.drawChild(canvas, view, j);
        float f = this.h;
        if (f > 0.0f && (paint2 = this.d) != null) {
            float f2 = this.g;
            canvas.drawRect(0.0f, f2, this.a, f2 + f, paint2);
        }
        if (this.l > 0.0f && (paint = this.i) != null) {
            int iSave = canvas.save();
            canvas.rotate(180.0f, this.a / 2.0f, this.b / 2.0f);
            canvas.drawRect(0.0f, 0.0f, this.a, this.l, paint);
            canvas.restoreToCount(iSave);
        }
        canvas.restoreToCount(iSaveLayer);
        return zDrawChild;
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        LIZ();
        Paint paint = this.i;
        if (paint != null) {
            paint.setShader(new LinearGradient(0.0f, 0.0f, 0.0f, this.l, this.j, this.k, Shader.TileMode.CLAMP));
        }
        this.a = getWidth();
        this.b = getHeight();
    }
}
