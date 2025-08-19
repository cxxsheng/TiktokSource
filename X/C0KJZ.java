package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KJZ, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0KJZ {
    public static final /* synthetic */ int LIZ = 0;

    @JvmStatic
    public static final boolean LIZ(Conversation conversation) {
        if (conversation == null || !conversation.isGroupChat() || conversation.getCoreInfo() == null || conversation.getCoreInfo().getExt() == null || !Intrinsics.areEqual(conversation.getCoreInfo().getExt().get("a:s_banned"), ProfileManager.VERSION)) {
            return false;
        }
        return true;
    }
}
