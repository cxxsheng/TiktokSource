package X;

import android.telephony.TelephonyManager;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.TelephonyManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.im.core.api.account.AccountChangeType;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.internal.Version;

/* renamed from: X.14rT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes37.dex */
public final class C20438414rT implements InterfaceC20452714tm {
    public static final C20438414rT a;
    public static volatile Map<String, String> b;
    public static boolean c;

    static {
        C20438414rT c20438414rT = new C20438414rT();
        a = c20438414rT;
        C20437814rN.LIZ().LIZ(c20438414rT);
    }

    public static Map LIZ() {
        String str;
        String networkOperator;
        TelephonyManager telephonyManager;
        c = false;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C20437814rN.LJI();
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        String strLIZLLL = platformAbility.getMobEvent().LIZLLL();
        String str2 = "";
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        if (!TextUtils.isEmpty(strLIZLLL)) {
            linkedHashMap.put("iid", strLIZLLL);
        } else {
            c = true;
        }
        int iLIZ = C1740710vI2.LIZ();
        if (iLIZ <= 0) {
            c = true;
        }
        linkedHashMap.put("aid", String.valueOf(iLIZ));
        String appName = platformAbility.getApplication().getAppName();
        if (!TextUtils.isEmpty(appName)) {
            linkedHashMap.put("app_name", appName);
        } else {
            c = true;
        }
        String strUserAgent = Version.userAgent();
        Intrinsics.checkNotNullExpressionValue(strUserAgent, "userAgent(...)");
        if (!TextUtils.isEmpty(strUserAgent)) {
            linkedHashMap.put("user-agent", strUserAgent);
        } else {
            c = true;
        }
        int iLIZLLL = (int) C1740710vI2.LIZLLL();
        if (iLIZLLL > 0) {
            linkedHashMap.put("version_code", String.valueOf(iLIZLLL));
        }
        if (TextUtils.isEmpty(C568800MCl.LIZ)) {
            try {
                TelephonyManager telephonyManager2 = (TelephonyManager) C1740710vI2.LIZJ().getSystemService("phone");
                if (telephonyManager2 != null) {
                    C568800MCl.LIZ = TelephonyManagerEntry.getSimOperator(telephonyManager2, TokenCert.with("bpea-im_sdk_request_header_sim_mcc_mnc"));
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.app50", "getSimMccMnc", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        }
        if (TextUtils.isEmpty(C568800MCl.LIZ)) {
            str = "";
        } else {
            str = C568800MCl.LIZ;
        }
        Intrinsics.checkNotNullExpressionValue(str, "getSimMccMnc(...)");
        if (!TextUtils.isEmpty(str)) {
            linkedHashMap.put("sim_mcc_mnc", str);
        }
        try {
            telephonyManager = (TelephonyManager) C1740710vI2.LIZJ().getSystemService("phone");
        } catch (Exception e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.i.sd.ut.app50", "getNetMccMnc", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e2);
            networkOperator = "";
        }
        if (telephonyManager != null) {
            networkOperator = TelephonyManagerEntry.getNetworkOperator(telephonyManager, TokenCert.with("bpea-bpea-im_sdk_request_header_net_mcc_mnc"));
            if (!TextUtils.isEmpty(networkOperator)) {
                str2 = networkOperator;
            }
        }
        Intrinsics.checkNotNullExpressionValue(str2, "getNetMccMnc(...)");
        if (!TextUtils.isEmpty(str2)) {
            linkedHashMap.put("net_mcc_mnc", str2);
        }
        return linkedHashMap;
    }

    @Override // X.InterfaceC20452714tm
    public final void onAccountChange(AccountChangeType type, C20440214rl c20440214rl) {
        Intrinsics.checkNotNullParameter(type, "type");
        C20437814rN.LIZLLL();
        C20437914rO c20437914rO = C20437914rO.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccountChange: ");
        sb.append(type);
        c20437914rO.LIZJ("SDKRequestHeader", StringBuilderCache.release(sb));
        synchronized (this) {
            b = null;
            c = true;
        }
    }
}
