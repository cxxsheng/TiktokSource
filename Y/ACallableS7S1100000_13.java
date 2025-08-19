package Y;

import X.C1723450uqC;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1848800y6N;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20433414qf;
import X.C568800MCl;
import X.C571090MLg;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.danmuemojipage.DanmuEmojiEditDialog;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ACallableS7S1100000_13 implements Callable {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS7S1100000_13 aCallableS7S1100000_13) {
        String str;
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(((DanmuEmojiEditDialog) aCallableS7S1100000_13.l1).conversationId);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        String str2 = C1848800y6N.LIZ;
        C1848800y6N.LJLI(((DanmuEmojiEditDialog) aCallableS7S1100000_13.l1).conversationId, str, ProfileManager.VERSION, "preview", aCallableS7S1100000_13.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS7S1100000_13 aCallableS7S1100000_13) {
        String conversationId;
        String str;
        String string;
        String str2;
        String conversationId2;
        C20433414qf c20433414qfLIZ = C1723450uqC.LIZ();
        Message message = (Message) aCallableS7S1100000_13.l1;
        String str3 = null;
        if (message != null) {
            conversationId = message.getConversationId();
        } else {
            conversationId = null;
        }
        Conversation conversationLJII = c20433414qfLIZ.LJII(conversationId);
        if (conversationLJII != null && conversationLJII.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        Message message2 = (Message) aCallableS7S1100000_13.l1;
        if (message2 != null) {
            string = Long.valueOf(message2.getSender()).toString();
        } else {
            string = null;
        }
        if (C568800MCl.LJII(string)) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        String str4 = C1848800y6N.LIZ;
        Message message3 = (Message) aCallableS7S1100000_13.l1;
        if (message3 != null) {
            conversationId2 = message3.getConversationId();
        } else {
            conversationId2 = null;
        }
        String str5 = aCallableS7S1100000_13.s0;
        Message message4 = (Message) aCallableS7S1100000_13.l1;
        if (message4 != null) {
            Object contentObj = message4.getContentObj();
            if (contentObj == null) {
                contentObj = C1754270vdu.LIZIZ().LJLIL(message4, true);
            }
            if (!(contentObj instanceof EmojiContent)) {
                contentObj = null;
            }
            EmojiContent emojiContent = (EmojiContent) contentObj;
            if (emojiContent != null) {
                str3 = emojiContent.danmakuText;
            }
        }
        C1848800y6N.LJLI(conversationId2, str, str2, str5, str3);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS7S1100000_13 aCallableS7S1100000_13) {
        Set<Integer> set = C571090MLg.LIZ;
        String content = ((Message) aCallableS7S1100000_13.l1).getContent();
        Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
        JSONObject jSONObjectLJIIIIZZ = C571090MLg.LJIIIIZZ(content);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("from_uid", String.valueOf(((Message) aCallableS7S1100000_13.l1).getSender()));
        c1849320y7D.LJJIFFI("to_uid", String.valueOf(C1754620veT.LJ(((Message) aCallableS7S1100000_13.l1).getConversationId())));
        c1849320y7D.LJJIFFI("component_type", C571090MLg.LIZJ(jSONObjectLJIIIIZZ, (Message) aCallableS7S1100000_13.l1));
        c1849320y7D.LJJIFFI("component_id", C571090MLg.LIZIZ(jSONObjectLJIIIIZZ, (Message) aCallableS7S1100000_13.l1));
        c1849320y7D.LJJIFFI("action_name", aCallableS7S1100000_13.s0);
        C1866710yZG.LJFF("click_company_message", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public ACallableS7S1100000_13(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
