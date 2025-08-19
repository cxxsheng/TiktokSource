package X;

import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.AudienceOrderSongChatContent;
import com.bytedance.android.livesdk.message.model.KtvMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ASp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267240ASp implements IInterceptor {
    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        KtvMessage ktvMessage;
        IBaseUser iBaseUser;
        String idString = null;
        if (iMessage instanceof KtvMessage) {
            ktvMessage = (KtvMessage) iMessage;
        } else {
            ktvMessage = null;
        }
        if (ktvMessage == null || ktvMessage.getMessageType() != 3) {
            return false;
        }
        AudienceOrderSongChatContent audienceOrderSongChatContent = ktvMessage.getAudienceOrderSongChatContent();
        if (audienceOrderSongChatContent != null && (iBaseUser = audienceOrderSongChatContent.userInfo) != null) {
            idString = iBaseUser.getIdString();
        }
        return Intrinsics.areEqual(idString, ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().getCurrentUserIdStr());
    }
}
