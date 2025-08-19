package X;

import android.os.Bundle;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.chatprofile.groupchat.component.ChatProfileSetAvatarAndNameDialog;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0vT1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747520vT1 {
    @JvmStatic
    public static ChatProfileSetAvatarAndNameDialog LIZ(Conversation conversation, String str, boolean z, boolean z2) {
        ChatProfileSetAvatarAndNameDialog chatProfileSetAvatarAndNameDialog = new ChatProfileSetAvatarAndNameDialog();
        if (conversation != null) {
            Bundle bundle = new Bundle();
            bundle.putSerializable("key_conversation", conversation);
            bundle.putSerializable("enter_from", str);
            bundle.putBoolean("show_soft_input", z);
            bundle.putBoolean("is_from_notice", z2);
            chatProfileSetAvatarAndNameDialog.setArguments(bundle);
        }
        return chatProfileSetAvatarAndNameDialog;
    }
}
