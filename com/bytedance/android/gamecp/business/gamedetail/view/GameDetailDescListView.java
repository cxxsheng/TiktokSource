package com.bytedance.android.gamecp.business.gamedetail.view;

import X.C0XNL;
import X.C2065007wD;
import X.C826900WPd;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class GameDetailDescListView extends View {
    public final TextPaint a;
    public final Paint b;
    public final float c;
    public float d;
    public final float e;
    public final List<C2065007wD> f;
    public final float g;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public GameDetailDescListView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 4);
        Intrinsics.checkNotNullParameter(context, "context");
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
                CatcherTrace.reportThrowable(e, "c.b.a.g.bu.gam2.v.GameDetailDescListView", "com_bytedance_android_gamecp_business_gamedetail_view_GameDetailDescListView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LIZ(List<String> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        ((ArrayList) this.f).clear();
        if (!data.isEmpty()) {
            for (String str : data) {
                if (str.length() > 0) {
                    ((ArrayList) this.f).add(new C2065007wD(str, this.a.measureText(str)));
                }
            }
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        if (((ArrayList) this.f).size() > 0) {
            int width = getWidth();
            int height = getHeight();
            float f = this.g;
            float f2 = height;
            float f3 = ((f2 - this.a.getFontMetrics().top) - this.a.getFontMetrics().bottom) / 2.0f;
            float f4 = this.g;
            float f5 = f3 + f4;
            float f6 = this.d;
            float f7 = ((f2 + f6) / 2.0f) + f4;
            float f8 = f7 - f6;
            int size = ((ArrayList) this.f).size();
            for (int i = 0; i < size; i++) {
                C2065007wD c2065007wD = (C2065007wD) ((ArrayList) this.f).get(i);
                if (i == 0) {
                    float f9 = width;
                    if (c2065007wD.LIZIZ > f9) {
                        canvas.drawText(TextUtils.ellipsize(c2065007wD.LIZ, this.a, f9, TextUtils.TruncateAt.END).toString(), f, f5, this.a);
                        return;
                    }
                } else {
                    float f10 = this.c;
                    if (f + f10 + this.e + c2065007wD.LIZIZ > width) {
                        return;
                    }
                    canvas.drawRect(f, f8, f + f10, f7, this.b);
                    f = f + this.c + this.e;
                }
                canvas.drawText(c2065007wD.LIZ, f, f5, this.a);
                f = f + c2065007wD.LIZIZ + this.e;
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public GameDetailDescListView(Context context, AttributeSet attributeSet, int i) {
        attributeSet = (i & 2) != 0 ? null : attributeSet;
        Intrinsics.checkNotNullParameter(context, "context");
        super(context, attributeSet, 0);
        this.f = new ArrayList();
        float fLIZ = C826900WPd.LIZ(1.0f);
        this.g = fLIZ;
        this.e = 4 * fLIZ;
        this.c = fLIZ;
        this.d = UtilityKotlinExtentionsKt.LIZLLL(10);
        TextPaint textPaint = new TextPaint();
        this.a = textPaint;
        textPaint.setStyle(Paint.Style.FILL);
        textPaint.setTextSize(UtilityKotlinExtentionsKt.LIZLLL(11));
        textPaint.setTextAlign(Paint.Align.LEFT);
        textPaint.setAntiAlias(true);
        Paint paint = new Paint();
        this.b = paint;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
    }
}
