package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.message.interfaces.OnWSPayloadListener;
import com.ss.ugc.live.sdk.msg.unify.business.UnifyLiveMessageDispatcher;
import com.ss.ugc.live.sdk.msg.unify.data.idl.UMGWCustomData;
import com.ss.ugc.live.sdk.msg.unify.network.UnifyWSState;
import com.ss.ugc.live.sdk.msg.utils.StateMachine;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.jvm.internal.ALambdaS932S0100000_48;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DJ0, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DJ0 implements InterfaceC2257321DGt {
    public final CopyOnWriteArraySet<InterfaceC2257441DHf> a;
    public OnWSPayloadListener b;
    public final StateMachine<C1DKG, AbstractC2257931DJc, C1DJT> c;
    public final long d;
    public final UnifyWSState e;
    public final C1DH1 f;
    public final C1DJ4 g;
    public final InterfaceC2257921DJb h;

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean isWSConnected() {
        return this.e.LIZJ();
    }

    @Override // X.InterfaceC2257321DGt
    public final void unregister() {
        this.c.LIZLLL(C2257991DJi.LIZ);
    }

    public final int LJIIIIZZ() {
        return this.f.LIZJ().LIZIZ;
    }

    public final int LJIIJ() {
        return this.f.LIZJ().LIZ;
    }

    public final C1DKG LJIIJJI() {
        return this.c.LIZIZ();
    }

    public final String LJ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("[service: ");
        sb.append(LJIIJ());
        sb.append(", method: ");
        sb.append(LJIIIIZZ());
        sb.append(", token: ");
        sb.append(this.d);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public final List<UMGWCustomData> LJI() {
        Map<String, String> mapLIZLLL = this.f.LIZLLL();
        ArrayList arrayList = new ArrayList(mapLIZLLL.size());
        for (Map.Entry<String, String> entry : mapLIZLLL.entrySet()) {
            arrayList.add(new UMGWCustomData(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    public final List<UMGWCustomData> LJIIIZ() {
        Map<String, String> map = this.f.LIZJ().LIZJ;
        Intrinsics.checkNotNullExpressionValue(map, "unifyRegisterParams.customParams");
        ArrayList arrayList = new ArrayList(map.size());
        for (Map.Entry<String, String> entry : map.entrySet()) {
            arrayList.add(new UMGWCustomData(entry.getKey(), entry.getValue()));
        }
        return arrayList;
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final void setOnWSPayloadListener(OnWSPayloadListener onWSPayloadListener) {
        this.b = onWSPayloadListener;
    }

    public final void LIZ(UnifyLiveMessageDispatcher listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.a.add(listener);
    }

    @Override // com.ss.ugc.live.sdk.message.interfaces.IMessageWSDelegate
    public final boolean sendWSPayload(PayloadItem payloadItem) {
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        if (isWSConnected()) {
            this.e.LIZLLL(payloadItem);
            return true;
        }
        return false;
    }

    public C1DJ0(long j, UnifyWSState wsState, C2257331DGu unifyBusinessConfig, C1DJ4 unifyLinkManager, C1DJ3 onBridgeStateListener) {
        Intrinsics.checkNotNullParameter(wsState, "wsState");
        Intrinsics.checkNotNullParameter(unifyBusinessConfig, "unifyBusinessConfig");
        Intrinsics.checkNotNullParameter(unifyLinkManager, "unifyLinkManager");
        Intrinsics.checkNotNullParameter(onBridgeStateListener, "onBridgeStateListener");
        this.d = j;
        this.e = wsState;
        this.f = unifyBusinessConfig;
        this.g = unifyLinkManager;
        this.h = onBridgeStateListener;
        this.a = new CopyOnWriteArraySet<>();
        C909770Zfo c909770Zfo = StateMachine.LIZJ;
        ALambdaS932S0100000_48 aLambdaS932S0100000_48 = new ALambdaS932S0100000_48(this, 502);
        c909770Zfo.getClass();
        this.c = C909770Zfo.LIZ(aLambdaS932S0100000_48);
    }
}
