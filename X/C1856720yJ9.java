package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.share.sharelist.contacts.IMShareFakeRecentContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yJ9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856720yJ9 {
    public static InterfaceC1821606y3 LIZ(IMContact iMContact) {
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        if (iMContact instanceof IMUser) {
            final IMUser iMUser = (IMUser) iMContact;
            return new InterfaceC1821806y5() { // from class: X.0yJB
                @Override // X.InterfaceC1821806y5
                public final String getId() {
                    return iMUser.getUid();
                }
            };
        }
        if (iMContact instanceof IMConversation) {
            final IMConversation iMConversation = (IMConversation) iMContact;
            return new InterfaceC1821706y4() { // from class: X.0yJA
                @Override // X.InterfaceC1821706y4
                public final String getConversationId() {
                    return iMConversation.getConversationId();
                }
            };
        }
        if (iMContact instanceof IMShareFakeRecentContact) {
            return new InterfaceC1821606y3() { // from class: X.0yJC
            };
        }
        return null;
    }
}
