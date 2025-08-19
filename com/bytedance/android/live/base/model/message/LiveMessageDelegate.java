package com.bytedance.android.live.base.model.message;

import java.util.Map;
import kotlin.random.Random;

/* loaded from: classes50.dex */
public final class LiveMessageDelegate implements ILiveMessageDelegate {
    public ICommonMessageData a;
    public int b;
    public String c;
    public int d;
    public transient long e;
    public boolean f;
    public boolean g;
    public long h;
    public long i;
    public long j;
    public long k;
    public long l;

    /* renamed from: m, reason: collision with root package name */
    public long f5562m;
    public boolean n;
    public long o;
    public String p;
    public byte[] q;
    public Map<String, String> r;

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getIntType() {
        return -1;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getPriority() {
        return 0;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public long getConsumeTime() {
        return this.f5562m;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public long getDecodeEndTime() {
        return this.k;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public long getDecodeStartTime() {
        return this.j;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public long getEnqueueDispatchTime() {
        return this.l;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getGeneralMessageType() {
        return this.d;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public long getHttpSendTime() {
        return this.h;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public Map<String, String> getMessageExtra() {
        return this.r;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public int getMessageFrom() {
        return this.b;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public String getMessageMethod() {
        return this.c;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public byte[] getRawPayload() {
        return this.q;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public long getReceiveTime() {
        return this.i;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public long getTimestamp() {
        return this.e;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public String getWRDSSubKey() {
        return this.p;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public long getWRDSVersion() {
        return this.o;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public boolean isFromFirstRequest() {
        return this.g;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public boolean isWRDSMessage() {
        return this.n;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public long getMessageId() {
        ICommonMessageData iCommonMessageData = this.a;
        if (iCommonMessageData != null) {
            return iCommonMessageData.getMessageId();
        }
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final long getRoomId() {
        ICommonMessageData iCommonMessageData = this.a;
        if (iCommonMessageData != null) {
            return iCommonMessageData.getRoomId();
        }
        return 0L;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public final String getWRDSKey() {
        String method;
        ICommonMessageData iCommonMessageData = this.a;
        if (iCommonMessageData == null || (method = iCommonMessageData.getMethod()) == null) {
            return "Unknown";
        }
        return method;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public boolean isGlobalMessage() {
        ICommonMessageData iCommonMessageData = this.a;
        if (iCommonMessageData == null || iCommonMessageData.getRoomId() != -1) {
            return false;
        }
        return true;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public boolean needMonitor() {
        ICommonMessageData iCommonMessageData = this.a;
        if (iCommonMessageData != null && iCommonMessageData.getMonitor() == 1) {
            return true;
        }
        ICommonMessageData iCommonMessageData2 = this.a;
        if (iCommonMessageData2 != null && iCommonMessageData2.getMonitor() == 2) {
            return true;
        }
        return false;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public long getDelayDispatchMs() {
        ICommonMessageData iCommonMessageData = this.a;
        if (iCommonMessageData != null) {
            Long lValueOf = Long.valueOf(iCommonMessageData.getRandomDispatchMs());
            if (lValueOf.longValue() > 0) {
                return Random.Default.nextLong(lValueOf.longValue());
            }
        }
        return 0L;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public boolean isTimeCostCanUse() {
        if (this.f) {
            return false;
        }
        long j = this.h;
        if (j <= 0 || this.i > j) {
            long j2 = this.k;
            if (j2 > this.j) {
                long j3 = this.l;
                if (j3 > j2 && this.f5562m > j3) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public void setCommonMessageData(ICommonMessageData iCommonMessageData) {
        this.a = iCommonMessageData;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setConsumeTime(long j) {
        this.f5562m = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setDecodeEndTime(long j) {
        this.k = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setDecodeStartTime(long j) {
        this.j = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setEnqueueDispatchTime(long j) {
        this.l = j;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public void setGeneralMessageType(int i) {
        this.d = i;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setHttpSendTime(long j) {
        this.h = j;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setIsFromFirstRequest(boolean z) {
        this.g = z;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setIsInsert(boolean z) {
        this.f = z;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public void setMessageExtra(Map<String, String> map) {
        this.r = map;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public void setMessageFrom(int i) {
        this.b = i;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setMessageMethod(String str) {
        this.c = str;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public void setRawPayload(byte[] bArr) {
        this.q = bArr;
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public void setReceiveTime(long j) {
        this.i = j;
    }

    @Override // com.bytedance.android.live.base.model.message.ILiveMessageDelegate
    public void setTimestamp(long j) {
        this.e = j;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSMessage(boolean z) {
        this.n = z;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSSubKey(String str) {
        this.p = str;
    }

    @Override // com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage
    public void setWRDSVersion(long j) {
        this.o = j;
    }
}
