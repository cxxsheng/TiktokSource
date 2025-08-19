package X;

import android.text.Layout;
import android.widget.TextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0hVk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1211050hVk {
    public static int LIZIZ(TextView textView) {
        int compoundDrawablePadding = 0;
        if (textView.getCompoundDrawables()[0] != null) {
            compoundDrawablePadding = textView.getCompoundDrawablePadding() + textView.getCompoundDrawables()[0].getIntrinsicWidth();
        }
        return compoundDrawablePadding + textView.getPaddingLeft();
    }

    public static int LIZJ(TextView textView) {
        int intrinsicHeight;
        if (textView.getCompoundDrawables()[1] != null) {
            intrinsicHeight = textView.getCompoundDrawables()[1].getIntrinsicHeight() + textView.getCompoundDrawablePadding();
        } else {
            intrinsicHeight = 0;
        }
        return intrinsicHeight + textView.getPaddingTop();
    }

    public static int LIZ(TextView textView, int i, int i2) {
        int iLIZIZ = i - LIZIZ(textView);
        int iLIZJ = i2 - LIZJ(textView);
        Layout layout = textView.getLayout();
        if (layout != null) {
            try {
                int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(iLIZJ), iLIZIZ);
                if (((int) layout.getPrimaryHorizontal(offsetForHorizontal)) > iLIZIZ) {
                    return layout.getOffsetToLeftOf(offsetForHorizontal);
                }
                return offsetForHorizontal;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ai.commonbiz.mar4.com.ut.TextLayoutUtil", "getTextViewCharIndexByLayoutAndXYPosition", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return -1;
    }
}
