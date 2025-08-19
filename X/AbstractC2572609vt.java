package X;

import com.bytedance.android.livesdkapi.message.IExternalLiveMessage;

/* renamed from: X.09vt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public abstract class AbstractC2572609vt extends AbstractC1602990rhu implements IExternalLiveMessage {
    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isFirstHistoryMessage() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean isTooMuchMsg() {
        return false;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setIsFirstHistoryMessage(boolean z) {
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setLocalInsertMsg(boolean z) {
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public void setTooMuchMsg(boolean z) {
    }

    @Override // X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public boolean supportDisplayText() {
        return false;
    }

    @Override // X.AbstractC1602990rhu
    public void checkValid() {
    }
}
