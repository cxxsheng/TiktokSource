package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0VRS, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VRS {
    public static volatile boolean LIZ;
    public static SharedPreferences LIZIZ;
    public static String LIZJ;

    public static void LIZIZ() {
        if (!LIZ) {
            synchronized (C0VRS.class) {
                if (!LIZ) {
                    Context contextLIZIZ = TTAccountInit.LIZIZ();
                    if (contextLIZIZ == null) {
                        return;
                    }
                    SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(contextLIZIZ, "CsrfTokenManager_sp", 0);
                    LIZIZ = sharedPreferences;
                    LIZJ = sharedPreferences.getString("csrf_token", null);
                    LIZ = true;
                }
            }
        }
    }

    public static void LIZ(String str) {
        LIZIZ();
        if (!TextUtils.isEmpty(str) && !TextUtils.equals(str, LIZJ)) {
            LIZJ = str;
            LIZIZ.edit().putString("csrf_token", str).apply();
        }
    }
}
