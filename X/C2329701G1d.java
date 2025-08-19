package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.1G1d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2329701G1d {
    public static C2329701G1d LIZIZ;
    public final SharedPreferences LIZ;

    public C2329701G1d() {
        Context contextLIZIZ = C1G1S.LIZIZ();
        if (contextLIZIZ != null) {
            this.LIZ = KevaSpAopHook.getSharedPreferences(contextLIZIZ, "mobile_data_sdk_storage", 0);
        }
    }

    public static C2329701G1d LIZ() {
        if (LIZIZ == null) {
            synchronized (C2329701G1d.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C2329701G1d();
                }
            }
        }
        return LIZIZ;
    }

    public final String LIZIZ(String str) {
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences == null) {
            return "";
        }
        return sharedPreferences.getString(str, "");
    }

    public final void LIZJ(String str, String str2) {
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences != null) {
            sharedPreferences.edit().putString(str, str2).apply();
        }
    }
}
