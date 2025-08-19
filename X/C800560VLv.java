package X;

import android.content.SharedPreferences;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import com.ss.android.ugc.aweme.user.UserManager;
import com.ss.android.ugc.aweme.utils.GsonProvider;

/* renamed from: X.0VLv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C800560VLv {
    public static final Gson LIZ = GsonProvider.CC.get().getGson();
    public static final SharedPreferences LIZIZ = KevaSpAopHook.getSharedPreferences(AppContextManager.INSTANCE.getApplicationContext(), "aweme_user", 4);

    public static C0VM0 LIZ() {
        String str = UserManager.c;
        String strLIZJ = C0VMX.LIZ.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLIZJ);
        sb.append("_account_user_info");
        String string = LIZIZ.getString(StringBuilderCache.release(sb), null);
        if (string == null) {
            return null;
        }
        return (C0VM0) GsonProtectorUtils.fromJson(LIZ, string, C0VM0.class);
    }
}
