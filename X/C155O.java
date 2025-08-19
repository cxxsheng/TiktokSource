package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.ug.sdk.luckydog.api.log.LuckyDogLogger;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.msg.data.SdkMessage;

/* renamed from: X.155O, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C155O implements IMessage {
    public final SdkMessage a;
    public final String b;

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getDelayDispatchMs() {
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getGeneralMessageType() {
        return 0;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return 100099;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getMessageFrom() {
        return 0;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getPriority() {
        return 0;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getRoomId() {
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean isFromFirstRequest() {
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean isGlobalMessage() {
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean needMonitor() {
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setConsumeTime(long j) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setDecodeEndTime(long j) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setDecodeStartTime(long j) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setEnqueueDispatchTime(long j) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setHttpSendTime(long j) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setIsFromFirstRequest(boolean z) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setIsInsert(boolean z) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setMessageMethod(String str) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setReceiveTime(long j) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final String getMessageMethod() {
        return this.a.method;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getMessageId() {
        return this.a.msg_id.longValue();
    }

    public C155O(SdkMessage sdkMessage, String str) {
        this.b = "";
        this.a = sdkMessage;
        this.b = str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DogMessage() bizMsg = ");
        sb.append(str);
        LuckyDogLogger.i("long_link_DogMessage", StringBuilderCache.release(sb));
    }
}
