package X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetAction;
import com.bytedance.android.ug.expore.widget.TaskPageAppWidgetProvider;
import com.example.ug.explore.api.widget.AppWidgetKey;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C464550I3m {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context, AppWidgetKey key) {
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Map<AppWidgetKey, TaskPageAppWidgetAction> map = C0I43.LIZ;
        Class<TaskPageAppWidgetProvider> cls = C0I43.LIZJ.get(key);
        if (cls == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName(context, cls));
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, cls.hashCode(), intent, 201326592);
        if (broadcast != null) {
            Object systemService = context.getSystemService("alarm");
            if ((systemService instanceof AlarmManager) && (alarmManager = (AlarmManager) systemService) != null) {
                alarmManager.cancel(broadcast);
            }
        }
    }

    public static void LIZ(Context context, AppWidgetKey key) {
        TaskPageAppWidgetAction taskPageAppWidgetAction;
        Long lValueOf;
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        int[] iArrLIZ = C0I43.LIZ(context, key);
        Class<TaskPageAppWidgetProvider> cls = C0I43.LIZJ.get(key);
        if (cls == null || (taskPageAppWidgetAction = C0I43.LIZ.get(key)) == null || (lValueOf = Long.valueOf(taskPageAppWidgetAction.LIZLLL())) == null || lValueOf.longValue() < 0 || iArrLIZ.length == 0) {
            return;
        }
        LIZIZ(context, key);
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName(context, cls));
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, cls.hashCode(), intent, 201326592);
        long jElapsedRealtime = SystemClock.elapsedRealtime() + lValueOf.longValue();
        Object systemService = context.getSystemService("alarm");
        if ((systemService instanceof AlarmManager) && (alarmManager = (AlarmManager) systemService) != null) {
            alarmManager.setRepeating(3, jElapsedRealtime, lValueOf.longValue(), broadcast);
        }
    }
}
