package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0g1g, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1153970g1g {
    public static int LIZ;

    public static String LIZ(List<C1154000g1j> list) {
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 0) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C1154000g1j c1154000g1j = (C1154000g1j) it.next();
                if (c1154000g1j != null) {
                    c1154000g1j.LIZJ = null;
                }
            }
            try {
                return new Gson().toJson(list);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ug.sd.luc.bu.sha16.ShakeEventUtils", "sampleListToJson", "java/lang/Throwable", ProfileManager.VERSION);
                LuckyDogLogger.e("ShakeEventUtils", th.getLocalizedMessage());
                return "";
            }
        }
        return "";
    }
}
