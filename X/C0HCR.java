package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0HCR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HCR implements SharedPreferences.Editor {
    public final Map<String, String> LIZ = new ConcurrentHashMap();
    public final SharedPreferences.Editor LIZIZ;
    public final /* synthetic */ C0HCT LIZJ;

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

    public C0HCR(C0HCT c0hct, SharedPreferences.Editor editor) {
        this.LIZJ = c0hct;
        this.LIZIZ = editor;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putBoolean(String str, boolean z) {
        this.LIZIZ.putBoolean(str, z);
        if (z == getBoolean(str, false)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "boolean");
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putInt(String str, int i) {
        this.LIZIZ.putInt(str, i);
        if (i == getInt(str, 0)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "integer");
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putFloat(String str, float f) {
        this.LIZIZ.putFloat(str, f);
        if (f == getFloat(str, 0.0f)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "float");
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putLong(String str, long j) {
        this.LIZIZ.putLong(str, j);
        if (j == getLong(str)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "long");
        return this;
    }

    @Override // android.content.SharedPreferences.Editor
    public final SharedPreferences.Editor putString(String str, String str2) {
        this.LIZIZ.putString(str, str2);
        if (TextUtils.equals(getString(str, null), str2)) {
            ((ConcurrentHashMap) this.LIZ).remove(str);
            return this;
        }
        ((ConcurrentHashMap) this.LIZ).put(str, "string");
        return this;
    }
}
