package com.bytedance.android.live.base.model.message;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage;
import java.util.Map;

/* loaded from: classes27.dex */
public interface ILiveMessageDelegate extends IMessage, IWRDSSupportMessage {
    long getConsumeTime();

    long getDecodeEndTime();

    long getDecodeStartTime();

    long getEnqueueDispatchTime();

    long getHttpSendTime();

    Map<String, String> getMessageExtra();

    byte[] getRawPayload();

    long getReceiveTime();

    long getTimestamp();

    boolean isTimeCostCanUse();

    void setCommonMessageData(ICommonMessageData iCommonMessageData);

    void setGeneralMessageType(int i);

    void setMessageExtra(Map<String, String> map);

    void setMessageFrom(int i);

    void setRawPayload(byte[] bArr);

    void setTimestamp(long j);
}
