package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import java.util.HashMap;
import java.util.Map;

/* renamed from: X.08Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2133708Hk {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZ(String str) {
        try {
            return (Map) C0E5W.LIZJ.fromJson(str, new TypeToken<HashMap<String, String>>() { // from class: X.089G
            }.getType());
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.ch.vie2.too.ut.sha187", "hlex", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.d("wrapParamsUponMatchRoom", O.C("handleLogExtra ", th.getMessage()));
            return null;
        }
    }
}
