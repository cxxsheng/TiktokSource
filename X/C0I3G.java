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
import com.example.ug.explore.api.experiment.UgOptimizeWidgetRefreshSetting;
import com.example.ug.explore.api.experiment.UgUseAccurateAlarmRefreshExp;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.template.BaseAppWidgetAction;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3G, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I3G {
    public static final C0I3G LIZ = new C0I3G();

    public static void LIZIZ(Context context, AppWidgetKey key) {
        AlarmManager alarmManager;
        AlarmManager alarmManager2;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(key);
        if (clsLIZIZ == null) {
            return;
        }
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setComponent(new ComponentName(context, (Class<?>) clsLIZIZ));
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        intent.putExtra("origin_data", "alarm_update");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, clsLIZIZ.hashCode(), intent, 201326592);
        if (broadcast != null) {
            Object systemService = context.getSystemService("alarm");
            if ((systemService instanceof AlarmManager) && (alarmManager2 = (AlarmManager) systemService) != null) {
                alarmManager2.cancel(broadcast);
            }
        }
        AppWidgetUtils.LIZLLL().getClass();
        Class clsLIZIZ2 = AppWidgetMappingsUtil.LIZIZ(key);
        if (clsLIZIZ2 != null) {
            Intent intent2 = new Intent();
            intent2.setPackage(context.getPackageName());
            intent2.setComponent(new ComponentName(context, (Class<?>) clsLIZIZ2));
            intent2.setAction("android.appwidget.action.APPWIDGET_UPDATE");
            intent2.putExtra("origin_data", "alarm_update_accurate");
            PendingIntent broadcast2 = PendingIntent.getBroadcast(context, clsLIZIZ2.hashCode(), intent2, 201326592);
            if (broadcast2 != null) {
                Object systemService2 = context.getSystemService("alarm");
                if ((systemService2 instanceof AlarmManager) && (alarmManager = (AlarmManager) systemService2) != null) {
                    alarmManager.cancel(broadcast2);
                }
            }
        }
    }

    public static void LIZ(Context context, AppWidgetKey key, boolean z) {
        boolean z2;
        int i;
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZIZ().getClass();
        int[] iArrLJ = InstallStatusUtil.LJ(context, key);
        boolean z3 = true;
        if (iArrLJ.length == 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("widget ");
            sb.append(key.getValue());
            sb.append(" is not installed in this device, can not set alarm.");
            CrashlyticsWrapper.log(4, "AlarmManagerUtil", StringBuilderCache.release(sb));
            return;
        }
        AppWidgetUtils.LIZLLL().getClass();
        Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(key);
        if (clsLIZIZ == null) {
            return;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("widget ");
        sb2.append(key.getValue());
        sb2.append(" is not registered in AndroidManifest, can not set alarm.");
        CrashlyticsWrapper.log(4, "AlarmManagerUtil", StringBuilderCache.release(sb2));
        AppWidgetProviderInfo appWidgetInfo = AppWidgetManager.getInstance(context).getAppWidgetInfo(ArraysKt___ArraysKt.first(iArrLJ));
        if (appWidgetInfo != null) {
            if (appWidgetInfo.updatePeriodMillis > 0 && !z) {
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("widget ");
                sb3.append(key.getValue());
                sb3.append(" has set updateIntervalMillis in xml, can not set alarm.");
                CrashlyticsWrapper.log(4, "AlarmManagerUtil", StringBuilderCache.release(sb3));
                return;
            }
            AppWidgetUtils.LIZLLL().getClass();
            BaseAppWidgetAction baseAppWidgetActionLIZ = AppWidgetMappingsUtil.LIZ(key);
            Long lValueOf = null;
            if (baseAppWidgetActionLIZ != null && (lValueOf = Long.valueOf(baseAppWidgetActionLIZ.LJIJJLI())) != null && lValueOf.longValue() >= 0) {
                LIZIZ(context, key);
                Intent intent = new Intent();
                intent.setPackage(context.getPackageName());
                intent.setComponent(new ComponentName(context, (Class<?>) clsLIZIZ));
                intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
                Lazy lazy = UgUseAccurateAlarmRefreshExp.LIZ;
                if (!((Boolean) UgUseAccurateAlarmRefreshExp.LIZ.getValue()).booleanValue() || !((ArrayList) UgOptimizeWidgetRefreshSetting.LIZIZ.getValue()).contains(key.getValue())) {
                    z3 = false;
                }
                if (z3) {
                    intent.putExtra("origin_data", "alarm_update_accurate");
                    i = 2;
                } else {
                    intent.putExtra("origin_data", "alarm_update");
                    i = 3;
                }
                PendingIntent broadcast = PendingIntent.getBroadcast(context, clsLIZIZ.hashCode(), intent, 201326592);
                long jElapsedRealtime = SystemClock.elapsedRealtime() + lValueOf.longValue();
                Object systemService = context.getSystemService("alarm");
                if ((systemService instanceof AlarmManager) && (alarmManager = (AlarmManager) systemService) != null) {
                    alarmManager.setRepeating(i, jElapsedRealtime, lValueOf.longValue(), broadcast);
                    return;
                }
                return;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("widget ");
            sb4.append(key.getValue());
            sb4.append("'s interval ");
            sb4.append(lValueOf);
            sb4.append(" is invalid, can not set alarm.");
            CrashlyticsWrapper.log(4, "AlarmManagerUtil", StringBuilderCache.release(sb4));
        }
    }
}
