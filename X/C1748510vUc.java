package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* renamed from: X.0vUc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1748510vUc {
    public static final /* synthetic */ int LIZ = 0;

    public static IMConversation LIZ(Conversation conversation) {
        UrlModel urlModel;
        String name;
        Map<String, String> ext;
        Map<String, String> ext2;
        String str;
        IMConversation iMConversation = new IMConversation();
        iMConversation.setConversationId(conversation.getConversationId());
        iMConversation.setConversationMemberCount(conversation.getMemberCount());
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        String str2 = null;
        if (coreInfo != null && (ext2 = coreInfo.getExt()) != null && (str = ext2.get("a:ab_avatar")) != null && str.length() != 0) {
            urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(str));
        } else {
            urlModel = null;
        }
        iMConversation.setConversationAvatar(urlModel);
        ConversationCoreInfo coreInfo2 = conversation.getCoreInfo();
        if (coreInfo2 != null) {
            name = coreInfo2.getName();
        } else {
            name = null;
        }
        iMConversation.setConversationName(name);
        ConversationCoreInfo coreInfo3 = conversation.getCoreInfo();
        if (coreInfo3 != null && (ext = coreInfo3.getExt()) != null) {
            str2 = ext.get("conType");
        }
        iMConversation.setConversationType(C522410KUa.LIZIZ(-1, str2));
        return iMConversation;
    }
}
