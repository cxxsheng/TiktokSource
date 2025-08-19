package X;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import androidx.appcompat.widget.AppCompatTextView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.livesdk.experiment.LiveProfileVSTabLargeFontExp;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Zle, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C913390Zle {
    public static int LIZ = -1;
    public static int LIZIZ = -1;

    public static int LIZ(Context context) {
        int i = LIZIZ;
        if (i > 0) {
            return i;
        }
        if (context == null) {
            return 0;
        }
        LIZJ(context);
        int i2 = LIZIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int LIZIZ(Context context) {
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        if (context == null) {
            return 0;
        }
        LIZJ(context);
        int i2 = LIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static void LIZJ(Context context) {
        if (context == null) {
            return;
        }
        try {
            WindowManager windowManager = (WindowManager) context.getSystemService("window");
            if (windowManager != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                if (defaultDisplay == null) {
                    return;
                }
                defaultDisplay.getRealSize(point);
                LIZIZ = point.y;
                LIZ = point.x;
                return;
            }
            DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
            LIZIZ = displayMetrics.heightPixels;
            LIZ = displayMetrics.widthPixels;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.li.ut.scr55", "inscrsi", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    public static void LIZLLL(AppCompatTextView appCompatTextView, Float f) {
        if (((Number) LiveProfileVSTabLargeFontExp.LIZ.getValue()).intValue() == 1) {
            appCompatTextView.setTextSize(2, f.floatValue());
        } else {
            appCompatTextView.setTextSize(0, C1621630sBy.LIZIZ(f.floatValue()));
        }
    }
}
