package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import java.util.Map;

/* renamed from: X.0Lep, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552440Lep {
    public static final boolean LIZIZ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:friend_album_conv_version");
        } else {
            str = null;
        }
        return StringExtKt.isNotNullOrEmpty(str);
    }

    public static final String LIZJ(Message message) {
        Map<String, String> ext;
        if (message != null && (ext = message.getExt()) != null) {
            return ext.get("a:msg_friend_album_media_id");
        }
        return null;
    }

    public static final List<Integer> LIZ(Conversation conversation) {
        String str;
        Map<String, String> ext;
        ConversationCoreInfo coreInfo = conversation.getCoreInfo();
        if (coreInfo != null && (ext = coreInfo.getExt()) != null) {
            str = ext.get("a:s_album_edit_role");
        } else {
            str = null;
        }
        return (List) GsonUtil.LJIIIIZZ(str, new C405460FoL().getType());
    }
}
