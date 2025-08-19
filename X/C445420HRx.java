package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0HRx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445420HRx {
    public static SharedPreferences LIZ;
    public static volatile C445420HRx LIZIZ;

    public C445420HRx() {
        LIZ = KevaSpAopHook.getSharedPreferences(ApplicationHolder.getApplication(), "aweme-abtest-hooker", 0);
    }
}
