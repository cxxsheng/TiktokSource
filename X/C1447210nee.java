package X;

import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.ICommonChatMessage;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.LIVE_SUBSCRIBE_VIP_SHOW;
import com.bytedance.android.livesdk.log.MonitorLogger;
import com.bytedance.android.livesdk.message.model.EmojiChatMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName;
import com.xiaomi.mipush.sdk.MiPushMessage;

/* renamed from: X.0nee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447210nee implements IInterceptorWithName {
    public String a;

    @Override // com.ss.ugc.live.sdk.message.interceptor.IInterceptorWithName
    public final String getName() {
        return "ChatUserIdCheck";
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IInterceptor
    public final boolean onMessage(IMessage iMessage) {
        String string;
        if (iMessage instanceof ICommonChatMessage) {
            ICommonChatMessage iCommonChatMessage = (ICommonChatMessage) iMessage;
            if (TextUtils.isEmpty(this.a) || "0".equals(this.a)) {
                this.a = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
            }
            if (iCommonChatMessage.getUserInfo() == null) {
                MonitorLogger monitorLogger = new MonitorLogger();
                monitorLogger.add(MiPushMessage.KEY_CONTENT, iCommonChatMessage.getContent());
                monitorLogger.add("is_visiable_to_senter", String.valueOf(iCommonChatMessage.isVisibleToSender()));
                monitorLogger.add("support_display_text", String.valueOf(iCommonChatMessage.supportDisplayText()));
                monitorLogger.add("client_user_id", String.valueOf(this.a));
                monitorLogger.send("chat_message_exception_log", 0);
                return true;
            }
            if (!iCommonChatMessage.isVisibleToSender() && iCommonChatMessage.getUserInfo() != null && !TextUtils.isEmpty(this.a) && !"0".equals(this.a) && TextUtils.equals(this.a, iCommonChatMessage.getUserInfo().getIdString())) {
                return true;
            }
            return false;
        }
        if (!(iMessage instanceof EmojiChatMessage)) {
            return false;
        }
        if (!LIVE_SUBSCRIBE_VIP_SHOW.INSTANCE.getValue().booleanValue()) {
            return true;
        }
        EmojiChatMessage emojiChatMessage = (EmojiChatMessage) iMessage;
        if (emojiChatMessage.isSelfSendFake()) {
            return false;
        }
        if (TextUtils.isEmpty(this.a) || "0".equals(this.a)) {
            this.a = ((IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)).user().getCurrentUserIdStr();
        }
        if (emojiChatMessage.getUserInfo() == null) {
            MonitorLogger monitorLogger2 = new MonitorLogger();
            if (emojiChatMessage.getEmojiContent() != null) {
                string = emojiChatMessage.getEmojiContent().toString();
            } else {
                string = "";
            }
            monitorLogger2.add(MiPushMessage.KEY_CONTENT, string);
            monitorLogger2.add("support_display_text", String.valueOf(emojiChatMessage.supportDisplayText()));
            monitorLogger2.add("client_user_id", String.valueOf(this.a));
            monitorLogger2.send("chat_message_exception_log", 0);
            return true;
        }
        if (emojiChatMessage.getUserInfo() != null && !TextUtils.isEmpty(this.a) && !"0".equals(this.a) && TextUtils.equals(this.a, emojiChatMessage.getUserInfo().getIdString())) {
            return true;
        }
        return false;
    }
}
