package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABContentParseOptExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SystemContent;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uvb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1726800uvb {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(List list) {
        Intrinsics.checkNotNullParameter(list, "list");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            LIZ((Message) it.next());
        }
    }

    public static void LIZ(Message message) {
        SystemContent extContent;
        SystemContent.DialogKey[] dialogType;
        BaseContent baseContentLJLIL;
        SystemContent extContent2;
        SystemContent.DialogKey[] dialogType2;
        if (message != null) {
            int i = 0;
            if (ABContentParseOptExperiment.LIZ()) {
                if (!C568800MCl.LJII(String.valueOf(message.getSender()))) {
                    C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
                    String conversationId = message.getConversationId();
                    c20433414qfLIZ.getClass();
                    if (!C20433614qh.LJ().isConversationForeground(conversationId) && (baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true)) != null && (extContent2 = baseContentLJLIL.getExtContent()) != null && (dialogType2 = extContent2.getDialogType()) != null) {
                        int length = dialogType2.length;
                        while (i < length) {
                            SystemContent.DialogKey dialogKey = dialogType2[i];
                            if (6 == dialogKey.getKey()) {
                                C1754050vdY.LJ().LJZL(message.getConversationId(), dialogKey.getContent());
                            }
                            i++;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
            BaseContent baseContentLJLIL2 = C1754270vdu.LIZIZ().LJLIL(message, true);
            if (baseContentLJLIL2 != null && (extContent = baseContentLJLIL2.getExtContent()) != null && (dialogType = extContent.getDialogType()) != null) {
                int length2 = dialogType.length;
                while (i < length2) {
                    SystemContent.DialogKey dialogKey2 = dialogType[i];
                    if (!C568800MCl.LJII(String.valueOf(message.getSender())) && 6 == dialogKey2.getKey()) {
                        C20433414qf c20433414qfLIZ2 = C1723450uqC.LIZ();
                        String conversationId2 = message.getConversationId();
                        c20433414qfLIZ2.getClass();
                        if (!C20433614qh.LJ().isConversationForeground(conversationId2)) {
                            C1754050vdY.LJ().LJZL(message.getConversationId(), dialogKey2.getContent());
                        }
                    }
                    i++;
                }
            }
        }
    }
}
