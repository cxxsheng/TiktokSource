package X;

import android.text.TextUtils;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.ConversationCoreInfo;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.ChatProfilePageConfig;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0b91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C966320b91 {
    public static final List<String> LIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"2", "5"});
    public static final List<String> LIZIZ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"2", "5"});
    public static final List<String> LIZJ = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"2", "5", "13"});
    public static final C960220azB LIZLLL = new C960220azB(true, false, false, true, 1, "group_member");

    @JvmStatic
    public static final boolean LIZ(Conversation conversation) {
        String str;
        ConversationCoreInfo coreInfo;
        Map<String, String> ext;
        ConversationCoreInfo coreInfo2;
        Map<String, String> ext2;
        String str2 = null;
        if (conversation != null && (coreInfo2 = conversation.getCoreInfo()) != null && (ext2 = coreInfo2.getExt()) != null) {
            str = ext2.get("a:s_group_create_type");
        } else {
            str = null;
        }
        if (!LIZLLL.LIZ()) {
            return false;
        }
        List<String> list = ChatProfilePageConfig.LIZ;
        if (conversation != null && (coreInfo = conversation.getCoreInfo()) != null && (ext = coreInfo.getExt()) != null) {
            str2 = ext.get("a:s_group_create_type");
        }
        List<String> listLIZ = ((C319300CWv) ChatProfilePageConfig.LIZLLL.getValue()).LIZ();
        if ((listLIZ == null || !CollectionsKt___CollectionsKt.contains(listLIZ, str2)) && (!TextUtils.isEmpty(str) || !ConversationExtKt.LJLLJ(conversation))) {
            return false;
        }
        return true;
    }
}
