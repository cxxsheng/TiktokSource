package X;

import com.bytedance.im.core.model.Conversation;

/* renamed from: X.0FRu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C394430FRu {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(String str, String str2) {
        String str3;
        if (str2 == null) {
            str2 = "click_multi_send";
        }
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
        if (conversationLJII != null && conversationLJII.isGroupChat()) {
            str3 = "group";
        } else {
            str3 = "private";
        }
        String str4 = C1848800y6N.LIZ;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("enter_from", "chat");
        c1849320y7D.LJJIFFI("event_type", str2);
        c1849320y7D.LJJIFFI("chat_type", str3);
        C1866710yZG.LJFF("im_shoot_event", c1849320y7D.builder());
    }
}
