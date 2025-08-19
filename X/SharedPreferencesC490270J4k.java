package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.bdp.bdpbase.util.MglStorageUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.tt.miniapphost.AppBrandLogger;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0J4k, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class SharedPreferencesC490270J4k implements SharedPreferences {
    public final File a;
    public JSONObject b;

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
    }

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new SharedPreferencesEditorC490300J4n(this, this.b);
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        HashMap map = new HashMap();
        JSONArray jSONArrayNames = this.b.names();
        for (int i = 0; i < jSONArrayNames.length(); i++) {
            String strOptString = jSONArrayNames.optString(i);
            if (!TextUtils.isEmpty(strOptString)) {
                map.put(strOptString, this.b.opt(strOptString));
            }
        }
        return map;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00c3 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00de A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ() throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 254
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.SharedPreferencesC490270J4k.LIZIZ():void");
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return this.b.has(str);
    }

    public SharedPreferencesC490270J4k(File file) throws Throwable {
        this.a = file;
        LIZIZ();
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        return this.b.optBoolean(str, z);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        return this.b.optInt(str, i);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        return this.b.optLong(str, j);
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        return this.b.optString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f) {
        return (float) this.b.optDouble(str, f);
    }

    public static SharedPreferencesC490270J4k LIZJ(Context context, String str) {
        File fileLIZ = LIZ(context, str, null);
        if (fileLIZ == null) {
            return null;
        }
        try {
            return new SharedPreferencesC490270J4k(fileLIZ);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v2.io.mul9", "neins7", "java/io/IOException", ProfileManager.VERSION);
            AppBrandLogger.e("MP.SP.File", e);
            return null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.util.Set<java.lang.String>] */
    /* JADX WARN: Type inference failed for: r5v2, types: [java.util.HashSet] */
    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        JSONArray jSONArrayOptJSONArray = this.b.optJSONArray(str);
        if (jSONArrayOptJSONArray != null) {
            set = new HashSet<>();
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                set.add(String.valueOf(jSONArrayOptJSONArray.opt(i)));
            }
        }
        return set;
    }

    public static File LIZ(Context context, String str, String str2) {
        if (context != null && !TextUtils.isEmpty(str)) {
            String strRelease = "/minigame/mp_f_sp/";
            if (!TextUtils.isEmpty(str2)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("/minigame/mp_f_sp/");
                sb.append(str2);
                sb.append("/");
                strRelease = StringBuilderCache.release(sb);
            }
            File ctxFilesDir = MglStorageUtils.getCtxFilesDir(context, strRelease);
            if (!ctxFilesDir.exists() && !ctxFilesDir.mkdirs()) {
                return null;
            }
            File file = new File(ctxFilesDir, str);
            try {
                if (!file.exists()) {
                    if (!file.createNewFile()) {
                        return null;
                    }
                }
                if (!file.canRead() || !file.canWrite()) {
                    return null;
                }
                return file;
            } catch (IOException e) {
                CatcherTrace.reportThrowable(e, "c.mi.me.m.gam.mor.v2.io.mul9", "gfi", "java/io/IOException", ProfileManager.VERSION);
                AppBrandLogger.e("MP.SP.File", e);
            }
        }
        return null;
    }
}
