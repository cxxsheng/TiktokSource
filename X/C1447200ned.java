package X;

import com.bytedance.android.live.api.KtExtFunsKt;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MonitorLogger;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IInterceptor;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0ned, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447200ned implements IInterceptor {
    public String a;

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        if (!(iMessage instanceof C0A6W)) {
            return false;
        }
        C0A6W c0a6w = (C0A6W) iMessage;
        if (!KtExtFunsKt.isValidUserId(this.a)) {
            this.a = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        }
        if (c0a6w.getUserInfo() == null) {
            MonitorLogger monitorLogger = new MonitorLogger();
            monitorLogger.add(MiPushMessage.KEY_CONTENT, c0a6w.getContent());
            monitorLogger.add("is_visiable_to_senter", String.valueOf(c0a6w.isVisibleToSender()));
            monitorLogger.add("support_display_text", String.valueOf(c0a6w.supportDisplayText()));
            monitorLogger.add("client_user_id", String.valueOf(this.a));
            monitorLogger.send("chat_message_exception_log", 0);
            return true;
        }
        if (c0a6w.isVisibleToSender() || c0a6w.getUserInfo() == null || !KtExtFunsKt.isValidUserId(this.a) || !this.a.equals(c0a6w.getUserInfo().getIdStr())) {
            return false;
        }
        return true;
    }
}
