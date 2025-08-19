package com.bytedance.android.livesdk.chatroom.ui;

import X.C0XNL;
import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.lancet.ImageStopLossLanect;
import defpackage.v2;

/* loaded from: classes12.dex */
public class LiveRoundDraweeImageView extends HSImageView {
    public final int a;
    public final int b;
    public final int c;
    public final int d;

    @Override // com.facebook.drawee.view.DraweeView, android.widget.ImageView, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        ImageStopLossLanect.clearImage(this);
    }

    @Override // com.bytedance.android.live.core.widget.HSImageView, com.facebook.drawee.view.SimpleDraweeView, com.facebook.drawee.view.GenericDraweeView, com.facebook.drawee.view.DraweeView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.ui.LiveRoundDraweeImageView", "com_bytedance_android_livesdk_chatroom_ui_LiveRoundDraweeImageView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // android.widget.ImageView, android.view.View
    public final void onDraw(Canvas canvas) {
        int width = getWidth();
        int height = getHeight();
        int iMax = Math.max(this.a, this.c) + Math.max(this.b, this.d);
        int iMax2 = Math.max(this.a, this.b) + Math.max(this.c, this.d);
        if (width >= iMax && height > iMax2) {
            Path path = new Path();
            path.moveTo(this.a, 0.0f);
            path.lineTo(width - this.b, 0.0f);
            float f = width;
            path.quadTo(f, 0.0f, f, this.b);
            path.lineTo(f, height - this.d);
            float f2 = height;
            path.quadTo(f, f2, width - this.d, f2);
            path.lineTo(this.c, f2);
            path.quadTo(0.0f, f2, 0.0f, height - this.c);
            path.lineTo(0.0f, this.a);
            path.quadTo(0.0f, 0.0f, this.a, 0.0f);
            canvas.clipPath(path);
        }
        super.onDraw(canvas);
    }

    public LiveRoundDraweeImageView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, new int[]{R.attr.__res_0x7f040e98, R.attr.__res_0x7f040e99, R.attr.__res_0x7f040e9a, R.attr.__res_0x7f040e9b, R.attr.__res_0x7f040e9c});
            int dimensionPixelOffset = typedArrayObtainStyledAttributes.getDimensionPixelOffset(0, 0);
            int dimensionPixelOffset2 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(3, 0);
            this.a = dimensionPixelOffset2;
            int dimensionPixelOffset3 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(4, 0);
            this.b = dimensionPixelOffset3;
            int dimensionPixelOffset4 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(1, 0);
            this.c = dimensionPixelOffset4;
            int dimensionPixelOffset5 = typedArrayObtainStyledAttributes.getDimensionPixelOffset(2, 0);
            this.d = dimensionPixelOffset5;
            if (dimensionPixelOffset2 == 0) {
                this.a = dimensionPixelOffset;
            }
            if (dimensionPixelOffset3 == 0) {
                this.b = dimensionPixelOffset;
            }
            if (dimensionPixelOffset4 == 0) {
                this.c = dimensionPixelOffset;
            }
            if (dimensionPixelOffset5 == 0) {
                this.d = dimensionPixelOffset;
            }
            typedArrayObtainStyledAttributes.recycle();
        }
    }
}
