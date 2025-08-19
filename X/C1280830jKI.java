package X;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.ability.INetworkAbility;
import com.ss.android.ugc.aweme.common.ability.NetworkAbility;

/* renamed from: X.0jKI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1280830jKI {
    public static String LIZ() {
        INetworkAbility iNetworkAbilityLIZJ;
        String strLIZIZ;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(INetworkAbility.class, false);
        if (serviceFromMap != null) {
            iNetworkAbilityLIZJ = (INetworkAbility) serviceFromMap;
        } else {
            iNetworkAbilityLIZJ = NetworkAbility.LIZJ();
        }
        if (iNetworkAbilityLIZJ != null) {
            strLIZIZ = iNetworkAbilityLIZJ.LIZIZ();
        } else {
            strLIZIZ = "";
        }
        return LIZIZ(strLIZIZ);
    }

    public static CookieManager LIZJ() {
        try {
            return CookieManager.getInstance();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.coo6", "gcoomanins1", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static String LIZLLL() {
        String strLIZ = LIZ();
        if (TextUtils.isEmpty(strLIZ)) {
            return null;
        }
        if (!TextUtils.isEmpty(strLIZ)) {
            for (String str : strLIZ.split(";")) {
                if (!TextUtils.isEmpty(str)) {
                    String[] strArrSplit = str.split("=");
                    if (strArrSplit.length >= 2 && strArrSplit[0].trim().equals("sessionid")) {
                        return strArrSplit[1];
                    }
                }
            }
            return "";
        }
        return "";
    }

    public static String LIZIZ(String str) {
        CookieManager cookieManagerLIZJ;
        if (StringUtils.isEmpty(str) || (cookieManagerLIZJ = LIZJ()) == null) {
            return "";
        }
        return cookieManagerLIZJ.getCookie(str);
    }
}
