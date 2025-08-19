package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.net.Uri;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.monitor.LiveTracingMonitor;
import com.bytedance.android.live.core.utils.JsonUtil;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONObject;

/* renamed from: X.0oYy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482130oYy {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Uri uri, String str) {
        String queryParameter;
        String strReplace$default = str;
        try {
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("\\$\\{([^}]*)\\}");
            Intrinsics.checkNotNullExpressionValue(patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile, "compile(...)");
            Matcher matcher = patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(strReplace$default);
            while (matcher.find()) {
                String strGroup = matcher.group();
                if (strGroup != null) {
                    List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) StringsKt__StringsKt.removeSuffix(StringsKt__StringsKt.removePrefix(strGroup, (CharSequence) "${"), (CharSequence) "}"), new String[]{"."}, false, 0, 6, (Object) null);
                    if (listSplit$default.size() == 2 && Intrinsics.areEqual((String) listSplit$default.get(0), "query") && uri != null && (queryParameter = uri.getQueryParameter((String) listSplit$default.get(1))) != null) {
                        strReplace$default = StringsKt__StringsJVMKt.replace$default(strReplace$default, strGroup, queryParameter, false, 4, (Object) null);
                    }
                }
            }
            return strReplace$default;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.cac4", "pady", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    public static void LIZIZ(Context context, String str, Map map, Function1 function1) {
        String strDecode;
        String string;
        Map map2;
        JsonPrimitive asJsonPrimitive;
        JsonElement jsonElement = (JsonElement) function1.invoke(str);
        if (jsonElement != null && (jsonElement instanceof JsonObject) && (asJsonPrimitive = ((JsonObject) jsonElement).getAsJsonPrimitive(str)) != null && asJsonPrimitive.isString()) {
            strDecode = asJsonPrimitive.getAsString();
        } else {
            strDecode = null;
        }
        if (strDecode == null || strDecode.length() == 0) {
            if (context != null) {
                try {
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, "xbridge-storage", 0);
                    if (sharedPreferences != null && sharedPreferences.contains(str) && (string = sharedPreferences.getString(str, null)) != null && (map2 = (Map) JsonUtil.parse(string, Map.class)) != null) {
                        strDecode = Uri.decode((String) map2.get("value"));
                        if (strDecode == null) {
                            return;
                        }
                    } else {
                        return;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.cac4", "reasto2fxbr", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                    return;
                }
            } else {
                return;
            }
        }
        if (strDecode.length() > 0) {
            map.put(str, GsonProtectorUtils.fromJson(C0E5W.LIZJ, strDecode, new TypeToken<HashMap<String, Object>>() { // from class: X.01is
            }.getType()));
        }
    }

    public static void LIZJ(boolean z, boolean z2, String str, String str2, Function2 function2) {
        String str3;
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("prefetch_data: ");
            sb.append(z);
            sb.append(", storage_data: ");
            sb.append(z2);
            C1484260ocP.LIZLLL("CacheParamUtil", StringBuilderCache.release(sb), false);
            JSONObject jSONObject = new JSONObject();
            if (!z) {
                if (z2) {
                    str3 = "only_storage";
                } else {
                    str3 = "null";
                }
            } else {
                str3 = "only_prefetch";
            }
            jSONObject.put("injectState", str3);
            if (str2 != null) {
                jSONObject.put("failedCause", str2);
            }
            LiveTracingMonitor.LIZIZ("ttlive_inject_data_to_props", LiveTracingMonitor.EventModule.hybrid, LiveTracingMonitor.EventType.BUSSINESS_API_CALL, 0, "", jSONObject, null, null);
            function2.invoke(str, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro1.cac4", "rres", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
