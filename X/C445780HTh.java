package X;

import android.accounts.Account;
import android.accounts.AccountManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;

/* renamed from: X.0HTh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C445780HTh {
    public static String LIZ(AccountManager accountManager, Account account) {
        if (HeliosOptimize.shouldSkip(102515, accountManager)) {
            return accountManager.getUserData(account, "ug_dt_uuid");
        }
        Object[] objArr = {account, "ug_dt_uuid"};
        if (HeliosOptimize.shouldSkip(102515, accountManager, objArr)) {
            return accountManager.getUserData(account, "ug_dt_uuid");
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/accounts/Account;Ljava/lang/String;)Ljava/lang/String;");
        extraInfo.setHashTokenValue(1954315273);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(102515, "android/accounts/AccountManager", "getUserData", accountManager, objArr, "java.lang.String", extraInfo);
        return resultPreInvoke.isIntercept() ? (String) resultPreInvoke.getReturnValue() : accountManager.getUserData(account, "ug_dt_uuid");
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00bf  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static org.json.JSONArray LIZIZ(android.content.Context r19, X.InterfaceC445790HTi r20) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 331
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C445780HTh.LIZIZ(android.content.Context, X.0HTi):org.json.JSONArray");
    }
}
