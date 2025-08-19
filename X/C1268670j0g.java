package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0j0g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1268670j0g {
    public static int LIZ() {
        return KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "app_setting", 0).getInt("last_version_code", 0);
    }
}
