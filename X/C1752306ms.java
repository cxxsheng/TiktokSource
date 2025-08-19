package X;

import O.O;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonSyntaxException;
import java.util.ArrayList;

/* renamed from: X.06ms, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1752306ms {
    public static ArrayList LIZ() {
        try {
            return (ArrayList) GsonProtectorUtils.fromJson(C1771506py.LIZJ, (String) C289870BHq.LIZIZ(C1771506py.LIZIZ), C1771506py.LIZLLL);
        } catch (JsonSyntaxException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.li.dis1.sha142.ut.sha143", "gsha1roid", "com/google/gson/JsonSyntaxException", ProfileManager.VERSION);
            ALogger.e("ShareFansHelper", O.C("sp get sharedRoomId error: ", e.getMessage()));
            return null;
        }
    }
}
