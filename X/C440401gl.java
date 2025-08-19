package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.01gl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C440401gl {
    public static Map<Integer, Float> LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        HashMap map = new HashMap(32);
        String[] strArrSplit = str.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
        if (strArrSplit.length <= 0) {
            return map;
        }
        for (String str2 : strArrSplit) {
            if (!TextUtils.isEmpty(str2)) {
                String strTrim = str2.trim();
                if (!TextUtils.isEmpty(strTrim)) {
                    String[] strArrSplit2 = strTrim.split(Constants.COLON_SEPARATOR);
                    if (strArrSplit2.length > 0 && strArrSplit2.length <= 2) {
                        try {
                            map.put(Integer.valueOf(Integer.parseInt(strArrSplit2[0])), Float.valueOf(Float.parseFloat(strArrSplit2[1])));
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.sco2", "pascoinf1", "java/lang/Exception", ProfileManager.VERSION);
                        }
                    }
                }
            }
        }
        return map;
    }
}
