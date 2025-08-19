package X;

import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06KX, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06KX implements InterfaceC19703311wC {
    public final IMessageManager LIZ;
    public final Map<C06KZ, OnMessageListener> LIZIZ = new HashMap();

    public C06KX(IMessageManager iMessageManager) {
        this.LIZ = iMessageManager;
    }

    @Override // X.InterfaceC19703311wC
    public final void LIZIZ(C06KZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IMessageManager iMessageManager = this.LIZ;
        if (iMessageManager != null) {
            iMessageManager.removeMessageListener((OnMessageListener) ((HashMap) this.LIZIZ).get(listener));
        }
        ((HashMap) this.LIZIZ).remove(listener);
    }

    @Override // X.InterfaceC19703311wC
    public final void LIZ(int i, final C06KZ listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        HashMap map = (HashMap) this.LIZIZ;
        if (map.get(listener) == null) {
            map.put(listener, new OnMessageListener() { // from class: X.06KY
                @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
                public final void onMessage(IMessage iMessage) {
                    C06KZ c06kz = listener;
                    Intrinsics.checkNotNull(iMessage);
                    c06kz.onMessage(iMessage);
                }
            });
        }
        IMessageManager iMessageManager = this.LIZ;
        if (iMessageManager != null) {
            iMessageManager.addMessageListener(i, (OnMessageListener) ((HashMap) this.LIZIZ).get(listener));
        }
    }
}
