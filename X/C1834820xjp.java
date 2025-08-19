package X;

import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.component.ChatProfileGroupChatRenameDialog;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xjp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1834820xjp {
    @JvmStatic
    public static ChatProfileGroupChatRenameDialog LIZ(Conversation conversation, int i, String initText, String str) {
        Intrinsics.checkNotNullParameter(initText, "initText");
        ChatProfileGroupChatRenameDialog chatProfileGroupChatRenameDialog = new ChatProfileGroupChatRenameDialog();
        if (conversation != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_conversation", conversation);
            bundle.putInt("key_type", i);
            bundle.putString("key_init_text", initText);
            if (str != null) {
                bundle.putString("key_mob_enter_from", str);
            }
            chatProfileGroupChatRenameDialog.setArguments(bundle);
        }
        return chatProfileGroupChatRenameDialog;
    }
}
