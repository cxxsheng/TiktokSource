package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Shader;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.livesdk.chatroom.ui.StrokeTextView;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.049v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C10948049v extends StrokeTextView {
    public LinearGradient f;
    public final Matrix g;

    private final float getMaxLineRight() {
        Layout layout = getLayout();
        float fMax = 0.0f;
        if (layout == null) {
            return 0.0f;
        }
        int lineCount = layout.getLineCount();
        for (int i = 0; i < lineCount; i++) {
            fMax = Math.max(fMax, layout.getLineRight(i));
        }
        return fMax;
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        this.f = null;
        getPaint().setShader(null);
        super.setTextColor(i);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.StrokeTextView, android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        if (this.f != null && getLayout() != null) {
            this.g.reset();
            this.g.setScale(getMaxLineRight(), getLayout().getHeight(), 0.0f, 0.0f);
            LinearGradient linearGradient = this.f;
            if (linearGradient != null) {
                linearGradient.setLocalMatrix(this.g);
            }
        }
        super.onDraw(canvas);
    }

    @Override // com.bytedance.android.livesdk.chatroom.ui.StrokeTextView, androidx.appcompat.widget.AppCompatTextView, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.bar.VSDanmakuTextView", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_barrage_VSDanmakuTextView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public final void LJIJJLI(int i, int i2) {
        this.f = new LinearGradient(0.0f, 1.0f, 1.0f, 1.0f, i, i2, Shader.TileMode.CLAMP);
        getPaint().setShader(this.f);
        invalidate();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C10948049v(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.g = new Matrix();
    }
}
