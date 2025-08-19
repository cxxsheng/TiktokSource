package X;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0kPU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1322490kPU extends C1322480kPT {
    private float getMaxLineRight() {
        Layout layout = getLayout();
        float fMax = 0.0f;
        if (layout == null) {
            return 0.0f;
        }
        for (int i = 0; i < layout.getLineCount(); i++) {
            fMax = Math.max(fMax, layout.getLineRight(i));
        }
        return fMax;
    }

    @Override // android.widget.TextView, android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
    }

    @Override // android.widget.TextView
    public void setTextColor(int i) {
        getPaint().setShader(null);
        super.setTextColor(i);
    }

    @Override // X.C1322480kPT, androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.sen4.v.GradientEditText", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_send_view_GradientEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1322490kPU(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        new Matrix();
        if (C1322480kPT.a && attributeSet != null) {
            attributeSet.getAttributeIntValue("https://schemas.android.com/apk/res/android", "textStyle", 0);
        }
    }
}
