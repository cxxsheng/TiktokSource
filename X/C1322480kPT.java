package X;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import androidx.appcompat.widget.AppCompatEditText;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;

/* renamed from: X.0kPT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public class C1322480kPT extends AppCompatEditText {
    public static boolean a;

    public static void setEnableHostTypeface(boolean z) {
        a = z;
    }

    @Override // androidx.appcompat.widget.AppCompatEditText, android.widget.TextView, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.int13.dan.sen4.v.LiveEditText", "com_bytedance_android_livesdk_chatroom_replay_interactionmsg_danmaku_send_view_LiveEditText_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    public C1322480kPT(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        if (a && attributeSet != null) {
            attributeSet.getAttributeIntValue("https://schemas.android.com/apk/res/android", "textStyle", 0);
        }
    }
}
