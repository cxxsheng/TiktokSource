package X;

import android.app.PendingIntent;
import android.appwidget.AppWidgetManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetMappingsUtil;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I4L, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I4L {
    public static void LIZ(Context context, AppWidgetKey key) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(key, "key");
        Intent intent = new Intent();
        intent.setAction("com.ss.android.ugc.aweme.widget.APPWIDGET_INSTALLED");
        int i = Build.VERSION.SDK_INT;
        PendingIntent broadcast = PendingIntent.getBroadcast(context, 0, intent, 201326592);
        AppWidgetUtils.LIZ.getClass();
        AppWidgetUtils.LIZLLL().getClass();
        Class clsLIZIZ = AppWidgetMappingsUtil.LIZIZ(key);
        if (clsLIZIZ == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get ");
            sb.append(key.getValue());
            sb.append(" widget provider failed. provider not registered.");
            CrashlyticsWrapper.log(4, "DirectAddWidgetStrategy", StringBuilderCache.release(sb));
        }
        if (i >= 26) {
            try {
                AppWidgetManager appWidgetManager = AppWidgetManager.getInstance(context);
                Intrinsics.checkNotNull(clsLIZIZ);
                appWidgetManager.requestPinAppWidget(new ComponentName(context, (Class<?>) clsLIZIZ), null, broadcast);
            } catch (Throwable th) {
                Result.m1866constructorimpl(ResultKt.createFailure(th));
                return;
            }
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
    }
}
