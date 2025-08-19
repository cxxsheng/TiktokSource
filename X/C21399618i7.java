package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18i7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21399618i7 implements C18Y0 {
    public final SharedPreferences LIZ;
    public final SharedPreferences.Editor LIZIZ;

    @Override // X.C18Y0
    public final void apply() {
        this.LIZIZ.apply();
    }

    @Override // X.C18Y0
    public final void commit() {
        this.LIZIZ.commit();
    }

    @Override // X.C18Y0
    public final C18Y0 erase(String str) {
        if (str == null) {
            return this;
        }
        this.LIZIZ.remove(str);
        return this;
    }

    @Override // X.C18Y0
    public final boolean getBoolean(String str) {
        if (str == null) {
            return false;
        }
        return this.LIZ.getBoolean(str, false);
    }

    @Override // X.C18Y0
    public final int getInt(String str) {
        if (str == null) {
            return 0;
        }
        return this.LIZ.getInt(str, 0);
    }

    @Override // X.C18Y0
    public final long getLong(String str, long j) {
        return this.LIZ.getLong(str, j);
    }

    @Override // X.C18Y0
    public final String getString(String str, String str2) {
        return this.LIZ.getString(str, str2);
    }

    @Override // X.C18Y0
    public final C18Y0 LIZ(int i, String str) {
        if (str == null) {
            return this;
        }
        this.LIZIZ.putInt(str, i);
        return this;
    }

    @Override // X.C18Y0
    public final C18Y0 LIZIZ(long j, String str) {
        if (str == null) {
            return this;
        }
        this.LIZIZ.putLong(str, j);
        return this;
    }

    @Override // X.C18Y0
    public final C18Y0 LIZJ(String str, boolean z) {
        if (str == null) {
            return this;
        }
        this.LIZIZ.putBoolean(str, z);
        return this;
    }

    @Override // X.C18Y0
    public final C18Y0 storeString(String str, String str2) {
        if (str == null) {
            return this;
        }
        this.LIZIZ.putString(str, str2);
        return this;
    }

    public C21399618i7(Context context, String repoName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(repoName, "repoName");
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(context, repoName, 0);
        Intrinsics.checkNotNullExpressionValue(sharedPreferences, "context.getSharedPrefere…me, Context.MODE_PRIVATE)");
        this.LIZ = sharedPreferences;
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        Intrinsics.checkNotNullExpressionValue(editorEdit, "mSharedPref.edit()");
        this.LIZIZ = editorEdit;
    }
}
