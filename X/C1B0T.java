package X;

import com.bytedance.ies.im.core.client.MessageOperatorImpl;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.model.UpdateMessageParam;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.DirectInviteContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.FeedLiveShareContent;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B0T, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B0T {
    public final ConcurrentHashMap<String, C961630b1S> LIZ = new ConcurrentHashMap<>();

    public final void LIZIZ(String str, boolean z) {
        C961630b1S c961630b1S;
        long jCurrentTimeMillis;
        if (str != null && str.length() != 0 && (c961630b1S = this.LIZ.get(str)) != null) {
            c961630b1S.LIZ = false;
            if (z) {
                jCurrentTimeMillis = System.currentTimeMillis();
            } else {
                jCurrentTimeMillis = 0;
            }
            c961630b1S.LIZIZ = jCurrentTimeMillis;
        }
    }

    public static void LIZ(String str, String str2, AnonymousClass0242 anonymousClass0242) {
        Message messageLJII;
        int i = 1;
        if (str2 != null && str2.length() != 0 && anonymousClass0242 != null && (messageLJII = C1745320vPT.LIZ().LJII(str, str2)) != null) {
            if (78 == messageLJII.getMsgType() || 1013 == messageLJII.getMsgType()) {
                if (!Intrinsics.areEqual(anonymousClass0242.LIZJ(), Boolean.TRUE)) {
                    i = 4;
                }
                Long lLIZ = anonymousClass0242.LIZ();
                Long lLIZIZ = anonymousClass0242.LIZIZ();
                BaseContent baseContentLIZ = C576640Mcl.LIZ(messageLJII);
                if (baseContentLIZ instanceof DirectInviteContent) {
                    DirectInviteContent directInviteContent = (DirectInviteContent) baseContentLIZ;
                    if (i != directInviteContent.getStatus()) {
                        directInviteContent.setStatus(i);
                        directInviteContent.setLinkDays(lLIZ);
                        directInviteContent.setLinkSeconds(lLIZIZ);
                        messageLJII.setContent(GsonUtil.LJIIJJI(baseContentLIZ));
                        MessageOperatorImpl messageOperatorImplLIZ = C1745320vPT.LIZ();
                        UpdateMessageParam.LJIIIIZZ.getClass();
                        messageOperatorImplLIZ.LJIILIIL(messageLJII, null, UpdateMessageParam.LJIIJ);
                        return;
                    }
                    return;
                }
                if (!(baseContentLIZ instanceof FeedLiveShareContent)) {
                    return;
                }
                FeedLiveShareContent feedLiveShareContent = (FeedLiveShareContent) baseContentLIZ;
                if (i == feedLiveShareContent.getStatus()) {
                    return;
                }
                feedLiveShareContent.setStatus(i);
                feedLiveShareContent.setLinkDays(lLIZ);
                feedLiveShareContent.setLinkSeconds(lLIZIZ);
                messageLJII.setContent(GsonUtil.LJIIJJI(baseContentLIZ));
                MessageOperatorImpl messageOperatorImplLIZ2 = C1745320vPT.LIZ();
                UpdateMessageParam.LJIIIIZZ.getClass();
                messageOperatorImplLIZ2.LJIILIIL(messageLJII, null, UpdateMessageParam.LJIIJ);
            }
        }
    }
}
