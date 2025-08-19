package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.0J4l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class SharedPreferencesC490280J4l implements SharedPreferences {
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
        return new SharedPreferencesEditorC490290J4m(this, this.b);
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

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        return this.b.has(str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ae A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x009c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:70:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public SharedPreferencesC490280J4l(java.io.File r11) throws java.lang.Throwable {
        /*
            r10 = this;
            r10.<init>()
            r10.a = r11
            java.lang.Class<X.0J4l> r8 = X.SharedPreferencesC490280J4l.class
            monitor-enter(r8)
            r7 = 0
            java.io.FileInputStream r4 = new java.io.FileInputStream     // Catch: java.lang.Throwable -> Lb4
            r4.<init>(r11)     // Catch: java.lang.Throwable -> Lb4
            java.io.RandomAccessFile r6 = new java.io.RandomAccessFile     // Catch: java.lang.Throwable -> L74
            java.lang.String r0 = "rw"
            r6.<init>(r11, r0)     // Catch: java.lang.Throwable -> L74
            java.nio.channels.FileChannel r0 = r6.getChannel()     // Catch: java.lang.Throwable -> L70
            java.nio.channels.FileLock r7 = r0.lock()     // Catch: java.lang.Throwable -> L70
            java.util.Scanner r1 = new java.util.Scanner     // Catch: java.lang.Throwable -> L70
            java.io.BufferedInputStream r0 = new java.io.BufferedInputStream     // Catch: java.lang.Throwable -> L70
            r0.<init>(r4)     // Catch: java.lang.Throwable -> L70
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L70
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L70
            r2.<init>()     // Catch: java.lang.Throwable -> L70
        L2c:
            boolean r0 = r1.hasNextLine()     // Catch: java.lang.Throwable -> L70
            if (r0 == 0) goto L3a
            java.lang.String r0 = r1.nextLine()     // Catch: java.lang.Throwable -> L70
            r2.append(r0)     // Catch: java.lang.Throwable -> L70
            goto L2c
        L3a:
            X.0Ayq r1 = new X.0Ayq     // Catch: java.lang.Throwable -> L70
            java.lang.String r0 = r2.toString()     // Catch: java.lang.Throwable -> L70
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L70
            org.json.JSONObject r0 = r1.LIZ()     // Catch: java.lang.Throwable -> L70
            r10.b = r0     // Catch: java.lang.Throwable -> L70
            r4.close()     // Catch: java.lang.Throwable -> L99
            if (r7 == 0) goto L5e
            r7.close()     // Catch: java.io.IOException -> L52 java.lang.Throwable -> Lc2
            goto L5e
        L52:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.lot3.sto1.MultiProcessSharedPreferences"
            java.lang.String r2 = "lod"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lc2
        L5e:
            r6.close()     // Catch: java.io.IOException -> L62 java.lang.Throwable -> Lc2
            goto L6e
        L62:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.lot3.sto1.MultiProcessSharedPreferences"
            java.lang.String r2 = "lod"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lc2
        L6e:
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lc2
            return
        L70:
            r5 = move-exception
            r9 = r7
            r7 = r6
            goto L76
        L74:
            r5 = move-exception
            r9 = r7
        L76:
            java.lang.String r3 = "c.b.a.lot3.sto1.MultiProcessSharedPreferences"
            java.lang.String r2 = "lod"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r5, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L95
            r4.close()     // Catch: java.lang.Throwable -> L85
            goto L94
        L85:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.lot3.sto1.MultiProcessSharedPreferences"
            java.lang.String r2 = "lod"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L95
            r5.addSuppressed(r4)     // Catch: java.lang.Throwable -> L95
        L94:
            throw r5     // Catch: java.lang.Throwable -> L95
        L95:
            r5 = move-exception
            r6 = r7
            r7 = r9
            goto L9a
        L99:
            r5 = move-exception
        L9a:
            if (r7 == 0) goto Lac
            r7.close()     // Catch: java.io.IOException -> La0 java.lang.Throwable -> Lc2
            goto Lac
        La0:
            r4 = move-exception
            java.lang.String r3 = "c.b.a.lot3.sto1.MultiProcessSharedPreferences"
            java.lang.String r2 = "lod"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lc2
        Lac:
            if (r6 == 0) goto Lc1
            r6.close()     // Catch: java.io.IOException -> Lb2 java.lang.Throwable -> Lc2
            goto Lc1
        Lb2:
            r4 = move-exception
            goto Lb6
        Lb4:
            r5 = move-exception
            goto Lc1
        Lb6:
            java.lang.String r3 = "c.b.a.lot3.sto1.MultiProcessSharedPreferences"
            java.lang.String r2 = "lod"
            java.lang.String r1 = "java/io/IOException"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> Lc2
        Lc1:
            throw r5     // Catch: java.lang.Throwable -> Lc2
        Lc2:
            r0 = move-exception
            monitor-exit(r8)     // Catch: java.lang.Throwable -> Lc2
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.SharedPreferencesC490280J4l.<init>(java.io.File):void");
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

    public static SharedPreferencesC490280J4l LIZ(Context context, String str) {
        if (context != null && !TextUtils.isEmpty(str)) {
            File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "/multi_process_sp_file/");
            if (file.exists() || file.mkdirs()) {
                File file2 = new File(file, str);
                try {
                    if (!file2.exists()) {
                        if (!file2.createNewFile()) {
                            return null;
                        }
                    }
                    if (file2.canRead() && file2.canWrite()) {
                        try {
                            return new SharedPreferencesC490280J4l(file2);
                        } catch (IOException e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.lot3.sto1.MultiProcessSharedPreferences", "neins7", "java/io/IOException", ProfileManager.VERSION);
                            return null;
                        }
                    }
                } catch (IOException e2) {
                    CatcherTrace.reportThrowable(e2, "c.b.a.lot3.sto1.MultiProcessSharedPreferences", "neins7", "java/io/IOException", ProfileManager.VERSION);
                    return null;
                }
            }
        }
        return null;
    }
}
