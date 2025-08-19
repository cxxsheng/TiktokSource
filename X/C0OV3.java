package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0OV3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OV3 {
    public static SharedPreferences LIZIZ(Context context) {
        String strLJIIIIZZ = null;
        if (context == null || context.getApplicationContext() == null) {
            return null;
        }
        C0OWU c0owu = C624970OWm.LIZ;
        C625010OWq c625010OWq = C624970OWm.LIZ.LIZ;
        if (c625010OWq != null) {
            strLJIIIIZZ = c625010OWq.LJIIIIZZ();
        }
        if (TextUtils.isEmpty(strLJIIIIZZ)) {
            strLJIIIIZZ = "ec_local_cache_sp";
        }
        return KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), strLJIIIIZZ, 0);
    }

    public static long LIZ(Context context, String str) {
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ(context);
        if (sharedPreferencesLIZIZ == null || TextUtils.isEmpty(str)) {
            return 0L;
        }
        return sharedPreferencesLIZIZ.getLong(str, 0L);
    }

    public static void LIZJ(long j, Context context, String str) {
        SharedPreferences.Editor editorEdit;
        SharedPreferences sharedPreferencesLIZIZ = LIZIZ(context);
        if (sharedPreferencesLIZIZ != null && !TextUtils.isEmpty(str) && (editorEdit = sharedPreferencesLIZIZ.edit()) != null) {
            editorEdit.putLong(str, j);
            editorEdit.apply();
        }
    }
}
