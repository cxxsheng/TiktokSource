package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708190uRa {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && ConversationExtKt.LLJILJIL(conversationLJII, true)) {
            String str2 = conversationLJII.getLocalExt().get("format_id");
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            params.put("format_id", str2);
            String str4 = conversationLJII.getLocalExt().get("format_owner_id");
            if (str4 == null) {
                str4 = "";
            }
            params.put("format_owner_id", str4);
            String strLJIL = ConversationExtKt.LJIL(conversationLJII);
            if (strLJIL != null) {
                str3 = strLJIL;
            }
            params.put("format_digital_human_id", str3);
        }
    }
}
