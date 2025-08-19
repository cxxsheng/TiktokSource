package X;

import android.text.Spannable;
import android.view.MotionEvent;
import android.widget.TextView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0hau, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214250hau extends C1210910hVW {
    public static C1214250hau LIZ;

    public static C1214250hau LIZ() {
        if (LIZ == null) {
            LIZ = new C1214250hau();
        }
        return LIZ;
    }

    @Override // X.C1210910hVW, android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public final boolean onTouchEvent(TextView textView, Spannable spannable, MotionEvent motionEvent) {
        try {
            return super.onTouchEvent(textView, spannable, motionEvent);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.int.api.pub.ut.saf15", "otoe", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("SafeLinkMovementMethod", th.getMessage());
            return false;
        }
    }
}
