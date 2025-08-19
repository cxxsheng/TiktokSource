package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0Ayn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C284540Ayn {
    public static volatile C284540Ayn LIZIZ;
    public final SharedPreferences.Editor LIZ;

    public C284540Ayn(Context context) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context, "all_local_settings_storage", 0).edit();
    }
}
