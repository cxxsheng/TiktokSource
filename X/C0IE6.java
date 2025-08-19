package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0IE6, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0IE6 {
    public static final SharedPreferences LIZ;
    public static int LIZIZ;

    static {
        SharedPreferences sharedPreferences = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme-app", 0);
        LIZ = sharedPreferences;
        LIZIZ = sharedPreferences.getInt("x2c_switch", 2);
    }
}
