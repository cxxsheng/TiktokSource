package X;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.account.TTAccountInit;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;

/* renamed from: X.0HDO, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDO {
    public static SharedPreferences LIZ;

    public static void LIZ(String str, String str2) {
        SharedPreferences.Editor editorEdit;
        Context contextLIZIZ;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("saveTsSign key=");
        sb.append(str);
        sb.append(", value=");
        sb.append(C0VZ8.LJIIIZ(str2));
        C0VYC.LIZ("TsSignCacheHelper", StringBuilderCache.release(sb));
        if (LIZ == null && (contextLIZIZ = TTAccountInit.LIZIZ()) != null) {
            LIZ = KevaSpAopHook.getSharedPreferences(contextLIZIZ, "account_sdk_ts_sign_cache", 0);
        }
        SharedPreferences sharedPreferences = LIZ;
        if (sharedPreferences != null && (editorEdit = sharedPreferences.edit()) != null) {
            editorEdit.putString(str, str2).apply();
        }
    }
}
