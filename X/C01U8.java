package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01U8, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01U8 {
    public static String LIZ() {
        try {
            Map<String, ?> all = Keva.getRepo("user_logout_log").getAll();
            if (all.isEmpty()) {
                return null;
            }
            StringBuilder sb = new StringBuilder();
            Intrinsics.checkNotNull(all);
            for (Map.Entry<String, ?> entry : all.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "last_time")) {
                    sb.append(entry.getKey());
                    sb.append(Constants.COLON_SEPARATOR);
                    sb.append(entry.getValue());
                    sb.append(" ");
                }
            }
            return sb.toString();
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.ut.log60", "glog4l", "java/lang/Exception", ProfileManager.VERSION);
            return "error";
        }
    }
}
