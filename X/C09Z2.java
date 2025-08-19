package X;

import com.bytedance.android.livesdk.message.model.BaseStreamLiveMessage;
import com.bytedance.android.livesdkapi.message.CommonMessageData;
import com.ss.ugc.live.sdk.message.stream.IStreamMessage;

/* renamed from: X.09Z2, reason: invalid class name */
/* loaded from: classes51.dex */
public abstract class C09Z2 extends BaseStreamLiveMessage {
    @Override // com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public IStreamMessage.DelayMode getDelayMode() {
        return IStreamMessage.DelayMode.SEI_DIFF;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseLiveMessage, X.AbstractC1602990rhu, com.ss.ugc.live.sdk.message.data.IMessage
    public String getMessageMethod() {
        String wsMethod = this.type.getWsMethod();
        if (wsMethod == null) {
            return "";
        }
        return wsMethod;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseStreamLiveMessage, com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public boolean ignoreCondition() {
        CommonMessageData commonMessageData = this.baseMessage;
        if (commonMessageData != null && commonMessageData.diffSei2absSecond >= 0) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.android.livesdk.message.model.BaseStreamLiveMessage, com.ss.ugc.live.sdk.message.stream.IStreamMessage
    public long getTargetSei() {
        CommonMessageData commonMessageData = this.baseMessage;
        if (commonMessageData == null) {
            return 0L;
        }
        return (commonMessageData.createTime + commonMessageData.diffSei2absSecond) * 1000;
    }
}
