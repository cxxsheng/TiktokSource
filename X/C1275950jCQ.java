package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0jCQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275950jCQ {
    public static List<C1275930jCO> LIZ(String str) {
        if (str != null && !str.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            try {
                for (String str2 : str.split(";")) {
                    String[] strArrSplit = str2.split(Constants.ACCEPT_TIME_SEPARATOR_SP);
                    if (strArrSplit.length == 3) {
                        C1275930jCO c1275930jCO = new C1275930jCO();
                        c1275930jCO.LIZ = strArrSplit[0];
                        c1275930jCO.LIZIZ = Integer.parseInt(strArrSplit[1]);
                        c1275930jCO.LIZJ = Integer.parseInt(strArrSplit[2]);
                        arrayList.add(c1275930jCO);
                    }
                }
                return arrayList;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.dp.ex.tas19", "patastr", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return null;
    }
}
