package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0GyK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C437130GyK {
    public static volatile C437130GyK LIZIZ;
    public final SharedPreferences LIZ;

    public C437130GyK(Context context) {
        if (context != null && !TextUtils.isEmpty("ugdata_sdk_sp.prefs")) {
            this.LIZ = KevaSpAopHook.getSharedPreferences(context, "ugdata_sdk_sp.prefs", 0);
        }
    }

    public static C437130GyK LIZ(Context context) {
        if (LIZIZ == null) {
            synchronized (C437130GyK.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C437130GyK(context);
                }
            }
        }
        return LIZIZ;
    }
}
