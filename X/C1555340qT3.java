package X;

import android.content.Context;
import android.graphics.Point;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.live.util.LiveLifeSaaSUtil;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;

/* renamed from: X.0qT3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1555340qT3 {
    public static int LIZ;
    public static int LIZIZ;

    public static int LIZ() {
        int i = LIZ;
        if (i > 0) {
            return i;
        }
        LIZJ();
        int i2 = LIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static int LIZIZ() {
        int i = LIZIZ;
        if (i > 0) {
            return i;
        }
        LIZJ();
        int i2 = LIZIZ;
        if (i2 <= 0) {
            return 0;
        }
        return i2;
    }

    public static void LIZJ() {
        WindowManager windowManager;
        Context contextLIZ = LiveLifeSaaSUtil.LIZ();
        try {
            Object systemService = contextLIZ.getSystemService("window");
            if ((systemService instanceof WindowManager) && (windowManager = (WindowManager) systemService) != null) {
                Display defaultDisplay = windowManager.getDefaultDisplay();
                if (defaultDisplay == null) {
                    return;
                }
                Point point = new Point();
                defaultDisplay.getRealSize(point);
                LIZ = point.y;
                LIZIZ = point.x;
            } else {
                DisplayMetrics displayMetrics = contextLIZ.getResources().getDisplayMetrics();
                LIZ = displayMetrics.heightPixels;
                LIZIZ = displayMetrics.widthPixels;
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.l.uti.scr49", "inscrsi", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
