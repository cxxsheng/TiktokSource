package X;

import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.PrivilegeScreenChatMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;

/* renamed from: X.0ASr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C267260ASr implements IInterceptor {
    public String a;

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        if (!(iMessage instanceof PrivilegeScreenChatMessage)) {
            return false;
        }
        PrivilegeScreenChatMessage privilegeScreenChatMessage = (PrivilegeScreenChatMessage) iMessage;
        if (!KtExtFunsKt.isValidUserId(this.a)) {
            this.a = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        }
        if (privilegeScreenChatMessage.user == null) {
            return true;
        }
        if (!KtExtFunsKt.isValidUserId(this.a) || !this.a.equals(privilegeScreenChatMessage.user.getIdStr())) {
            return false;
        }
        return true;
    }
}
