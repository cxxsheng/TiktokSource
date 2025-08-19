package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0qbM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1560490qbM {
    public SharedPreferences LIZ;

    public final synchronized void LIZIZ(Context context) {
        if (context != null) {
            if (this.LIZ == null) {
                this.LIZ = KevaSpAopHook.getSharedPreferences(context, "sp_gecko", 0);
            }
        }
    }

    public final String LIZ(Context context, String str, String str2) {
        LIZIZ(context);
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences == null) {
            return str2;
        }
        return sharedPreferences.getString(str, str2);
    }

    public final void LIZJ(Context context, String str, String str2) {
        LIZIZ(context);
        SharedPreferences sharedPreferences = this.LIZ;
        if (sharedPreferences == null) {
            return;
        }
        sharedPreferences.edit().putString(str, str2).apply();
    }
}
