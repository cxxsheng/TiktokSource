package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0Hw0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C461170Hw0 {
    public static volatile C461170Hw0 LIZIZ;
    public final SharedPreferences LIZ;

    public final String LIZIZ(String str) {
        return this.LIZ.getString(str, null);
    }

    public C461170Hw0(Context context) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context, "sp_luckydog_union", 0);
    }

    public static C461170Hw0 LIZ(Context context) {
        if (LIZIZ == null) {
            synchronized (C461170Hw0.class) {
                if (LIZIZ == null) {
                    LIZIZ = new C461170Hw0(context);
                }
            }
        }
        return LIZIZ;
    }
}
