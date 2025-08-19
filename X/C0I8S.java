package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0I8S, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I8S {
    public static volatile String LIZ = "applog_stats";
    public static String LIZIZ;
    public static boolean LIZJ;

    public static String LIZIZ() {
        if (TextUtils.isEmpty(LIZIZ)) {
            LIZIZ = C0I8R.LIZ("c25zc2RrX29wZW51ZGlk");
        }
        return LIZIZ;
    }

    public static SharedPreferences LIZ(Context context) {
        return KevaSpAopHook.getSharedPreferences(context, LIZ, 0);
    }
}
