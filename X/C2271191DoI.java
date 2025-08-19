package X;

import com.bytedance.android.ec.adapter.api.handler.IECExternalMessageListener;
import com.bytedance.android.ec.adapter.api.message.ILiveShoppingMessage;
import com.bytedance.android.ec.adapter.api.message.wrapper.IWrapperMessage;
import com.bytedance.android.ec.adapter.api.message.wrapper.LiveShoppingMessageWrapper;
import com.ss.ugc.live.sdk.message.data.IMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DoI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2271191DoI extends AbstractC2271081Do7<IECExternalMessageListener, C06KZ> {
    public static final C2271191DoI LIZIZ = new C2271191DoI();

    @Override // X.AbstractC2271081Do7
    public final C06KZ LIZJ(IECExternalMessageListener iECExternalMessageListener) {
        final IECExternalMessageListener source = iECExternalMessageListener;
        Intrinsics.checkNotNullParameter(source, "source");
        return new C06KZ() { // from class: X.1Git
            @Override // X.C06KZ
            public final void onMessage(IMessage message) {
                IWrapperMessage liveShoppingMessageWrapper;
                Intrinsics.checkNotNullParameter(message, "message");
                IECExternalMessageListener iECExternalMessageListener2 = source;
                if (message instanceof ILiveShoppingMessage) {
                    liveShoppingMessageWrapper = new LiveShoppingMessageWrapper((ILiveShoppingMessage) message);
                } else if (message instanceof C2493309j6) {
                    liveShoppingMessageWrapper = (IWrapperMessage) message;
                } else {
                    liveShoppingMessageWrapper = null;
                }
                IECExternalMessageListener.DefaultImpls.onMessage$default(iECExternalMessageListener2, liveShoppingMessageWrapper, false, 2, null);
            }
        };
    }
}
