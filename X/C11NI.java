package X;

import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.11NI, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11NI {
    public static final /* synthetic */ int LIZ = 0;

    public static List LIZ(String str) {
        List arrayList;
        if (str == null || (arrayList = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{"_"}, false, 0, 6, (Object) null)) == null) {
            arrayList = new ArrayList();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("获取 itemKey parts = ");
        sb.append(arrayList);
        C11LO.LIZ("GameRecordSpUtils", StringBuilderCache.release(sb));
        if (arrayList.size() == 3) {
            return arrayList;
        }
        return null;
    }

    public static void LIZLLL(String str, JSONObject downloadInfo) {
        Intrinsics.checkNotNullParameter(downloadInfo, "downloadInfo");
        KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download_info", 0).edit().putString(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(downloadInfo)).apply();
    }

    public static void LIZIZ(JSONObject jSONObject, boolean z) {
        String strOptString;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_click_start", 0);
        if (jSONObject != null && (strOptString = jSONObject.optString("md5")) != null) {
            sharedPreferences.edit().putBoolean(strOptString, z).apply();
        }
    }

    public static void LIZJ(JSONObject jSONObject, boolean z) {
        String strOptString;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(C11NV.LIZ(), "sp_game_res_download_failed_flag", 0);
        if (jSONObject != null && (strOptString = jSONObject.optString("md5")) != null) {
            sharedPreferences.edit().putBoolean(strOptString, z).apply();
        }
    }
}
