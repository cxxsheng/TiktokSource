package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIE, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MIE extends AbstractC560050Lr6<IMContact> {
    public C0MIE() {
        super(null);
    }

    public final boolean LIZ(IMContact user) {
        String str;
        Intrinsics.checkNotNullParameter(user, "user");
        if (!C1754270vdu.LJ().isSingleFormatEnableFilterSelfBotWithOwner()) {
            return new C560040Lr5().LIZ(user);
        }
        if ((user instanceof IMUser) && ConversationExtKt.LLJJJIL((IMUser) user)) {
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(C1841960xvL.LIZIZ(user));
            if (!((IMUser) user).isAiDoubleMain()) {
                if (conversationLJII != null) {
                    Map<String, String> localExt = conversationLJII.getLocalExt();
                    if (localExt != null) {
                        str = localExt.get("format_is_assistant");
                    } else {
                        str = null;
                    }
                    if (!Intrinsics.areEqual(str, ProfileManager.VERSION)) {
                        return false;
                    }
                } else {
                    return false;
                }
            }
        }
        return true;
    }
}
