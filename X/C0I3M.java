package X;

import android.app.Application;
import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0I3M, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I3M {
    public static final /* synthetic */ int LIZJ = 0;
    public final String LIZ;
    public SharedPreferences LIZIZ;

    public final SharedPreferences LIZ() {
        Context applicationContext;
        if (this.LIZIZ == null) {
            Application application = C0I37.LIZ;
            SharedPreferences sharedPreferences = null;
            if (application != null && (applicationContext = application.getApplicationContext()) != null) {
                sharedPreferences = KevaSpAopHook.getSharedPreferences(applicationContext, this.LIZ, 4);
            }
            this.LIZIZ = sharedPreferences;
        }
        return this.LIZIZ;
    }

    public C0I3M(String str) {
        this.LIZ = str;
    }

    public final String LIZIZ(String key, String defaultValue) {
        String string;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ != null && (string = sharedPreferencesLIZ.getString(key, defaultValue)) != null) {
            return string;
        }
        return defaultValue;
    }

    public final void LIZJ(String key, long j) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutLong;
        Intrinsics.checkNotNullParameter(key, "key");
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ != null && (editorEdit = sharedPreferencesLIZ.edit()) != null && (editorPutLong = editorEdit.putLong(key, j)) != null) {
            editorPutLong.apply();
        }
    }

    public final void LIZLLL(String key, String value) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences.Editor editorPutString;
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        SharedPreferences sharedPreferencesLIZ = LIZ();
        if (sharedPreferencesLIZ != null && (editorEdit = sharedPreferencesLIZ.edit()) != null && (editorPutString = editorEdit.putString(key, value)) != null) {
            editorPutString.apply();
        }
    }
}
