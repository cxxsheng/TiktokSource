package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.relationpanel.IMShareFlowContact;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xzT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1844520xzT {
    public static C1845030y0I LIZ(IMContact imContact) {
        Intrinsics.checkNotNullParameter(imContact, "imContact");
        if (imContact instanceof IMUser) {
            IMUser iMUser = (IMUser) imContact;
            return new C1845030y0I(1, iMUser.getSecUid(), iMUser.getUid(), null, 0);
        }
        if (imContact instanceof IMConversation) {
            return new C1845030y0I(2, null, null, ((IMConversation) imContact).getConversationId(), 0);
        }
        if (imContact instanceof IMShareFlowContact) {
            return new C1845030y0I(1, imContact.getSecUid(), imContact.toUidString(), null, 1);
        }
        return null;
    }
}
