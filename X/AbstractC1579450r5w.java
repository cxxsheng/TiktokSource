package X;

import com.bytedance.android.livesdk.interactivity.api.message.InteractivityMessageType;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;

/* renamed from: X.0r5w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1579450r5w extends AbstractC2572609vt {
    public boolean a;

    public abstract InteractivityMessageType LJIILJJIL();

    @Override // X.AbstractC2572609vt, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final void setLocalInsertMsg(boolean z) {
    }

    @Override // X.AbstractC2572609vt, X.AbstractC1602990rhu, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean supportDisplayText() {
        return false;
    }

    @Override // X.AbstractC2572609vt, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final boolean isTooMuchMsg() {
        return this.a;
    }

    @Override // com.bytedance.android.livesdkapi.message.IExternalLiveMessage
    public final ExternalMessageType getExternalMessageType() {
        return LJIILJJIL().getExternalMessageType();
    }

    @Override // com.ss.ugc.live.sdk.message.data.IMessage
    public final int getIntType() {
        return LJIILJJIL().getMessageIntType();
    }

    @Override // X.AbstractC2572609vt, com.bytedance.android.live.base.model.message.IBaseLiveMessage
    public final void setTooMuchMsg(boolean z) {
        this.a = z;
    }
}
