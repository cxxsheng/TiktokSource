package X;

import android.app.Application;
import android.content.SharedPreferences;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Calendar;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0wP3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783500wP3 {
    public static SharedPreferences LIZ;

    public static SharedPreferences LIZIZ(BdpAppContext bdpAppContext) {
        Application applicationContext = bdpAppContext.getApplicationContext();
        if (LIZ == null) {
            LIZ = C0JRY.LIZIZ(applicationContext, "minigame_local_limit_style");
        }
        SharedPreferences sharedPreferences = LIZ;
        if (sharedPreferences == null) {
            SharedPreferences sharedPreferencesLIZIZ = C0JRY.LIZIZ(applicationContext, "minigame_local_limit_style");
            Intrinsics.checkNotNullExpressionValue(sharedPreferencesLIZIZ, "getSharedPreferences(con…, getFileKey(appContext))");
            return sharedPreferencesLIZIZ;
        }
        return sharedPreferences;
    }

    public static String LIZJ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append("_limit_");
        sb.append(str2);
        sb.append("style_times");
        return StringBuilderCache.release(sb);
    }

    public static long LIZLLL(BdpAppContext bdpAppContext, String str) {
        Date date = new Date(LIZIZ(bdpAppContext).getLong("local_limit_time", 0L));
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date);
        if (calendar.get(0) == calendar2.get(0) && calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6)) {
            return LIZIZ(bdpAppContext).getLong(str, 0L);
        }
        LIZIZ(bdpAppContext).edit().clear().putLong("local_limit_time", System.currentTimeMillis()).apply();
        return 0L;
    }

    public static boolean LIZ(BdpAppContext appContext, int i, String styleType) {
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(styleType, "styleType");
        JSONObject jSONObjectLIZIZ = C472780IZd.LIZIZ("mgl_grid_game_limit");
        if (jSONObjectLIZIZ != null && (jSONObjectOptJSONObject = jSONObjectLIZIZ.optJSONObject("grid_ad")) != null) {
            i = jSONObjectOptJSONObject.optInt(styleType, i);
        }
        long jLIZLLL = LIZLLL(appContext, LIZJ("grid_ad", styleType));
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkLimit:  ");
        sb.append("grid_ad");
        sb.append("  ");
        sb.append(styleType);
        sb.append("  ");
        sb.append(i);
        sb.append("  ");
        sb.append(jLIZLLL);
        BdpLogger.d("GameLimitManager", StringBuilderCache.release(sb));
        if (jLIZLLL >= i) {
            return true;
        }
        return false;
    }
}
