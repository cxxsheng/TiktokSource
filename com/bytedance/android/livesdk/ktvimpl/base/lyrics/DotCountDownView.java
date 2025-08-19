package com.bytedance.android.livesdk.ktvimpl.base.lyrics;

import X.C0XNL;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes12.dex */
public final class DotCountDownView extends View {
    public int dotCount;
    public float dotRadius;
    public float dotSpace;
    public final Paint paint;

    public boolean com_bytedance_android_livesdk_ktvimpl_base_lyrics_DotCountDownView__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_livesdk_ktvimpl_base_lyrics_DotCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public final void updateDotCount(int i) {
        this.dotCount = i;
        invalidate();
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        super.onDraw(canvas);
        int i = this.dotCount;
        if (i < 1) {
            return;
        }
        for (int i2 = i - 1; -1 < i2; i2--) {
            canvas.drawCircle(this.dotRadius + (i2 * this.dotSpace), canvas.getHeight() / 2.0f, this.dotRadius, this.paint);
        }
    }

    public DotCountDownView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.dotCount = 3;
        this.dotSpace = UtilityKotlinExtentionsKt.LJIIIZ(10);
        this.dotRadius = UtilityKotlinExtentionsKt.LJIIIZ(2);
        Paint paint = new Paint(1);
        paint.setStyle(Paint.Style.FILL);
        paint.setColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#ffffff"));
        this.paint = paint;
    }

    public static boolean com_bytedance_android_livesdk_ktvimpl_base_lyrics_DotCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(DotCountDownView dotCountDownView, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(dotCountDownView.com_bytedance_android_livesdk_ktvimpl_base_lyrics_DotCountDownView__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, dotCountDownView);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ktv.ba.lyr1.DotCountDownView", "com_bytedance_android_livesdk_ktvimpl_base_lyrics_DotCountDownView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }
}
