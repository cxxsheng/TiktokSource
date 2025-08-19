package X;

import android.content.Context;
import com.bytedance.android.ug.expore.widget.WidgetServiceImpl;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.example.ug.explore.api.keva.AppWidgetKevaHelper;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.guide.init.InitWidgetSDKUtils;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.agilelogger.ALog;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0evM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1111610evM {
    public static void LIZ(Context context) {
        AppWidgetKey appWidgetKeyLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        String string = AppWidgetKevaHelper.LIZ().getString("use_xiaomi_open_shortcut_to_add_recode", null);
        if (string != null && (appWidgetKeyLIZIZ = C1117860f5R.LIZIZ(string)) != null) {
            AppWidgetKevaHelper.LIZ().erase("use_xiaomi_open_shortcut_to_add_recode");
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZIZ().getClass();
            boolean zLJIIIIZZ = InstallStatusUtil.LJIIIIZZ(appWidgetKeyLIZIZ);
            C439870H6o.LIZ.getClass();
            boolean z = true;
            if (C439870H6o.LIZ(context) == 1 && !zLJIIIIZZ) {
                WidgetServiceImpl.LJIILJJIL().LIZ("ug_desktop_app_mid_show", "", "", "system_guide", "0", "");
                WidgetServiceImpl.LJIILJJIL().LIZ("ug_desktop_app_mid_click", "", "", "system_guide", "0", "");
                C0I4L.LIZ(AppContextManager.INSTANCE.getApplicationContext(), appWidgetKeyLIZIZ);
                zLJIIIIZZ = true;
            }
            if (System.currentTimeMillis() - AppWidgetKevaHelper.LIZ().getLong("xiaomi_jump_to_shortcut_time", 0L) >= 180000) {
                z = false;
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("is in time: ");
            sb.append(z);
            ALog.i("XiaomiPermissionWidgetStrategy", StringBuilderCache.release(sb));
            if (z && zLJIIIIZZ) {
                try {
                    InitWidgetSDKUtils.LIZ.showToast("小组件已添加至桌面");
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
            }
        }
    }
}
