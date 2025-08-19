package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Message;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08CV, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08CV {
    public static long LIZ(Message message) {
        Intrinsics.checkNotNullParameter(message, "message");
        try {
            Map<String, String> localExt = message.getLocalExt();
            if (localExt == null) {
                localExt = new LinkedHashMap<>();
            }
            String str = localExt.get("msg_card_last_request_suc_tim");
            if (str != null) {
                return Long.parseLong(str);
            }
            return 0L;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.msgcell.car3.mes28", "glasreqsucti", "java/lang/Exception", ProfileManager.VERSION);
            e.toString();
            return 0L;
        }
    }
}
