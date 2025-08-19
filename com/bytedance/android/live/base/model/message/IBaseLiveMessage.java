package com.bytedance.android.live.base.model.message;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.wrds.IWRDSSupportMessage;
import java.util.Map;

/* loaded from: classes27.dex */
public interface IBaseLiveMessage extends IMessage, IWRDSSupportMessage {
    boolean canText();

    boolean currUserIsAnchor();

    ICommonMessageData getBaseMessage();

    long getConsumeTime();

    long getHttpSendTime();

    long getLocalTimestamp();

    Map<String, String> getMessageExtra();

    byte[] getRawPayload();

    long getReceiveTime();

    long getTimestamp();

    boolean isCurrentRoom(long j);

    boolean isFirstHistoryMessage();

    boolean isFromOtherIntercomRoom();

    boolean isInsert();

    boolean isTooMuchMsg();

    void setIsFirstHistoryMessage(boolean z);

    void setLocalInsertMsg(boolean z);

    void setTooMuchMsg(boolean z);

    boolean supportDisplayText();
}
