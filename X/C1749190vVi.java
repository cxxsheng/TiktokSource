package X;

import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vVi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1749190vVi {
    /* JADX WARN: Multi-variable type inference failed */
    public static final String LIZ(C1842120xvb c1842120xvb) {
        String uidS;
        Intrinsics.checkNotNullParameter(c1842120xvb, "<this>");
        if (c1842120xvb instanceof C1842120xvb) {
            return c1842120xvb.LIZ;
        }
        if (c1842120xvb instanceof IMUser) {
            String uid = ((IMUser) c1842120xvb).getUid();
            if (uid == null) {
                return "";
            }
            return uid;
        }
        if (c1842120xvb instanceof IMConversation) {
            String conversationId = ((IMConversation) c1842120xvb).getConversationId();
            if (conversationId == null) {
                return "";
            }
            return conversationId;
        }
        if (!(c1842120xvb instanceof IMMember) || (uidS = ((IMContact) c1842120xvb).getUidS()) == null) {
            return "";
        }
        return uidS;
    }

    public static final String LIZIZ(Object obj) {
        String uidS;
        Intrinsics.checkNotNullParameter(obj, "<this>");
        if (obj instanceof IMUser) {
            String uid = ((IMUser) obj).getUid();
            if (uid == null) {
                return "";
            }
            return uid;
        }
        if (obj instanceof IMConversation) {
            return String.valueOf(C1754620veT.LJ(((IMConversation) obj).getConversationId()));
        }
        if (!(obj instanceof IMMember) || (uidS = ((IMContact) obj).getUidS()) == null) {
            return "";
        }
        return uidS;
    }
}
