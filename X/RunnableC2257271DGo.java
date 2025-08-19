package X;

import com.bytedance.android.live.feature.api.FeatureType;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.livesdk.message.model.BroadcastPCUMessage;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.sdk.platform.MessagePlatform;

/* renamed from: X.1DGo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public class RunnableC2257271DGo implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ IFeatureService a;

    @Override // java.lang.Runnable
    public final void run() {
        InterfaceC1427810n9M interfaceC1427810n9M = new InterfaceC1427810n9M() { // from class: X.1DGp
            @Override // X.InterfaceC1427810n9M
            public final void LIZ(Object obj, String str) {
                if (obj instanceof BroadcastPCUMessage) {
                    this.LIZ.a.getFeatureManager().LJIILL("aweme_live_preview_pcu", Long.valueOf(((BroadcastPCUMessage) obj).aweme_live_preview_pcu), FeatureType.DYNAMIC_MONITOR);
                }
            }
        };
        this.a.setFeatureImListener(interfaceC1427810n9M);
        MessagePlatform.LJIIIIZZ.LIZ(MessageType.FEARTURE_PCU.getWsMethod(), interfaceC1427810n9M);
        InterfaceC944980aab interfaceC944980aab = new InterfaceC944980aab() { // from class: X.1DGq
            @Override // X.InterfaceC944980aab
            public final void LIZ(C938680aQR c938680aQR) {
                if (c938680aQR.LIZ instanceof C2453309ce) {
                    this.LIZ.a.getFeatureManager().LJIILL("pcu_level", Long.valueOf(((C2453309ce) c938680aQR.LIZ).a), FeatureType.DYNAMIC_MONITOR);
                }
            }
        };
        this.a.setByteLinkListener(interfaceC944980aab);
        MessagePlatform.LIZ().LJII("WebcastPcuLevelBroadcastMessage", interfaceC944980aab);
    }

    public RunnableC2257271DGo(IFeatureService iFeatureService) {
        this.a = iFeatureService;
    }
}
