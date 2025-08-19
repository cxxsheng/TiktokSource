package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0HSR, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HSR {
    public static final SharedPreferences LIZ = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme-userupdate-hooker", 0);
    public static Boolean LIZIZ = Boolean.FALSE;
}
