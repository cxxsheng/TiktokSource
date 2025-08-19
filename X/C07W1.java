package X;

import com.bytedance.android.live.base.model.message.IPaidLiveDataMessage;
import com.bytedance.android.live.base.model.message.IPaidLiveTypeModifyMessage;
import com.bytedance.android.livesdk.player.LivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.ILivePlayerClient;
import com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07W1, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07W1 implements C07V2, IPaidLiveMessageListener {
    public ILivePlayerClient a;

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public final void onPaidLiveDataMessage(IPaidLiveDataMessage iPaidLiveDataMessage) {
    }

    @Override // X.C07W2
    public final ILivePlayerClient player() {
        return this.a;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
    public final void onMessage(IMessage iMessage) {
        IPaidLiveMessageListener.DefaultImpls.LIZ(this, iMessage);
    }

    @Override // com.bytedance.android.livesdkapi.roomplayer.IPaidLiveMessageListener
    public final void onPaidLiveTypeModifyMessage(IPaidLiveTypeModifyMessage iPaidLiveTypeModifyMessage) {
        IPaidLiveMessageListener.DefaultImpls.onPaidLiveTypeModifyMessage(this, iPaidLiveTypeModifyMessage);
    }

    @Override // X.C07W2
    public final void LIZ(LivePlayerClient client) {
        Intrinsics.checkNotNullParameter(client, "client");
        this.a = client;
    }
}
