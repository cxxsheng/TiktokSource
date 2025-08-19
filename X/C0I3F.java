package X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.appwidget.AppWidgetProviderInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.widget.template.AppWidgetKey;
import com.bytedance.widget.template.AppWidgetUtils;
import com.bytedance.widget.template.BaseAppWidgetAction;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3F, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I3F {
    public static final C0I3F LIZ = new C0I3F();

    public static void LIZIZ(Context context, AppWidgetKey key) {
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetUtils.LIZIZ().getClass();
        Class clsLIZJ = C0I3A.LIZJ(key);
        if (clsLIZJ == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName(context, (Class<?>) clsLIZJ));
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, clsLIZJ.hashCode(), intent, 201326592);
        if (broadcast != null) {
            Object systemService = context.getSystemService("alarm");
            if ((systemService instanceof AlarmManager) && (alarmManager = (AlarmManager) systemService) != null) {
                alarmManager.cancel(broadcast);
            }
        }
    }

    public static void LIZ(C0I3F c0i3f, Context context, AppWidgetKey key) {
        boolean z;
        Integer numValueOf;
        AlarmManager alarmManager;
        c0i3f.getClass();
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetUtils.LIZ().getClass();
        int[] iArrLIZIZ = C0I36.LIZIZ(context, key);
        if (iArrLIZIZ.length == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("widget ");
            sb.append(key.getValue());
            sb.append(" is not installed in this device, can not set alarm.");
            StringBuilderCache.release(sb);
            return;
        }
        AppWidgetUtils.LIZIZ().getClass();
        Class clsLIZJ = C0I3A.LIZJ(key);
        if (clsLIZJ == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("widget ");
        sb2.append(key.getValue());
        sb2.append(" is not registered in AndroidManifest, can not set alarm.");
        StringBuilderCache.release(sb2);
        AppWidgetProviderInfo appWidgetInfo = AppWidgetManager.getInstance(context).getAppWidgetInfo(ArraysKt___ArraysKt.first(iArrLIZIZ));
        Long lValueOf = null;
        if (appWidgetInfo == null || (numValueOf = Integer.valueOf(appWidgetInfo.updatePeriodMillis)) == null) {
            return;
        }
        if (numValueOf.intValue() > 0) {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("widget ");
            sb3.append(key.getValue());
            sb3.append(" has set updateIntervalMillis in xml, can not set alarm.");
            StringBuilderCache.release(sb3);
            return;
        }
        AppWidgetUtils.LIZIZ().getClass();
        BaseAppWidgetAction baseAppWidgetActionLIZ = C0I3A.LIZ(key);
        if (baseAppWidgetActionLIZ != null && (lValueOf = Long.valueOf(baseAppWidgetActionLIZ.LIZJ())) != null && lValueOf.longValue() >= 0) {
            LIZIZ(context, key);
            Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.setComponent(new ComponentName(context, (Class<?>) clsLIZJ));
            intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, clsLIZJ.hashCode(), intent, 201326592);
            long jElapsedRealtime = SystemClock.elapsedRealtime() + lValueOf.longValue();
            Object systemService = context.getSystemService("alarm");
            if (!(systemService instanceof AlarmManager) || (alarmManager = (AlarmManager) systemService) == null) {
                return;
            }
            alarmManager.setRepeating(3, jElapsedRealtime, lValueOf.longValue(), broadcast);
            return;
        }
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("widget ");
        sb4.append(key.getValue());
        sb4.append("'s interval ");
        sb4.append(lValueOf);
        sb4.append(" is invalid, can not set alarm.");
        StringBuilderCache.release(sb4);
    }
}
