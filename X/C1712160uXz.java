package X;

import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uXz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1712160uXz {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(Message message) {
        if (message == null) {
            return "";
        }
        if (message.getMsgType() == 74) {
            return "redpocket";
        }
        String strLJFF = C1736770vBg.LJFF(message.getMsgType(), C576640Mcl.LIZ(message), message.getExt(), message.getLocalExt());
        Intrinsics.checkNotNullExpressionValue(strLJFF, "getLogMessageTypeForSendMessage(...)");
        return strLJFF;
    }
}
