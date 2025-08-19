package X;

import com.ss.android.ugc.aweme.im.IMInternalProxy;
import com.ss.android.ugc.aweme.im.feedguide.FastShareTarget;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y27, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846160y27 {
    public static final FastShareTarget LIZ(IMContact iMContact) {
        String strLJIJJ;
        ChatRelation chatRelationLJJIJIL;
        Intrinsics.checkNotNullParameter(iMContact, "<this>");
        C1855070yGU c1855070yGU = C1855070yGU.LIZIZ;
        if (c1855070yGU.LIZJ().LJIIL(C1846170y28.LIZ)) {
            if (iMContact instanceof IMConversation) {
                strLJIJJ = ((IMConversation) iMContact).getConversationId();
            } else {
                if (iMContact instanceof IMUser) {
                    strLJIJJ = IMInternalProxy.get().getConversationService().LJIJJ(((IMUser) iMContact).getUid());
                }
                return new FastShareTarget(iMContact, null);
            }
            if (strLJIJJ != null && (chatRelationLJJIJIL = c1855070yGU.LJI().LJJIJIL(strLJIJJ)) != null) {
                return new FastShareTarget(iMContact, chatRelationLJJIJIL);
            }
            return new FastShareTarget(iMContact, null);
        }
        return new FastShareTarget(iMContact, null);
    }
}
