package X;

import com.bytedance.im.core.model.Message;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.cardrequest.MessageCardRequestManager;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.SharePoiContent;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MIx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C570480MIx {
    @JvmStatic
    public static void LIZ(MessageCardRequestManager messageCardRequestManager, Message currentMessage, SessionInfo sessionInfo, SharePoiContent sharePoiContent) {
        String poiId;
        SharePoiContent.PoiTrackParams poiTrackParams;
        Intrinsics.checkNotNullParameter(currentMessage, "currentMessage");
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        if (messageCardRequestManager != null) {
            messageCardRequestManager.LJII(currentMessage);
        }
        if (!C0MJ0.LIZ(currentMessage)) {
            return;
        }
        String str = null;
        if (sharePoiContent == null || (poiId = sharePoiContent.getPoiId()) == null) {
            poiId = "";
        }
        String strValueOf = String.valueOf(currentMessage.getSender());
        if (sharePoiContent != null && (poiTrackParams = sharePoiContent.getPoiTrackParams()) != null) {
            str = poiTrackParams.lifeShareExt;
        }
        C1865790yXm.LJIILLIIL(new AnonymousClass1677(poiId, null, null, null, null, "chat", strValueOf, str, 30), sessionInfo);
    }
}
