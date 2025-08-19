package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0REy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C696850REy {
    public final SharedPreferences LIZ;
    public SharedPreferences.Editor LIZIZ;

    public C696850REy(Context context, String str) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context.getApplicationContext(), str, 0);
    }
}
