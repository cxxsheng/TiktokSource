package X;

import com.ss.android.ugc.aweme.im.sdk.relations.core.BaseRelationModel;
import com.ss.android.ugc.aweme.im.sdk.relations.core.SharePanelRelationModel;
import com.ss.android.ugc.aweme.im.selectpanel.filters.RelationFilterParams;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.ALambdaS897S0100000_13;
import kotlin.jvm.internal.ALambdaS973S0100000_36;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xqH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1838820xqH {
    public static String LIZ(IMContact contact) {
        String uid;
        Intrinsics.checkNotNullParameter(contact, "contact");
        if (contact instanceof IMConversation) {
            String conversationId = ((IMConversation) contact).getConversationId();
            if (conversationId != null) {
                return conversationId;
            }
        } else if ((contact instanceof IMUser) && (uid = ((IMUser) contact).getUid()) != null) {
            return uid;
        }
        return "";
    }

    public static void LIZIZ(C1833640xhv callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (C568800MCl.LJ()) {
            SharePanelRelationModel sharePanelRelationModel = new SharePanelRelationModel("ImShareService-wrapperVideoShareBtnImIconAndText", new RelationFilterParams(1, false));
            BaseRelationModel.LJIIIZ(sharePanelRelationModel, new ALambdaS973S0100000_36(callback, (Callback<Boolean>) 37), new ALambdaS897S0100000_13(callback, (Callback<Boolean>) 528), 12);
            sharePanelRelationModel.LJII();
            return;
        }
        callback.run(Boolean.FALSE);
    }
}
