package X;

import android.app.Application;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.minigame.merge.appbase.base.info.HostAppInfoUtil;
import java.util.LinkedHashSet;
import java.util.Set;

/* renamed from: X.0JBt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C492180JBt {
    public final String LIZ;

    public final SharedPreferences LIZIZ() {
        Application hostApplication = HostAppInfoUtil.getHostApplication();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("mgl_subscribe_message_");
        sb.append(this.LIZ);
        return C0JRY.LIZIZ(hostApplication, StringBuilderCache.release(sb));
    }

    public final void LJFF() {
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ();
        for (String str : LIZIZ().getStringSet("no_ask_templates", new LinkedHashSet())) {
            SharedPreferences.Editor editorEdit = sharedPreferencesLIZIZ.edit();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("switch_");
            sb.append(str);
            editorEdit.remove(StringBuilderCache.release(sb)).apply();
        }
        sharedPreferencesLIZIZ.edit().remove("no_ask_templates").apply();
        sharedPreferencesLIZIZ.edit().remove("switch_main").apply();
    }

    public C492180JBt(String str) {
        this.LIZ = str;
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("template_");
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public final void LIZLLL(boolean z) {
        LIZIZ().edit().putBoolean("switch_main", z).apply();
    }

    public final C0JC0 LIZ(int i, int i2) {
        String str;
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ();
        if (i == 2) {
            str = "auth_config_game_update";
        } else if (i2 == 2) {
            str = "auth_config_persistent";
        } else {
            str = "auth_config_once";
        }
        return new C0JC0(new C477550IhK(sharedPreferencesLIZIZ.getString(str, "")).LIZ());
    }

    public final void LJ(String str, String str2, boolean z) {
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ();
        if (!LIZIZ().contains("switch_main")) {
            sharedPreferencesLIZIZ.edit().putBoolean("switch_main", true).apply();
        }
        SharedPreferences.Editor editorEdit = sharedPreferencesLIZIZ.edit();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("switch_");
        sb.append(str);
        editorEdit.putBoolean(StringBuilderCache.release(sb), z).apply();
        if (!TextUtils.isEmpty(str2)) {
            SharedPreferences.Editor editorEdit2 = sharedPreferencesLIZIZ.edit();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("title_");
            sb2.append(str);
            editorEdit2.putString(StringBuilderCache.release(sb2), str2).apply();
        }
        Set<String> stringSet = sharedPreferencesLIZIZ.getStringSet("no_ask_templates", null);
        if (stringSet == null) {
            stringSet = new LinkedHashSet<>();
        }
        stringSet.add(str);
        sharedPreferencesLIZIZ.edit().putStringSet("no_ask_templates", stringSet).apply();
    }
}
