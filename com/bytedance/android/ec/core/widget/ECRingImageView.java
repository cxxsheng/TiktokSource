package com.bytedance.android.ec.core.widget;

import X.C0XNL;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.facebook.drawee.view.SimpleDraweeView;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class ECRingImageView extends SimpleDraweeView {
    public Pair<Integer, Integer> a;
    public Pair<Integer, Integer> b;
    public final Paint c;
    public final Path d;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    public final void swipeRing() {
        this.a = null;
        this.b = null;
        invalidate();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECRingImageView(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.w.ECRingImageView", "com_bytedance_android_ec_core_widget_ECRingImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x00ca  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void draw(android.graphics.Canvas r7) {
        /*
            r6 = this;
            java.lang.String r0 = "canvas"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            int r2 = r6.getWidth()
            float r3 = (float) r2
            r5 = 1073741824(0x40000000, float:2.0)
            float r3 = r3 / r5
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r4 = r6.b
            if (r4 == 0) goto L9b
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r6.a
            if (r0 == 0) goto Lca
            android.graphics.Paint r1 = r6.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r4)
            java.lang.Object r0 = r4.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.setColor(r0)
            android.graphics.Paint r0 = r6.c
            r7.drawCircle(r3, r3, r3, r0)
            android.graphics.Paint r1 = r6.c
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r6.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.setColor(r0)
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r6.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            float r0 = r0.floatValue()
            float r1 = r3 - r0
            android.graphics.Paint r0 = r6.c
            r7.drawCircle(r3, r3, r1, r0)
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r6.b
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 * 2
            int r4 = r2 - r0
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r6.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 * 2
            int r4 = r4 - r0
        L7b:
            android.graphics.Rect r1 = r7.getClipBounds()
            java.lang.String r0 = "getClipBounds(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            int r2 = r2 - r4
            r1.inset(r2, r2)
            android.graphics.Path r2 = r6.d
            r2.reset()
            float r1 = (float) r4
            float r1 = r1 / r5
            android.graphics.Path$Direction r0 = android.graphics.Path.Direction.CW
            r2.addCircle(r3, r3, r1, r0)
            r7.clipPath(r2)
            super.draw(r7)
            return
        L9b:
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r6.a
            if (r0 == 0) goto Lca
            android.graphics.Paint r1 = r6.c
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getFirst()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            r1.setColor(r0)
            android.graphics.Paint r0 = r6.c
            r7.drawCircle(r3, r3, r3, r0)
            kotlin.Pair<java.lang.Integer, java.lang.Integer> r0 = r6.a
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            java.lang.Object r0 = r0.getSecond()
            java.lang.Number r0 = (java.lang.Number) r0
            int r0 = r0.intValue()
            int r0 = r0 * 2
            int r4 = r2 - r0
            goto L7b
        Lca:
            r4 = r2
            goto L7b
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.widget.ECRingImageView.draw(android.graphics.Canvas):void");
    }

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public ECRingImageView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECRingImageView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        Paint paint = new Paint();
        paint.setAntiAlias(true);
        this.c = paint;
        this.d = new Path();
    }

    public static void setupRing$default(ECRingImageView eCRingImageView, int i, int i2, Integer num, Integer num2, int i3, Object obj) {
        if ((i3 & 4) != 0) {
            num = null;
        }
        if ((i3 & 8) != 0) {
            num2 = null;
        }
        eCRingImageView.getClass();
        if (i2 > 0) {
            eCRingImageView.a = new Pair<>(Integer.valueOf(i), Integer.valueOf(i2));
        }
        if (num != null && num2 != null && num2.intValue() > 0) {
            eCRingImageView.b = new Pair<>(num, num2);
        }
        eCRingImageView.invalidate();
    }
}
