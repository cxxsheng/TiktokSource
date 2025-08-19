package X;

import com.bytedance.im.core.model.Conversation;
import com.google.common.util.concurrent.ListenableFuture;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicApi;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicComponentReq;
import com.ss.android.ugc.aweme.im.sdk.chat.menu.api.DynamicComponentResponse;
import com.ss.android.ugc.aweme.im.sdk.chat.platform.pluspanel.ConfType;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.ServiceComponentConf;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uqg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723750uqg {
    public final SessionInfo LIZ;

    public final C1730100v0v LIZIZ() {
        Conversation conversationLJII = C1723450uqC.LIZ().LJII(this.LIZ.getConversationId());
        SessionInfo sessionInfo = this.LIZ;
        return new C1730100v0v(conversationLJII, sessionInfo.getSingleChatFromUser(), null, null, null, "friend_profile_send_message", null, null, null, null, sessionInfo, null, null, null, false, 63420);
    }

    public C1723750uqg(SessionInfo sessionInfo) {
        Intrinsics.checkNotNullParameter(sessionInfo, "sessionInfo");
        this.LIZ = sessionInfo;
    }

    public final void LIZJ(ServiceComponentConf serviceComponentConf) {
        if (serviceComponentConf != null) {
            serviceComponentConf.LJII(Long.valueOf(System.currentTimeMillis()));
        }
        C1729860v0X.LJII(serviceComponentConf, this.LIZ.getConversationId(), ConfType.MENU_NEW.getType());
    }

    public final DynamicComponentResponse LIZ(ServiceComponentConf serviceComponentConf, List<DynamicComponentReq> list) {
        int i;
        String conversationId;
        String singleChatFromSecUserId;
        if (this.LIZ.isSingleChat()) {
            singleChatFromSecUserId = this.LIZ.getSingleChatFromSecUserId();
            if (singleChatFromSecUserId == null) {
                singleChatFromSecUserId = "";
            }
            i = 1;
            conversationId = "";
        } else {
            i = 2;
            conversationId = this.LIZ.getConversationId();
            singleChatFromSecUserId = "";
        }
        DynamicApi.LIZ.getClass();
        ListenableFuture<DynamicComponentResponse> dynamicInfo = DynamicApi.Companion.LIZ().getDynamicInfo(serviceComponentConf.LJFF(), GsonUtil.toJson(list), null, i, conversationId, singleChatFromSecUserId);
        if (dynamicInfo != null) {
            return dynamicInfo.get();
        }
        return null;
    }
}
