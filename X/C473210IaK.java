package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.GlobalProxyLancet;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.base.utils.BdpAppKVUtil;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.Map;
import java.util.regex.Pattern;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0IaK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C473210IaK {
    public static final SharedPreferences LIZ;
    public static final SharedPreferences.Editor LIZIZ;

    static {
        Context contextLIZ = C473470Iak.LIZ();
        SharedPreferences processSafeSp = BdpAppKVUtil.getInstance().getProcessSafeSp(contextLIZ, "game_container_preference");
        Intrinsics.checkNotNullExpressionValue(processSafeSp, "getInstance().getProcess…ontext, STARK_PREFERENCE)");
        LIZ = processSafeSp;
        SharedPreferences.Editor editorEdit = processSafeSp.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "sharedPreference.edit()");
        LIZIZ = editorEdit;
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(contextLIZ, "game_container_preference", 0);
        Map<String, ?> all = sharedPreferences.getAll();
        Intrinsics.checkNotNullExpressionValue(all, "oldSP.all");
        boolean z = false;
        for (Map.Entry<String, ?> entry : all.entrySet()) {
            if (!LIZ.contains(entry.getKey())) {
                if (entry.getValue() instanceof String) {
                    SharedPreferences.Editor editor = LIZIZ;
                    String key = entry.getKey();
                    Object value = entry.getValue();
                    Intrinsics.checkNotNull(value, "null cannot be cast to non-null type kotlin.String");
                    editor.putString(key, (String) value);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("Preference key:");
                    sb.append(entry.getKey());
                    sb.append(" value:");
                    sb.append(entry.getValue());
                    sb.append(" re-saved");
                    BdpLogger.d("StarkPreference", StringBuilderCache.release(sb));
                } else if (entry.getValue() instanceof Long) {
                    SharedPreferences.Editor editor2 = LIZIZ;
                    String key2 = entry.getKey();
                    Object value2 = entry.getValue();
                    Intrinsics.checkNotNull(value2, "null cannot be cast to non-null type kotlin.Long");
                    editor2.putLong(key2, ((Long) value2).longValue());
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("Preference key:");
                    sb2.append(entry.getKey());
                    sb2.append(" value:");
                    sb2.append(entry.getValue());
                    sb2.append(" re-saved");
                    BdpLogger.d("StarkPreference", StringBuilderCache.release(sb2));
                } else if (entry.getValue() instanceof Integer) {
                    SharedPreferences.Editor editor3 = LIZIZ;
                    String key3 = entry.getKey();
                    Object value3 = entry.getValue();
                    Intrinsics.checkNotNull(value3, "null cannot be cast to non-null type kotlin.Int");
                    editor3.putInt(key3, ((Integer) value3).intValue());
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append("Preference key:");
                    sb3.append(entry.getKey());
                    sb3.append(" value:");
                    sb3.append(entry.getValue());
                    sb3.append(" re-saved");
                    BdpLogger.d("StarkPreference", StringBuilderCache.release(sb3));
                } else if (entry.getValue() instanceof Float) {
                    SharedPreferences.Editor editor4 = LIZIZ;
                    String key4 = entry.getKey();
                    Object value4 = entry.getValue();
                    Intrinsics.checkNotNull(value4, "null cannot be cast to non-null type kotlin.Float");
                    editor4.putFloat(key4, ((Float) value4).floatValue());
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("Preference key:");
                    sb4.append(entry.getKey());
                    sb4.append(" value:");
                    sb4.append(entry.getValue());
                    sb4.append(" re-saved");
                    BdpLogger.d("StarkPreference", StringBuilderCache.release(sb4));
                } else if (entry.getValue() instanceof Boolean) {
                    SharedPreferences.Editor editor5 = LIZIZ;
                    String key5 = entry.getKey();
                    Object value5 = entry.getValue();
                    Intrinsics.checkNotNull(value5, "null cannot be cast to non-null type kotlin.Boolean");
                    editor5.putBoolean(key5, ((Boolean) value5).booleanValue());
                    StringBuilder sb5 = StringBuilderCache.get();
                    sb5.append("Preference key:");
                    sb5.append(entry.getKey());
                    sb5.append(" value:");
                    sb5.append(entry.getValue());
                    sb5.append(" re-saved");
                    BdpLogger.d("StarkPreference", StringBuilderCache.release(sb5));
                } else {
                    StringBuilder sb6 = StringBuilderCache.get();
                    sb6.append("Preference key:");
                    sb6.append(entry.getKey());
                    sb6.append(" value:");
                    sb6.append(entry.getValue());
                    sb6.append(" not transfered");
                    BdpLogger.e("StarkPreference", StringBuilderCache.release(sb6));
                }
                z = true;
            }
        }
        if (z) {
            LIZIZ.apply();
            sharedPreferences.edit().clear().apply();
            BdpLogger.i("StarkPreference", "SharedPreference transfer success!");
        }
        SharedPreferences sharedPreferences2 = LIZ;
        if (!sharedPreferences2.contains("soft_links")) {
            JSONObject jSONObject = new JSONObject();
            SharedPreferences.Editor editorEdit2 = sharedPreferences2.edit();
            Pattern patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile("^[a-fA-F0-9]{32}$");
            Map<String, ?> all2 = sharedPreferences2.getAll();
            Intrinsics.checkNotNullExpressionValue(all2, "sharedPreference.all");
            for (Map.Entry<String, ?> entry2 : all2.entrySet()) {
                if (patternCom_ss_android_ugc_aweme_lancet_PatternProtectLancet_compile.matcher(entry2.getKey()).matches()) {
                    jSONObject.put(entry2.getKey(), entry2.getValue());
                    editorEdit2.remove(entry2.getKey());
                }
            }
            if (jSONObject.length() > 0) {
                editorEdit2.putString("soft_links", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                editorEdit2.apply();
                BdpLogger.i("StarkPreference", "SharedPreference soft_links transfer success!");
            }
        }
    }
}
