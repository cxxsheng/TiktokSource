package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.share.sharelist.data.ContactListProvider$getSharePanelContactList$1;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yIp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1856520yIp {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZIZ(IMContact contact) {
        String conversationId;
        List<C560020Lr3> listLJ;
        IMConversation iMConversation;
        Intrinsics.checkNotNullParameter(contact, "contact");
        String uidS = contact.getUidS();
        String secUid = contact.getSecUid();
        Boolean boolValueOf = null;
        if ((contact instanceof IMConversation) && (iMConversation = (IMConversation) contact) != null) {
            conversationId = iMConversation.getConversationId();
        } else {
            conversationId = null;
        }
        C560020Lr3 c560020Lr3 = new C560020Lr3(null, uidS, secUid, conversationId, null);
        C1856530yIq c1856530yIqLIZ = C1856490yIm.LIZ("remove_list");
        if (c1856530yIqLIZ != null && (listLJ = c1856530yIqLIZ.LJ()) != null) {
            boolean z = false;
            if (!(listLJ instanceof Collection) || !listLJ.isEmpty()) {
                for (C560020Lr3 c560020Lr32 : listLJ) {
                    if ((StringExtKt.isNotNullOrEmpty(c560020Lr3.LIZLLL()) && Intrinsics.areEqual(c560020Lr3.LIZLLL(), c560020Lr32.LIZLLL())) || ((StringExtKt.isNotNullOrEmpty(c560020Lr3.LIZJ()) && Intrinsics.areEqual(c560020Lr3.LIZJ(), c560020Lr32.LIZJ())) || (StringExtKt.isNotNullOrEmpty(c560020Lr3.LIZ()) && Intrinsics.areEqual(c560020Lr3.LIZ(), c560020Lr32.LIZ())))) {
                        z = true;
                        break;
                    }
                }
            }
            boolValueOf = Boolean.valueOf(z);
        }
        return C098S.LIZIZ(boolValueOf);
    }

    public static void LIZ(String scene, Function1 resultCallback) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(resultCallback, "resultCallback");
        C1856690yJ6.LIZLLL(new ContactListProvider$getSharePanelContactList$1(scene, resultCallback, null));
    }
}
