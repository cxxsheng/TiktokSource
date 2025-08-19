package X;

import O.O;
import android.content.Context;
import android.content.pm.ProviderInfo;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0HCC, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HCC {
    public static final String LIZ(Context context) {
        String strC;
        if (context == null) {
            return "";
        }
        boolean z = false;
        try {
            for (ProviderInfo providerInfo : GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 8).providers) {
                if (TextUtils.equals(providerInfo.name, "com.bytedance.android.sdk.bdticketguard.TicketGuardProvider")) {
                    strC = providerInfo.authority;
                    break;
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sd.bdticketguard.TicketGuardProviderKt", "getProviderAuthority", "java/lang/Exception", ProfileManager.VERSION);
            C812910Vny.LIZJ(6, "TicketGuardProvider", "get authority failed", e);
        }
        strC = null;
        if (strC == null || strC.length() == 0) {
            z = true;
        }
        if (z) {
            new StringBuilder();
            strC = O.C(context.getPackageName(), ".TicketGuardProvider");
        }
        C812910Vny.LIZ("TicketGuardProvider", O.C("getProviderAuthority, authority=", strC));
        return strC;
    }
}
