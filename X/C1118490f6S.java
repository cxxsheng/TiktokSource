package X;

import android.appwidget.AppWidgetManager;
import android.content.Context;
import android.os.Bundle;
import android.util.TypedValue;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.search.api.appwidget.SearchWidgetKevaHelper;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;

/* renamed from: X.0f6S, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1118490f6S {
    public static final /* synthetic */ int LIZ = 0;

    public static Pair LIZJ(int i, Context context) {
        int iLIZIZ;
        int iLIZIZ2;
        Intrinsics.checkNotNullParameter(context, "context");
        if (AppContextManager.INSTANCE.getApplicationContext().getResources().getConfiguration().orientation == 1) {
            iLIZIZ = LIZIZ(i, context, "appWidgetMinWidth");
            iLIZIZ2 = LIZIZ(i, context, "appWidgetMaxHeight");
        } else {
            iLIZIZ = LIZIZ(i, context, "appWidgetMaxWidth");
            iLIZIZ2 = LIZIZ(i, context, "appWidgetMinHeight");
        }
        return TuplesKt.to(Integer.valueOf(C0ZPD.LIZ(iLIZIZ, context)), Integer.valueOf(C0ZPD.LIZ(iLIZIZ2, context)));
    }

    public static int LIZ(int i, Context context, String str) {
        String string;
        int i2 = AppWidgetManager.getInstance(context).getAppWidgetOptions(i).getInt(str, 0);
        if (i2 == 0) {
            try {
                Bundle appWidgetOptions = AppWidgetManager.getInstance(AppContextManager.INSTANCE.getApplicationContext()).getAppWidgetOptions(i);
                if (appWidgetOptions != null) {
                    string = appWidgetOptions.getString("addWidgetType");
                } else {
                    string = null;
                }
                if (!SearchWidgetKevaHelper.LIZ().getBoolean("is_new_widget_" + i, false) && string != null) {
                    if (string.length() != 0) {
                        return 0;
                    }
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.w.h.sea332", "gwidheindp", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "search widget get height error");
            }
            if (C3221016q.LIZ && RomUtils.isVivoRom()) {
                return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, 380, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2;
            }
            return MathKt__MathJVMKt.roundToInt(TypedValue.applyDimension(1, ScreenUtils.getScreenWidth(context), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics())) / 2;
        }
        return i2;
    }

    public static int LIZIZ(int i, Context context, String str) {
        int i2 = AppWidgetManager.getInstance(context).getAppWidgetOptions(i).getInt(str, 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("getWidgetSizeInDp: width: ");
        sb.append(i2);
        sb.append(", density: ");
        sb.append(context.getResources().getDisplayMetrics().density);
        sb.append(", ");
        C1181130gjU.LIZ("SearchWidgetSizeHelper", StringBuilderCache.release(sb));
        float f = 0.85f;
        if (i2 == 0) {
            float f2 = C3235017e.LIZ;
            if (f2 > 0.0f) {
                f = f2;
            }
            if (C3221016q.LIZ && RomUtils.isVivoRom()) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("getWidgetSizeInDp: 修复 vivo 适配问题, width: ");
                sb2.append(i2);
                sb2.append(", ratio: ");
                sb2.append(f);
                C1181130gjU.LIZ("SearchWidgetSizeHelper", StringBuilderCache.release(sb2));
                return MathKt__MathJVMKt.roundToInt(380 * f);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("getWidgetSizeInDp: 获取默认屏宽 width: ");
            sb3.append(i2);
            sb3.append(", ratio: ");
            sb3.append(f);
            C1181130gjU.LIZ("SearchWidgetSizeHelper", StringBuilderCache.release(sb3));
            return (int) ((ScreenUtils.getScreenWidth(context) / context.getResources().getDisplayMetrics().density) * f);
        }
        if (!RomUtils.isVivoRom() && !C176000fD.LIZ) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("getWidgetSizeInDp: widget width: ");
            sb4.append(i2);
            C1181130gjU.LIZ("SearchWidgetSizeHelper", StringBuilderCache.release(sb4));
            return i2;
        }
        float f3 = C3235017e.LIZ;
        if (f3 > 0.0f) {
            f = f3;
        }
        int screenWidth = (int) ((ScreenUtils.getScreenWidth(context) / context.getResources().getDisplayMetrics().density) * f);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("getWidgetSizeInDp: widgetWidthByScreenWidth: ");
        sb5.append(screenWidth);
        C1181130gjU.LIZ("SearchWidgetSizeHelper", StringBuilderCache.release(sb5));
        return screenWidth;
    }
}
