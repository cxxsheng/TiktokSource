package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0jUd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1287240jUd {
    public static SharedPreferences LIZ;

    public static synchronized void LIZ(Context context) {
        if (LIZ != null) {
            return;
        }
        LIZ = KevaSpAopHook.getSharedPreferences(context, "evil_method_SPUtils", 0);
    }
}
