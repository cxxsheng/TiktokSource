package X;

import android.content.Context;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.ss.android.agilelogger.ALog;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f5U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1117890f5U {
    public static void LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        ALog.e("ByAllianceWidgetHelper", "BDAlliance >>> start updateWidgetByAlliance");
        try {
            C464620I3t.LIZJ(context, null, AppWidgetKey.TASK_PAGE_APP_WIDGET);
        } catch (Exception e) {
            ALog.e("ByAllianceWidgetHelper", "BDPush-smp >>> BDAlliance >>> AwarenessService updateWidgetByAlliance error: " + e + ".message");
        }
    }
}
