package X;

import android.content.Context;
import android.os.Build;
import android.telephony.SubscriptionInfo;
import android.telephony.SubscriptionManager;
import android.text.TextUtils;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.entry.api.device.info.SubscriptionInfoEntry;
import com.bytedance.bpea.entry.api.device.info.SubscriptionManagerEntry;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;

/* renamed from: X.0HQf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C444980HQf {
    public static String[] LIZ(Context context) {
        int i;
        if (context == null || (i = Build.VERSION.SDK_INT) >= 30 || (i == 29 && Build.VERSION.PREVIEW_SDK_INT > 0)) {
            return null;
        }
        try {
            try {
                List<SubscriptionInfo> activeSubscriptionInfoList = SubscriptionManagerEntry.getActiveSubscriptionInfoList(SubscriptionManager.from(context), TokenCert.with("bpea-account_simcard_login_getActiveSubscriptionInfoList"));
                if (activeSubscriptionInfoList == null || activeSubscriptionInfoList.isEmpty()) {
                    return null;
                }
                String[] strArr = new String[activeSubscriptionInfoList.size()];
                int size = activeSubscriptionInfoList.size();
                for (int i2 = 0; i2 < activeSubscriptionInfoList.size(); i2++) {
                    String iccId = SubscriptionInfoEntry.getIccId(activeSubscriptionInfoList.get(i2), TokenCert.with("bpea-account_simcard_login_getIccId"));
                    strArr[i2] = iccId;
                    if (TextUtils.isEmpty(iccId)) {
                        size--;
                    }
                }
                if (size <= 0) {
                    return null;
                }
                return strArr;
            } catch (SecurityException e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ac.ut.pho4", "gsim1ser4num2", "java/lang/SecurityException", ProfileManager.VERSION);
                return null;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ac.ut.pho4", "gsim1ser4num2", "java/lang/Throwable", ProfileManager.VERSION);
            return null;
        }
    }
}
