package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0IDN, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IDN {
    public final SharedPreferences LIZ;

    public C0IDN(Context context) {
        this.LIZ = KevaSpAopHook.getSharedPreferences(context, "device_register_oaid_refine", 0);
    }
}
