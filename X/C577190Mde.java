package X;

import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserExtKt;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mde, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C577190Mde extends AbstractC559790Lqg {
    public static final C577190Mde LIZIZ = new C577190Mde();

    @Override // X.AbstractC559790Lqg
    public final boolean LJ(IMContact item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item instanceof IMUser) {
            IMUser iMUser = (IMUser) item;
            if (Intrinsics.areEqual(iMUser.getSecUid(), C568800MCl.LIZJ()) || IMUserExtKt.LJFF(iMUser, true) || iMUser.getFollowStatus() != 2) {
                return false;
            }
        } else if (item instanceof IMConversation) {
            IMConversation iMConversation = (IMConversation) item;
            String strLJJJZ = ConversationExtKt.LJJJZ(String.valueOf(iMConversation.getGroupType()));
            if (Intrinsics.areEqual(strLJJJZ, "official_group") || Intrinsics.areEqual(strLJJJZ, "nearby_group") || iMConversation.getConversationType() == 5 || iMConversation.getConversationType() == 10 || ConversationExtKt.LLILZ(C1723450uqC.LIZ().LJII(iMConversation.getConversationId()))) {
                return false;
            }
        }
        return true;
    }
}
