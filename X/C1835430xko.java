package X;

import com.bytedance.ies.im.core.client.ConversationModelImpl;
import com.bytedance.im.core.client.callback.IRequestListener2;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xko, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1835430xko {
    public static final C1835430xko LIZ = new C1835430xko();

    public static String LIZ(Conversation conversation) {
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && conversation.isThreadChat()) {
            conversation = C1723450uqC.LIZ().LJI(Long.valueOf(conversation.getRootConversationShortId()));
        }
        if (conversation == null || (coreInfo = conversation.getCoreInfo()) == null || (ext = coreInfo.getExt()) == null) {
            return null;
        }
        return ext.get("a:ab_avatar");
    }

    public static UrlModel LIZIZ(Conversation conversation) {
        String strLIZ;
        if (conversation == null || (strLIZ = LIZ(conversation)) == null || strLIZ.length() == 0) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(strLIZ));
        return urlModel;
    }

    public static void LIZJ(Conversation conversation, String iconUrl, Map map, IRequestListener2 iRequestListener2) {
        String conversationId;
        if (conversation != null && iconUrl != null && iconUrl.length() != 0 && (conversationId = conversation.getConversationId()) != null) {
            ConversationModelImpl conversationModelImplLIZ = C1754620veT.LIZ(conversationId);
            Intrinsics.checkNotNullParameter(iconUrl, "iconUrl");
            conversationModelImplLIZ.LJIJJ().LLLLLIL(iconUrl, map, iRequestListener2);
        }
    }
}
