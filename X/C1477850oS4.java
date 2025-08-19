package X;

import com.bytedance.android.live.xplay.basic.api.XplayBasicMessageType;
import com.bytedance.android.live.xplay.basic.log.XplayLog;
import com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oS4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1477850oS4 implements IXplayMessageInterface.ReceiveMsgListener, C0PNL {
    public IXplayMessageInterface a;
    public final HashMap<XplayBasicMessageType, InterfaceC648070PNi> b = new HashMap<>();

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface.ReceiveMsgListener
    public final void onReceiveExitGameRequest() {
        XplayLog.LIZ("XplayMessageManager", "onReceiveExitGameRequest");
    }

    @Override // X.C0PNL
    public final void LIZIZ(XplayBasicMessageType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.b.remove(type);
    }

    @Override // X.C0PNL
    public final void sendFrequentCustomMessage(String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        IXplayMessageInterface iXplayMessageInterface = this.a;
        if (iXplayMessageInterface != null) {
            iXplayMessageInterface.sendFrequentCustomMessage(message);
        }
    }

    @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface.ReceiveMsgListener
    public final void onReceiveCustomMsg(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onReceiveCustomMsg: ");
        sb.append(str);
        XplayLog.LIZJ("XplayMessageManager", StringBuilderCache.release(sb));
        if (str != null) {
            Iterator<Map.Entry<XplayBasicMessageType, InterfaceC648070PNi>> it = this.b.entrySet().iterator();
            while (it.hasNext()) {
                it.next().getValue().s6(str);
            }
        }
    }

    @Override // X.C0PNL
    public final void LIZ(XplayBasicMessageType type, InterfaceC648070PNi listener) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.b.put(type, listener);
    }

    @Override // X.C0PNL
    public final void LIZJ(String message, final InterfaceC648240PNz interfaceC648240PNz) {
        Intrinsics.checkNotNullParameter(message, "message");
        IXplayMessageInterface iXplayMessageInterface = this.a;
        if (iXplayMessageInterface != null) {
            IXplayMessageInterface.SendMsgListener sendMsgListener = new IXplayMessageInterface.SendMsgListener() { // from class: X.0oSF
                @Override // com.bytedance.android.livehostapi.business.depend.xplay.IXplayMessageInterface.SendMsgListener
                public final void onSendResult(boolean z, int i, String str, String str2) {
                    InterfaceC648240PNz interfaceC648240PNz2 = interfaceC648240PNz;
                    if (interfaceC648240PNz2 != null) {
                        interfaceC648240PNz2.onSendResult(z, i, str, str2);
                    }
                }
            };
            if (iXplayMessageInterface != null) {
                iXplayMessageInterface.sendMsgWithListener(message, sendMsgListener);
                return;
            }
            return;
        }
        if (interfaceC648240PNz != null) {
            interfaceC648240PNz.onSendResult(false, -1, "message manager not initialized", null);
        }
    }
}
