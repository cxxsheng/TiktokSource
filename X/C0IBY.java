package X;

import android.content.Context;
import android.content.SharedPreferences;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0IBY, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IBY {
    public static boolean LIZ;
    public static final C0IB0 LIZIZ = new AbstractC442360HGd<SharedPreferences>() { // from class: X.0IB0
        @Override // X.AbstractC442360HGd
        public final SharedPreferences LIZ(Object[] objArr) {
            return KevaSpAopHook.getSharedPreferences((Context) objArr[0], "ug_install_settings_pref", 0);
        }
    };
}
