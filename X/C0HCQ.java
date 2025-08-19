package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HCQ, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HCQ implements SharedPreferences.Editor {
    public final Map<String, String> LIZ = new ConcurrentHashMap();
    public final SharedPreferences.Editor LIZIZ;
    public final /* synthetic */ C0HCS LIZJ;

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor clear() {
        throw new UnsupportedOperationException("clear not support");
    }

    @Override // android.content.SharedPreferences.Editor
    public final void apply() {
        this.LIZIZ.apply();
        ((ConcurrentHashMap) this.LIZ).clear();
    }

    @Override // android.content.SharedPreferences.Editor
    public final boolean commit() {
        boolean zCommit = this.LIZIZ.commit();
        ((ConcurrentHashMap) this.LIZ).clear();
        return zCommit;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor remove(String str) {
        this.LIZIZ.remove(str);
        ((ConcurrentHashMap) this.LIZ).remove(str);
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putStringSet(String str, Set<String> set) {
        throw new UnsupportedOperationException("not support putStringSet");
    }

    public C0HCQ(C0HCS c0hcs, SharedPreferences.Editor editor) {
        this.LIZJ = c0hcs;
        this.LIZIZ = editor;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z) {
        this.LIZIZ.putBoolean(str, z);
        if (z == this.LIZJ.getBoolean(str, false)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "boolean");
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i) {
        this.LIZIZ.putInt(str, i);
        if (i == this.LIZJ.getInt(str, 0)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "integer");
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f) {
        this.LIZIZ.putFloat(str, f);
        if (f == this.LIZJ.getFloat(str, 0.0f)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "float");
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        this.LIZIZ.putLong(str, j);
        if (j == this.LIZJ.getLong(str)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "long");
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        this.LIZIZ.putString(str, str2);
        if (TextUtils.equals(this.LIZJ.getString(str, null), str2)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "string");
        return this;
    }
}
