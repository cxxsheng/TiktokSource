package X;

import com.ss.ugc.live.sdk.message.data.IMessage;

/* renamed from: X.0rvn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1611600rvn<T extends IMessage> implements C1DHV {
    public abstract void onPluginMessage(T t2);

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public void onMessage(IMessage iMessage) {
        if (iMessage != null && iMessage.getIntType() == pluginMessageIntType()) {
            onPluginMessage(iMessage);
        }
    }
}
