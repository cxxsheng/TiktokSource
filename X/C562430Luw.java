package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.group.config.GroupConfigsManager;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Luw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C562430Luw {
    public static boolean LIZ(Conversation conversation, Message message) {
        boolean z;
        String str;
        Map<String, String> ext;
        Intrinsics.checkNotNullParameter(conversation, "conversation");
        Intrinsics.checkNotNullParameter(message, "message");
        if (GroupConfigsManager.LJLJJI(conversation) && !TextUtils.equals((CharSequence) ((LinkedHashMap) ConversationExtKt.LJJLJ(conversation)).get("mentioned_by_user"), ProfileManager.VERSION)) {
            z = false;
        } else {
            z = true;
        }
        if (!conversation.isGroupChat() || !conversation.isMute() || conversation.isFolded() || !z || !message.isBeenStraightlyMentioned()) {
            return false;
        }
        ConversationSettingInfo settingInfo = conversation.getSettingInfo();
        if (settingInfo != null && (ext = settingInfo.getExt()) != null) {
            str = ext.get("a:s_awe_push_close");
        } else {
            str = null;
        }
        if (TextUtils.equals(str, ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }
}
