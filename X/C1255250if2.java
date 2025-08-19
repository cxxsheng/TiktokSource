package X;

import android.app.ActivityManager;
import android.app.ApplicationExitInfo;
import android.content.Context;
import android.os.Build;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0if2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1255250if2 {
    public static final AbstractC751550TTi LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        int i = Build.VERSION.SDK_INT;
        try {
            if (i >= 30) {
                Object systemService = context.getSystemService("activity");
                if (systemService != null) {
                    List<ApplicationExitInfo> historicalProcessExitReasons = ((ActivityManager) systemService).getHistoricalProcessExitReasons(context.getPackageName(), 0, 1);
                    Intrinsics.checkNotNullExpressionValue(historicalProcessExitReasons, "activityManager.getHisto…ontext.packageName, 0, 1)");
                    if (!historicalProcessExitReasons.isEmpty()) {
                        ApplicationExitInfo last = historicalProcessExitReasons.get(0);
                        Intrinsics.checkNotNullExpressionValue(last, "last");
                        long timestamp = last.getTimestamp();
                        return new C756240Tel(i, last.getReason(), last.getImportance(), last.getStatus(), timestamp, last.getPss(), last.getRss(), last.getDescription());
                    }
                    return new C751560TTj(i, "EmptyExitInfo");
                }
                throw new NullPointerException("null cannot be cast to non-null type android.app.ActivityManager");
            }
            return new C751560TTj(i, "LowSDKVersion");
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.wave.ki.UtilsKt", "glasapp2exii", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Throwable:");
            sb.append(th.getMessage());
            return new C751560TTj(i, StringBuilderCache.release(sb));
        }
    }
}
