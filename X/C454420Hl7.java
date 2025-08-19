package X;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0Hl7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final /* synthetic */ class C454420Hl7 implements InterfaceC445790HTi {
    public final Account LIZ(Context context) {
        try {
            AccountManager accountManager = AccountManager.get(context);
            Account[] accountArrLIZ = C455500Hmr.LIZ(accountManager, context.getPackageName());
            if (accountArrLIZ == null || accountArrLIZ.length <= 0) {
                C454070HkY.LIZ().addAutoSyncAccount(context);
                accountArrLIZ = C455500Hmr.LIZ(accountManager, context.getPackageName());
                if (accountArrLIZ == null) {
                    return null;
                }
            }
            if (accountArrLIZ.length > 0) {
                return accountArrLIZ[0];
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.gro3.UniqueIdTask", "lambda$initOther$0", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }
}
