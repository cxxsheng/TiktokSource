package X;

import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.business.chat.platform.pluspanel.PlatformPlusPanelChannel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.PlusPanelStruct;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0uo2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1722110uo2 {
    public static final /* synthetic */ int LIZ = 0;

    public static InterfaceC559030LpS LIZ(SessionInfo sessionInfo) {
        String str;
        String str2;
        Map<String, String> localExt;
        String uid;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("conversation_id", sessionInfo.getConversationId());
        if (sessionInfo instanceof SingleSessionInfo) {
            IMUser fromUser = ((SingleSessionInfo) sessionInfo).getFromUser();
            if (fromUser != null) {
                uid = fromUser.getUid();
            } else {
                uid = null;
            }
            c1849320y7D.LJJIFFI("to_user_id", uid);
        }
        if (sessionInfo.isFormatChat()) {
            str = "ai_private";
        } else if (sessionInfo.isSingleChat()) {
            str = "private";
        } else {
            str = "group";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        if (sessionInfo.isFormatChat()) {
            if (conversationLJII == null || (localExt = conversationLJII.getLocalExt()) == null || (str2 = localExt.get("format_owner_id")) == null) {
                str2 = "";
            }
            c1849320y7D.LJJIFFI("format_owner_id", str2);
        }
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("group_category", ConversationExtKt.LJJJI(conversationLJII));
        c1849320y7D.LJJIFFI("group_create_type", ConversationExtKt.LJJJJ(conversationLJII));
        c1849320y7D.LJJIFFI("group_create_type_new", ConversationExtKt.LJJLIIIJLLLLLLLZ(conversationLJII));
        return c1849320y7D;
    }

    public static List LIZIZ(int i, int i2, List list) {
        PlatformPlusPanelChannel platformPlusPanelChannel;
        PlusPanelStruct plusPanelStruct;
        String title;
        ArrayList arrayList = new ArrayList();
        int i3 = i2 * i;
        int i4 = (i2 + 1) * i;
        int i5 = 0;
        for (Object obj : list) {
            int i6 = i5 + 1;
            if (i5 < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            AbstractC1722200uoB abstractC1722200uoB = (AbstractC1722200uoB) obj;
            if (i3 <= i5 && i5 < i4 && (abstractC1722200uoB instanceof PlatformPlusPanelChannel) && (platformPlusPanelChannel = (PlatformPlusPanelChannel) abstractC1722200uoB) != null && (plusPanelStruct = platformPlusPanelChannel.LIZIZ) != null && (title = plusPanelStruct.getTitle()) != null) {
                arrayList.add(title);
            }
            i5 = i6;
        }
        return arrayList;
    }
}
