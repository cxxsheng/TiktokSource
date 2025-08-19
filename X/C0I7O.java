package X;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.SystemClock;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.search.abtest.settings.SearchWidgetTriggerTimeSetting;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import kotlin.ranges.IntRange;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0I7O, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I7O {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(Context context, String className) {
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(className, "className");
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setClassName(context, className);
        intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
        PendingIntent broadcast = PendingIntent.getBroadcast(context, className.hashCode(), intent, 603979776);
        if (broadcast != null) {
            Object systemService = context.getSystemService("alarm");
            if ((systemService instanceof AlarmManager) && (alarmManager = (AlarmManager) systemService) != null) {
                alarmManager.cancel(broadcast);
            }
        }
    }

    public static void LIZ(long j, Context context, String className, int[] iArr) {
        AlarmManager alarmManager;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(className, "className");
        if (iArr != null && iArr.length != 0) {
            LIZIZ(context, className);
            Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.setClassName(context, className);
            intent.setAction("android.appwidget.action.APPWIDGET_UPDATE");
            Bundle bundle = new Bundle();
            bundle.putIntArray("appWidgetIds", iArr);
            intent.putExtras(bundle);
            intent.putExtra("origin_data", "alarm_update");
            PendingIntent broadcast = PendingIntent.getBroadcast(context, className.hashCode(), intent, 335544320);
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            float fFloatValue = ((Number) SearchWidgetTriggerTimeSetting.LIZ.getValue()).floatValue();
            float f = j;
            float f2 = 1;
            long jRandom = jElapsedRealtime + RangesKt___RangesKt.random(new IntRange((int) ((f2 - fFloatValue) * f), (int) (f * (f2 + fFloatValue))), Random.Default);
            Object systemService = context.getSystemService("alarm");
            if ((systemService instanceof AlarmManager) && (alarmManager = (AlarmManager) systemService) != null) {
                try {
                    alarmManager.setRepeating(3, jRandom, j, broadcast);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.h.sea365", "stper18ref", "java/lang/Exception", ProfileManager.VERSION);
                    EnsureManager.ensureNotReachHere(e);
                }
            }
        }
    }
}
