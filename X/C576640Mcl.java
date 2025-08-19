package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import java.util.ArrayList;

/* renamed from: X.0Mcl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C576640Mcl {
    public static BaseContent LIZ(Message message) {
        return LIZIZ(message, true, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static BaseContent LIZIZ(Message message, boolean z, StringBuilder sb) {
        boolean z2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (message == null) {
            if (sb != null) {
                sb.append("MessageViewType content because msg == null ");
            }
            return null;
        }
        if (message.peekContentObjectForReport() != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (!z) {
            if (sb != null) {
                sb.append("MessageViewType content return because parseIfNon ");
            }
            return null;
        }
        if (sb != null) {
            sb.append("MessageViewType content enter parse ");
        }
        BaseContent baseContentLIZ = C574440MYd.LIZ(message, sb);
        if (baseContentLIZ == null) {
            if (sb != null) {
                sb.append("MessageViewType content use default ");
            }
            baseContentLIZ = (BaseContent) new C574430MYc(message).LIZIZ;
        }
        long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
        if (C470940ISb.LIZ()) {
            ((ArrayList) C576660Mcn.LIZ).add(new C407210FrA(message.getMsgType(), jCurrentTimeMillis2, "message_parse", z2));
        }
        return baseContentLIZ;
    }
}
