package X;

import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lel, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C552400Lel {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(String conversationId, String btnName, String contentType) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(btnName, "btnName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        HashMap<String, String> mapLJJJJLI = ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId));
        mapLJJJJLI.put("enter_from", "chat_pics_and_videos");
        mapLJJJJLI.put("content_type", contentType);
        mapLJJJJLI.put("button_name", btnName);
        C1866710yZG.LJFF("im_pic_video_detail_btn_click", mapLJJJJLI);
    }

    public static void LIZIZ(String conversationId, String tabName, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HashMap<String, String> mapLJJJJLI = ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId));
        mapLJJJJLI.put("tab_name", tabName);
        mapLJJJJLI.put("enter_from", enterFrom);
        mapLJJJJLI.put("enter_method", enterMethod);
        C1866710yZG.LJFF("group_favorites_tab_show", mapLJJJJLI);
    }

    public static void LIZ(String conversationId, String tabName, String contentType, String enterFrom, String enterMethod) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        HashMap<String, String> mapLJJJJLI = ConversationExtKt.LJJJJLI(C1723450uqC.LIZ().LJII(conversationId));
        mapLJJJJLI.put("content_type", contentType);
        mapLJJJJLI.put("enter_from", enterFrom);
        mapLJJJJLI.put("enter_method", enterMethod);
        mapLJJJJLI.put("tab_name", tabName);
        C1866710yZG.LJFF("group_favorites_tab_contents_click", mapLJJJJLI);
    }
}
