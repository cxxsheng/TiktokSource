package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0aPB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937900aPB {
    public static SharedPreferences LIZ;
    public static long LIZIZ;

    public static SharedPreferences LIZ() {
        if (LIZ == null) {
            if (C937180aO1.LIZJ() == null) {
                C936970aNg.LIZ("getLocalSettingExtrasSharedPreferences - context is null", new Exception("getLocalSettingExtrasSharedPreferences - context is null"));
                return null;
            }
            LIZ = KevaSpAopHook.getSharedPreferences(C937180aO1.LIZJ(), "ttlive_setting_extra", 0);
        }
        return LIZ;
    }

    @JvmStatic
    public static final Map<String, String> LIZIZ() {
        String string;
        HashMap map = new HashMap();
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ != null && (string = sharedPreferencesLIZ.getString("dolphin_extra", "")) != null && !TextUtils.isEmpty(string)) {
            map.put("dolphin_extra", string);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("get setting dolphin extra: ");
            sb.append(string);
            C937920aPD.LIZ(StringBuilderCache.release(sb));
        }
        map.put("dolphin_incr", ProfileManager.VERSION);
        return map;
    }

    @JvmStatic
    public static final void LIZJ(JsonObject jsonObject) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        if (jsonObject != null && jsonObject.has("dolphin_extra")) {
            String asString = jsonObject.get("dolphin_extra").getAsString();
            SharedPreferences sharedPreferencesLIZ = LIZ();
            if (sharedPreferencesLIZ != null && (editorEdit = sharedPreferencesLIZ.edit()) != null && (editorPutString = editorEdit.putString("dolphin_extra", asString)) != null) {
                editorPutString.apply();
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("update dolphin extra: ");
            sb.append(asString);
            C937920aPD.LIZ(StringBuilderCache.release(sb));
        }
    }
}
