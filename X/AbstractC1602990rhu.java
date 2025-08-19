package X;

import android.os.SystemClock;
import com.bytedance.android.live.base.model.ModelUtilsKt;
import com.bytedance.android.live.base.model.message.IBaseLiveMessage;
import com.bytedance.android.live.base.model.message.ICommonMessageData;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.random.Random;

@IgnoreProtoFieldCheck
/* renamed from: X.0rhu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1602990rhu implements IBaseLiveMessage {

    @IgnoreProtoFieldCheck
    @SerializedName("common")
    public CommonMessageData baseMessage;
    public long consumeTime;
    public boolean currUserIsAnchor;
    public long decodeEndTime;
    public long decodeStartTime;
    public long enqueueDispatchTime;
    public int fromChannel;
    public int generalMessageType;
    public long httpSendTime;
    public boolean isFirstRequest;
    public boolean isInsert;
    public boolean isWRDSMessage;
    public volatile long localTimestamp = SystemClock.elapsedRealtime();
    public Map<String, String> messageExtra;
    public int messageFrom;
    public String messageMethod;
    public long offset;
    public transient byte[] rawPayload;
    public long receiveTime;
    public transient long timestamp;
    public String wrdsSubKey;
    public long wrdsVersion;

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean canText() {
        return false;
    }

    public void checkValid() {
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getPriority() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isFromOtherIntercomRoom() {
        return false;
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
    public CommonMessageData getBaseMessage() {
        return this.baseMessage;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public long getConsumeTime() {
        return this.consumeTime;
    }

    public long getDecodeEndTime() {
        return this.decodeEndTime;
    }

    public long getDecodeStartTime() {
        return this.decodeStartTime;
    }

    public long getEnqueueDispatchTime() {
        return this.enqueueDispatchTime;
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

    public long getOffset() {
        return this.offset;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public byte[] getRawPayload() {
        return this.rawPayload;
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
    public String getWRDSKey() {
        return this.messageMethod;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public String getWRDSSubKey() {
        return this.wrdsSubKey;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public long getWRDSVersion() {
        return this.wrdsVersion;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public boolean isFromFirstRequest() {
        return this.isFirstRequest;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isInsert() {
        return this.isInsert;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public boolean isWRDSMessage() {
        return this.isWRDSMessage;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public long getRoomId() {
        CommonMessageData commonMessageData = this.baseMessage;
        if (commonMessageData != null) {
            return commonMessageData.getRoomId();
        }
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public boolean isGlobalMessage() {
        CommonMessageData commonMessageData = this.baseMessage;
        if (commonMessageData != null && commonMessageData.roomId == -1) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public long getDelayDispatchMs() {
        CommonMessageData commonMessageData = this.baseMessage;
        if (commonMessageData != null) {
            long j = commonMessageData.randomDispatchMs;
            if (j > 0) {
                return Random.Default.nextLong(j);
            }
        }
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public long getMessageId() {
        if (getBaseMessage() != null) {
            return getBaseMessage().getMessageId();
        }
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public boolean needMonitor() {
        if (getBaseMessage() != null && getBaseMessage().getMonitor() != 0) {
            return true;
        }
        return false;
    }

    public boolean isTimeCostCanUse() {
        if (this.isInsert) {
            return false;
        }
        long j = this.httpSendTime;
        if (j > 0 && this.receiveTime <= j) {
            return false;
        }
        long j2 = this.decodeEndTime;
        if (j2 <= this.decodeStartTime) {
            return false;
        }
        long j3 = this.enqueueDispatchTime;
        if (j3 <= j2 || this.consumeTime <= j3) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setConsumeTime(long j) {
        this.consumeTime = j;
    }

    public void setCurrUserIsAnchor(boolean z) {
        this.currUserIsAnchor = z;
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

    public void setGeneralMessageType(int i) {
        this.generalMessageType = i;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setHttpSendTime(long j) {
        this.httpSendTime = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setIsFromFirstRequest(boolean z) {
        this.isFirstRequest = z;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setIsInsert(boolean z) {
        this.isInsert = z;
    }

    public void setMessageFrom(int i) {
        this.messageFrom = i;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setMessageMethod(String str) {
        this.messageMethod = str;
    }

    public void setOffset(long j) {
        this.offset = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setReceiveTime(long j) {
        this.receiveTime = j;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSMessage(boolean z) {
        this.isWRDSMessage = z;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSSubKey(String str) {
        this.wrdsSubKey = str;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSVersion(long j) {
        this.wrdsVersion = j;
    }

    public long getReceiveNtpTime(long j) {
        if (this.fromChannel == 1) {
            return this.receiveTime;
        }
        return j + this.receiveTime;
    }

    public void setBaseMessage(ICommonMessageData iCommonMessageData) {
        this.baseMessage = (CommonMessageData) ModelUtilsKt.LIZ(CommonMessageData.class, iCommonMessageData);
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isCurrentRoom(long j) {
        long j2;
        CommonMessageData commonMessageData = this.baseMessage;
        if (commonMessageData != null) {
            j2 = commonMessageData.roomId;
        } else {
            j2 = 0;
        }
        if (j != 0 && j == j2) {
            return true;
        }
        return false;
    }
}
