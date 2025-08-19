package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* renamed from: X.0drW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1070790drW {
    public static String LIZ(IMContact iMContact) {
        if (iMContact instanceof IMUser) {
            return C1754620veT.LIZJ(((IMUser) iMContact).getUid());
        }
        if (iMContact instanceof IMConversation) {
            return ((IMConversation) iMContact).getConversationId();
        }
        return null;
    }
}
