package X;

import android.content.SharedPreferences;
import android.util.ArrayMap;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0Ayu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class SharedPreferencesC284610Ayu implements SharedPreferences {
    public final SharedPreferences a;
    public volatile ConcurrentHashMap<String, Object> b;

    @Override // android.content.SharedPreferences
    public final SharedPreferences.Editor edit() {
        return new SharedPreferences.Editor() { // from class: X.0Ayp
            public boolean LIZ;
            public Map<String, Object> LIZIZ = new ArrayMap();

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor clear() {
                this.LIZ = true;
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final void apply() {
                commit();
            }

            /* JADX WARN: Removed duplicated region for block: B:38:0x00ac  */
            /* JADX WARN: Removed duplicated region for block: B:53:0x00b9 A[SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:54:0x00b0 A[SYNTHETIC] */
            @Override // android.content.SharedPreferences.Editor
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final boolean commit() {
                /*
                    r8 = this;
                    X.0Ayu r0 = r8.LIZJ
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r0.b
                    if (r0 == 0) goto L10
                    X.0Ayu r0 = r8.LIZJ
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r0.b
                    boolean r0 = r0.isEmpty()
                    if (r0 == 0) goto L15
                L10:
                    X.0Ayu r0 = r8.LIZJ
                    r0.LIZ()
                L15:
                    java.util.Map<java.lang.String, java.lang.Object> r3 = r8.LIZIZ
                    boolean r1 = r8.LIZ
                    X.0Ayu r0 = r8.LIZJ
                    android.content.SharedPreferences r0 = r0.a
                    android.content.SharedPreferences$Editor r4 = r0.edit()
                    if (r1 == 0) goto L2d
                    r4.clear()
                    X.0Ayu r0 = r8.LIZJ
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r0.b
                    r0.clear()
                L2d:
                    monitor-enter(r3)
                    java.util.Set r0 = r3.entrySet()     // Catch: java.lang.Throwable -> Ld4
                    java.util.Iterator r7 = r0.iterator()     // Catch: java.lang.Throwable -> Ld4
                L36:
                    boolean r0 = r7.hasNext()     // Catch: java.lang.Throwable -> Ld4
                    r6 = 1
                    r1 = 0
                    if (r0 == 0) goto Lc2
                    java.lang.Object r0 = r7.next()     // Catch: java.lang.Throwable -> Ld4
                    java.util.Map$Entry r0 = (java.util.Map.Entry) r0     // Catch: java.lang.Throwable -> Ld4
                    java.lang.Object r2 = r0.getKey()     // Catch: java.lang.Throwable -> Ld4
                    java.lang.String r2 = (java.lang.String) r2     // Catch: java.lang.Throwable -> Ld4
                    java.lang.Object r5 = r0.getValue()     // Catch: java.lang.Throwable -> Ld4
                    if (r5 != 0) goto L54
                    r4.remove(r2)     // Catch: java.lang.Throwable -> Ld4
                    goto La9
                L54:
                    boolean r0 = r5 instanceof java.lang.Integer     // Catch: java.lang.Throwable -> Ld4
                    if (r0 == 0) goto L63
                    r0 = r5
                    java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> Ld4
                    int r0 = r0.intValue()     // Catch: java.lang.Throwable -> Ld4
                    r4.putInt(r2, r0)     // Catch: java.lang.Throwable -> Ld4
                    goto Laa
                L63:
                    boolean r0 = r5 instanceof java.lang.Boolean     // Catch: java.lang.Throwable -> Ld4
                    if (r0 == 0) goto L72
                    r0 = r5
                    java.lang.Boolean r0 = (java.lang.Boolean) r0     // Catch: java.lang.Throwable -> Ld4
                    boolean r0 = r0.booleanValue()     // Catch: java.lang.Throwable -> Ld4
                    r4.putBoolean(r2, r0)     // Catch: java.lang.Throwable -> Ld4
                    goto Laa
                L72:
                    boolean r0 = r5 instanceof java.lang.String     // Catch: java.lang.Throwable -> Ld4
                    if (r0 == 0) goto L7d
                    r0 = r5
                    java.lang.String r0 = (java.lang.String) r0     // Catch: java.lang.Throwable -> Ld4
                    r4.putString(r2, r0)     // Catch: java.lang.Throwable -> Ld4
                    goto Laa
                L7d:
                    boolean r0 = r5 instanceof java.lang.Long     // Catch: java.lang.Throwable -> Ld4
                    if (r0 == 0) goto L8c
                    r0 = r5
                    java.lang.Long r0 = (java.lang.Long) r0     // Catch: java.lang.Throwable -> Ld4
                    long r0 = r0.longValue()     // Catch: java.lang.Throwable -> Ld4
                    r4.putLong(r2, r0)     // Catch: java.lang.Throwable -> Ld4
                    goto Laa
                L8c:
                    boolean r0 = r5 instanceof java.lang.Float     // Catch: java.lang.Throwable -> Ld4
                    if (r0 == 0) goto L9b
                    r0 = r5
                    java.lang.Float r0 = (java.lang.Float) r0     // Catch: java.lang.Throwable -> Ld4
                    float r0 = r0.floatValue()     // Catch: java.lang.Throwable -> Ld4
                    r4.putFloat(r2, r0)     // Catch: java.lang.Throwable -> Ld4
                    goto Laa
                L9b:
                    boolean r0 = r5 instanceof java.util.Set     // Catch: java.lang.Throwable -> Ld4
                    if (r0 == 0) goto La6
                    r0 = r5
                    java.util.Set r0 = (java.util.Set) r0     // Catch: java.lang.Throwable -> Ld4
                    r4.putStringSet(r2, r0)     // Catch: java.lang.Throwable -> Ld4
                    goto Laa
                La6:
                    r4.remove(r2)     // Catch: java.lang.Throwable -> Ld4
                La9:
                    r6 = 0
                Laa:
                    if (r2 != 0) goto Lae
                    java.lang.String r2 = ""
                Lae:
                    if (r6 == 0) goto Lb9
                    X.0Ayu r0 = r8.LIZJ     // Catch: java.lang.Throwable -> Ld4
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r0.b     // Catch: java.lang.Throwable -> Ld4
                    r0.put(r2, r5)     // Catch: java.lang.Throwable -> Ld4
                    goto L36
                Lb9:
                    X.0Ayu r0 = r8.LIZJ     // Catch: java.lang.Throwable -> Ld4
                    java.util.concurrent.ConcurrentHashMap<java.lang.String, java.lang.Object> r0 = r0.b     // Catch: java.lang.Throwable -> Ld4
                    r0.remove(r2)     // Catch: java.lang.Throwable -> Ld4
                    goto L36
                Lc2:
                    monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld4
                    r4.commit()
                    android.util.ArrayMap r0 = new android.util.ArrayMap
                    r0.<init>()
                    r8.LIZIZ = r0
                    boolean r0 = r8.LIZ
                    if (r0 == 0) goto Ld3
                    r8.LIZ = r1
                Ld3:
                    return r6
                Ld4:
                    r0 = move-exception
                    monitor-exit(r3)     // Catch: java.lang.Throwable -> Ld4
                    throw r0
                */
                throw new UnsupportedOperationException("Method not decompiled: X.SharedPreferencesEditorC284560Ayp.commit():boolean");
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor remove(String str) {
                synchronized (this.LIZIZ) {
                    this.LIZIZ.put(str, this);
                }
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putString(String str, String str2) {
                synchronized (this.LIZIZ) {
                    this.LIZIZ.put(str, str2);
                }
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
                synchronized (this.LIZIZ) {
                    this.LIZIZ.put(str, set);
                }
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putBoolean(String str, boolean z) {
                synchronized (this.LIZIZ) {
                    this.LIZIZ.put(str, Boolean.valueOf(z));
                }
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putFloat(String str, float f) {
                synchronized (this.LIZIZ) {
                    this.LIZIZ.put(str, Float.valueOf(f));
                }
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putInt(String str, int i) {
                synchronized (this.LIZIZ) {
                    this.LIZIZ.put(str, Integer.valueOf(i));
                }
                return this;
            }

            @Override // android.content.SharedPreferences.Editor
            public final SharedPreferences.Editor putLong(String str, long j) {
                synchronized (this.LIZIZ) {
                    this.LIZIZ.put(str, Long.valueOf(j));
                }
                return this;
            }
        };
    }

    @Override // android.content.SharedPreferences
    public final Map<String, ?> getAll() {
        return Collections.unmodifiableMap(LIZ());
    }

    public final Map<String, ?> LIZ() {
        if (this.b == null || this.b.isEmpty()) {
            synchronized (this) {
                if (this.b == null || this.b.isEmpty()) {
                    Map<String, ?> all = this.a.getAll();
                    Object objRemove = all.remove(null);
                    this.b = new ConcurrentHashMap<>(all);
                    if (objRemove != null) {
                        this.b.put("", objRemove);
                    }
                }
            }
        }
        return this.b;
    }

    public SharedPreferencesC284610Ayu(SharedPreferences sharedPreferences) {
        this.a = sharedPreferences;
    }

    @Override // android.content.SharedPreferences
    public final void registerOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.a.registerOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    @Override // android.content.SharedPreferences
    public final void unregisterOnSharedPreferenceChangeListener(SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener) {
        this.a.unregisterOnSharedPreferenceChangeListener(onSharedPreferenceChangeListener);
    }

    public final Object LIZIZ(String str) {
        if (str == null) {
            str = "";
        }
        return LIZ().get(str);
    }

    @Override // android.content.SharedPreferences
    public final boolean contains(String str) {
        if (this.b != null && !this.b.isEmpty()) {
            if (str == null) {
                str = "";
            }
            if (LIZ().get(str) != null) {
                return true;
            }
            return false;
        }
        return this.a.contains(str);
    }

    @Override // android.content.SharedPreferences
    public final boolean getBoolean(String str, boolean z) {
        if (this.b != null && !this.b.isEmpty()) {
            try {
                Object objLIZIZ = LIZIZ(str);
                if (objLIZIZ != null) {
                    return ((Boolean) objLIZIZ).booleanValue();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.set.v2.sto1.CacheSharedPreferences", "gboo", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return z;
        }
        return this.a.getBoolean(str, z);
    }

    @Override // android.content.SharedPreferences
    public final float getFloat(String str, float f) {
        if (this.b != null && !this.b.isEmpty()) {
            try {
                Object objLIZIZ = LIZIZ(str);
                if (objLIZIZ != null) {
                    return ((Float) objLIZIZ).floatValue();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.set.v2.sto1.CacheSharedPreferences", "gfl", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return f;
        }
        return this.a.getFloat(str, f);
    }

    @Override // android.content.SharedPreferences
    public final int getInt(String str, int i) {
        if (this.b != null && !this.b.isEmpty()) {
            try {
                Object objLIZIZ = LIZIZ(str);
                if (objLIZIZ != null) {
                    return ((Integer) objLIZIZ).intValue();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.set.v2.sto1.CacheSharedPreferences", "gint3", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return i;
        }
        return this.a.getInt(str, i);
    }

    @Override // android.content.SharedPreferences
    public final long getLong(String str, long j) {
        if (this.b != null && !this.b.isEmpty()) {
            try {
                Object objLIZIZ = LIZIZ(str);
                if (objLIZIZ != null) {
                    return ((Long) objLIZIZ).longValue();
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.set.v2.sto1.CacheSharedPreferences", "glon", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return j;
        }
        return this.a.getLong(str, j);
    }

    @Override // android.content.SharedPreferences
    public final String getString(String str, String str2) {
        if (this.b != null && !this.b.isEmpty()) {
            try {
                Object objLIZIZ = LIZIZ(str);
                if (objLIZIZ != null) {
                    return (String) objLIZIZ;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.set.v2.sto1.CacheSharedPreferences", "gstr", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return str2;
        }
        return this.a.getString(str, str2);
    }

    @Override // android.content.SharedPreferences
    public final Set<String> getStringSet(String str, Set<String> set) {
        if (this.b != null && !this.b.isEmpty()) {
            try {
                Object objLIZIZ = LIZIZ(str);
                if (objLIZIZ != null) {
                    return (Set) objLIZIZ;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.l.co.set.v2.sto1.CacheSharedPreferences", "getStringSet", "java/lang/Throwable", ProfileManager.VERSION);
            }
            return set;
        }
        return this.a.getStringSet(str, set);
    }
}
