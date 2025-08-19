package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AD7, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0AD7 implements IBaseLiveMessage {
    public String a = "--default--";
    public boolean b;
    public boolean c;
    public long d;
    public String e;

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean canText() {
        return true;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final ICommonMessageData getBaseMessage() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final long getConsumeTime() {
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getDelayDispatchMs() {
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getGeneralMessageType() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final long getHttpSendTime() {
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final long getLocalTimestamp() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final Map<String, String> getMessageExtra() {
        return null;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getMessageFrom() {
        return 0;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getMessageId() {
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getPriority() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final byte[] getRawPayload() {
        return null;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final long getReceiveTime() {
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getRoomId() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final long getTimestamp() {
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean isCurrentRoom(long j) {
        return true;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean isFirstHistoryMessage() {
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean isFromFirstRequest() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean isFromOtherIntercomRoom() {
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean isGlobalMessage() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean isInsert() {
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final boolean needMonitor() {
        return false;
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

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final void setIsFirstHistoryMessage(boolean z) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setIsFromFirstRequest(boolean z) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setIsInsert(boolean z) {
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final void setLocalInsertMsg(boolean z) {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setReceiveTime(long j) {
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final String getMessageMethod() {
        return this.a;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final String getWRDSKey() {
        return this.a;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final String getWRDSSubKey() {
        return this.e;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final long getWRDSVersion() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean isTooMuchMsg() {
        return this.b;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final boolean isWRDSMessage() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final void setTooMuchMsg(boolean z) {
        this.b = z;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final void setWRDSMessage(boolean z) {
        this.c = z;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final void setWRDSSubKey(String str) {
        this.e = str;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final void setWRDSVersion(long j) {
        this.d = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final void setMessageMethod(String method) {
        Intrinsics.checkNotNullParameter(method, "method");
        this.a = method;
    }
}
