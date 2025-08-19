package X;

import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import java.util.Map;

/* renamed from: X.0r1j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1576840r1j implements IBaseLiveMessage {
    public String WRDSSubKey;
    public long WRDSVersion;
    public ICommonMessageData baseMessage;
    public long consumeTime;
    public final boolean currUserIsAnchor;
    public long decodeEndTime;
    public long decodeStartTime;
    public long enqueueDispatchTime;
    public int generalMessageType;
    public long httpSendTime;
    public boolean isFromFirstRequest;
    public boolean isInsert;
    public boolean isLocalInsertMsg;
    public boolean isTooMuchMsg;
    public boolean isWRDSMessage;
    public long localTimestamp;
    public Map<String, String> messageExtra;
    public int messageFrom;
    public String messageMethod = "";
    public long receiveTime;
    public transient long timestamp;

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public long getDelayDispatchMs() {
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return 0;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getPriority() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isFirstHistoryMessage() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isFromOtherIntercomRoom() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setIsFirstHistoryMessage(boolean z) {
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean currUserIsAnchor() {
        return this.currUserIsAnchor;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public ICommonMessageData getBaseMessage() {
        return this.baseMessage;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public long getConsumeTime() {
        return this.consumeTime;
    }

    public final boolean getCurrUserIsAnchor() {
        return this.currUserIsAnchor;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getGeneralMessageType() {
        return this.generalMessageType;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public long getHttpSendTime() {
        return this.httpSendTime;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public long getLocalTimestamp() {
        return this.localTimestamp;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public Map<String, String> getMessageExtra() {
        return this.messageExtra;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getMessageFrom() {
        return this.messageFrom;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public String getMessageMethod() {
        return this.messageMethod;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public long getReceiveTime() {
        return this.receiveTime;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public long getTimestamp() {
        return this.timestamp;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public String getWRDSSubKey() {
        return this.WRDSSubKey;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public long getWRDSVersion() {
        return this.WRDSVersion;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public boolean isFromFirstRequest() {
        return this.isFromFirstRequest;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isInsert() {
        return this.isInsert;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isTooMuchMsg() {
        return this.isTooMuchMsg;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public boolean isWRDSMessage() {
        return this.isWRDSMessage;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public long getMessageId() {
        ICommonMessageData iCommonMessageData = this.baseMessage;
        if (iCommonMessageData != null) {
            return iCommonMessageData.getMessageId();
        }
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public long getRoomId() {
        ICommonMessageData iCommonMessageData = this.baseMessage;
        if (iCommonMessageData != null) {
            return iCommonMessageData.getRoomId();
        }
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public String getWRDSKey() {
        String method;
        ICommonMessageData iCommonMessageData = this.baseMessage;
        if (iCommonMessageData == null || (method = iCommonMessageData.getMethod()) == null) {
            return "";
        }
        return method;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public boolean isGlobalMessage() {
        ICommonMessageData iCommonMessageData = this.baseMessage;
        if (iCommonMessageData == null || iCommonMessageData.getRoomId() != -1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public boolean needMonitor() {
        ICommonMessageData iCommonMessageData = this.baseMessage;
        if (iCommonMessageData != null && iCommonMessageData.getMonitor() == 1) {
            return true;
        }
        ICommonMessageData iCommonMessageData2 = this.baseMessage;
        if (iCommonMessageData2 != null && iCommonMessageData2.getMonitor() == 2) {
            return true;
        }
        return false;
    }

    public void setBaseMessage(ICommonMessageData iCommonMessageData) {
        this.baseMessage = iCommonMessageData;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setConsumeTime(long j) {
        this.consumeTime = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setDecodeEndTime(long j) {
        this.decodeEndTime = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setDecodeStartTime(long j) {
        this.decodeStartTime = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setEnqueueDispatchTime(long j) {
        this.enqueueDispatchTime = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setHttpSendTime(long j) {
        this.httpSendTime = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setIsFromFirstRequest(boolean z) {
        this.isFromFirstRequest = z;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setIsInsert(boolean z) {
        this.isInsert = z;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setLocalInsertMsg(boolean z) {
        this.isLocalInsertMsg = z;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setReceiveTime(long j) {
        this.receiveTime = j;
    }

    public final void setTimestamp(long j) {
        this.timestamp = j;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setTooMuchMsg(boolean z) {
        this.isTooMuchMsg = z;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSMessage(boolean z) {
        this.isWRDSMessage = z;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSSubKey(String str) {
        this.WRDSSubKey = str;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSVersion(long j) {
        this.WRDSVersion = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setMessageMethod(String str) {
        if (str == null) {
            str = "";
        }
        this.messageMethod = str;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isCurrentRoom(long j) {
        long roomId;
        ICommonMessageData iCommonMessageData = this.baseMessage;
        if (iCommonMessageData != null) {
            roomId = iCommonMessageData.getRoomId();
        } else {
            roomId = 0;
        }
        if (j != 0 && j == roomId) {
            return true;
        }
        return false;
    }
}
