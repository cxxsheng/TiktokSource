package X;

import com.bytedance.android.livesdk.message.model.LinkerMessage;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;

/* renamed from: X.061Q, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C061Q implements OnMessageListener {
    public IMessage a;

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        if ((iMessage instanceof LinkerMessage) && ((LinkerMessage) iMessage).mScene == 14) {
            this.a = iMessage;
        }
    }
}
