package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.bytedance.im.core.model.ConversationSettingInfo;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.media.EncryptUrlModel;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatTheme;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBg;
import com.ss.android.ugc.aweme.im.sdk.group.model.ChatThemeBubble;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0Leg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552350Leg {
    public static final /* synthetic */ int LIZ = 0;

    public static C548800LXn LIZ(Conversation conversation) throws NumberFormatException {
        String str;
        ConversationSettingInfo settingInfo;
        Map<String, String> ext;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext2;
        String str2 = null;
        if (conversation == null) {
            return null;
        }
        if (conversation.isThreadChat()) {
            conversation = C1723450uqC.LIZ().LJI(Long.valueOf(conversation.getRootConversationShortId()));
        }
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext2 = coreInfo.getExt()) != null) {
            str = ext2.get("a:chat_theme");
        } else {
            str = null;
        }
        C548800LXn c548800LXnLJ = LJ(str);
        if (conversation != null && (settingInfo = conversation.getSettingInfo()) != null && (ext = settingInfo.getExt()) != null) {
            str2 = ext.get("a:chat_theme");
        }
        C548800LXn c548800LXnLJ2 = LJ(str2);
        if (c548800LXnLJ2 == null) {
            return c548800LXnLJ;
        }
        if (c548800LXnLJ == null || c548800LXnLJ2.LIZJ > c548800LXnLJ.LIZJ) {
            return c548800LXnLJ2;
        }
        return c548800LXnLJ;
    }

    public static void LIZIZ(ChatThemeBg themeBg) {
        Intrinsics.checkNotNullParameter(themeBg, "themeBg");
        if (themeBg.getUrlModel() != null) {
            return;
        }
        if (StringExtKt.isNotNullOrEmpty(themeBg.getUrl())) {
            UrlModel urlModel = new UrlModel();
            urlModel.setUrlList(CollectionsKt__CollectionsKt.mutableListOf(themeBg.getUrl()));
            UrlModel urlModelConvert = EncryptUrlModel.convert(urlModel, themeBg.getSkey());
            if (urlModelConvert != null) {
                themeBg.setUrlModel(urlModelConvert);
                return;
            }
            return;
        }
        if (!themeBg.isDefaultBg()) {
            return;
        }
        themeBg.setUrlModel(new UrlModel());
    }

    public static C548800LXn LJ(String str) throws NumberFormatException {
        if (str == null) {
            return null;
        }
        try {
            List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str, new String[]{Constants.WAVE_SEPARATOR}, false, 0, 6, (Object) null);
            if (listSplit$default.size() != 3) {
                return null;
            }
            return new C548800LXn((String) listSplit$default.get(0), (String) listSplit$default.get(1), Integer.parseInt((String) listSplit$default.get(2)));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.chatthemesettingpge.cha33", "res5themet1", "java/lang/Exception", ProfileManager.VERSION);
            return null;
        }
    }

    public static void LIZJ(int i, String str) {
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (str == null) {
            str = "";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("conversation_id", str);
        c1849320y7D.LJIL(i, "status");
        C1866710yZG.LJFF("chat_topic_error", c1849320y7D.builder());
    }

    public static void LIZLLL(boolean z, SessionInfo sessionInfo) {
        int i;
        String str;
        String strLIZIZ;
        String str2;
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(sessionInfo.getConversationId());
        C548800LXn c548800LXnLIZ = LIZ(conversationLJII);
        ChatTheme chatThemeLIZ = C548820LXp.LIZ(C0LYA.a, conversationLJII);
        if (chatThemeLIZ == null) {
            ChatTheme.Companion.getClass();
            chatThemeLIZ = ChatTheme.DEFAULT_THEME;
        }
        String id = chatThemeLIZ.getUsingBubble().getId();
        ChatThemeBubble.Companion.getClass();
        if (!Intrinsics.areEqual(id, ChatThemeBubble.DEFAULT_BNUBBLE_ID) && StringExtKt.isNotNullOrEmpty(id)) {
            i = 1;
        } else {
            i = 0;
        }
        boolean zIsNotNullOrEmpty = StringExtKt.isNotNullOrEmpty(chatThemeLIZ.getUsingBgV3().getSkey());
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        if (z) {
            str = "enter_chat";
        } else {
            str = "leave_chat";
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("enter_method", str);
        c1849320y7D.LJIL(i, "is_set_bubble");
        c1849320y7D.LJIL(zIsNotNullOrEmpty ? 1 : 0, "is_set_background");
        c1849320y7D.LJJIFFI("conversation_id", sessionInfo.getConversationId());
        if (c548800LXnLIZ == null || (strLIZIZ = c548800LXnLIZ.LIZIZ()) == null) {
            strLIZIZ = "";
        }
        c1849320y7D.LJJIFFI("theme_ext", strLIZIZ);
        c1849320y7D.LJJIFFI("theme_oid", chatThemeLIZ.getUsingBgV3().getOid());
        if (sessionInfo.isGroupChat()) {
            str2 = "group";
        } else {
            str2 = "private";
        }
        c1849320y7D.LJJIFFI("chat_type", str2);
        C1866710yZG.LJFF("chat_topic_status", c1849320y7D.builder());
    }
}
