package X;

import com.bytedance.android.live.base.model.message.IBaseInteractivityMessage;
import com.bytedance.android.livesdk.message.model.BaseLiveMessage;
import com.bytedance.android.livesdkapi.message.MessageIdentity;
import com.bytedance.android.tools.pbadapter.annotation.IgnoreProtoFieldCheck;

/* renamed from: X.0A1z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public abstract class AbstractC260320A1z extends BaseLiveMessage implements IBaseInteractivityMessage {

    @IgnoreProtoFieldCheck
    public transient MessageIdentity messageIdentity;

    @Override // com.bytedance.android.live.base.model.message.IBaseInteractivityMessage
    public MessageIdentity getMessageIdentity() {
        return this.messageIdentity;
    }

    @Override // com.bytedance.android.live.base.model.message.IBaseInteractivityMessage
    public void setMessageIdentity(MessageIdentity messageIdentity) {
        this.messageIdentity = messageIdentity;
    }
}
