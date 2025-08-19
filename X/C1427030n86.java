package X;

import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.ies.web.jsbridge2.JsBridge2;
import com.ss.ugc.live.sdk.message.data.IMessage;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import com.ss.ugc.live.sdk.message.interfaces.OnMessageListener;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0n86, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1427030n86 implements InterfaceC1409360mfb {
    public final IHybridComponent a;
    public final C1427050n88 b;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod.Provider
    public final BaseStatefulMethod<?, ?> provideMethod() {
        return new BaseStatefulMethod<JSONObject, Object>() { // from class: X.0n87
            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void onTerminate() {
            }

            @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
            public final void invoke(JSONObject jSONObject, CallContext context) {
                IMessageManager iMessageManagerLIZIZ;
                JSONObject params = jSONObject;
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context, "context");
                if (Intrinsics.areEqual(params.optString("enableMsgMonitor", "0"), ProfileManager.VERSION) && (iMessageManagerLIZIZ = C1461740o25.LIZIZ()) != null) {
                    iMessageManagerLIZIZ.addMessageListener(2001, this.a.b);
                }
            }
        };
    }

    @Override // X.InterfaceC1409360mfb
    public final void release() {
        IMessageManager iMessageManagerLIZIZ = C1461740o25.LIZIZ();
        if (iMessageManagerLIZIZ != null) {
            iMessageManagerLIZIZ.removeMessageListener(2001, this.b);
        }
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.0n88] */
    public C1427030n86(final JsBridge2 jsBridge2) {
        this.b = new OnMessageListener() { // from class: X.0n88
            @Override // com.ss.ugc.live.sdk.message.interfaces.OnMessageListener
            public final void onMessage(IMessage iMessage) {
                String messageContent;
                if (iMessage != null && iMessage.getIntType() == 2001 && (iMessage instanceof InterfaceC1427060n89)) {
                    InterfaceC1427060n89 interfaceC1427060n89 = (InterfaceC1427060n89) iMessage;
                    C1427030n86 c1427030n86 = this.a;
                    JsBridge2 jsBridge22 = jsBridge2;
                    if (interfaceC1427060n89.getMessageType() == 7 && (messageContent = interfaceC1427060n89.getMessageContent()) != null) {
                        IHybridComponent iHybridComponent = c1427030n86.a;
                        if (iHybridComponent != null) {
                            iHybridComponent.sendJsEvent("updateRealTimeNum", messageContent);
                        } else {
                            if (jsBridge22 == null) {
                                return;
                            }
                            jsBridge22.LJI("updateRealTimeNum", messageContent);
                        }
                    }
                }
            }
        };
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1427030n86(IHybridComponent hybridComponent) {
        this((JsBridge2) null);
        Intrinsics.checkNotNullParameter(hybridComponent, "hybridComponent");
        this.a = hybridComponent;
    }
}
