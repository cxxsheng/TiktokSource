package X;

import com.ss.android.ecom.pigeon.base.init.impl.PigeonOptions;
import com.ss.android.ecom.pigeon.base.init.impl.PigeonSessionInfo;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyClient;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyReceiveMsgExtra;
import com.ss.android.ecom.pigeon.imcloudproxy.IMProxySendMetrics;
import com.ss.android.ecom.pigeon.message.store.impl.MsgStore$imProxyMessageObserver$1;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArraySet;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS856S0100000_25;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0edM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100450edM implements InterfaceC1100440edL {
    public final IMProxyClient LIZ;
    public final PigeonOptions LIZIZ;
    public final InterfaceC1100100ecn LIZJ;
    public final Function0<PigeonSessionInfo> LIZLLL;
    public final CopyOnWriteArraySet<IMProxyMessageObserver> LJ;
    public final Lazy LJFF;
    public final C1100770eds LJI;

    @Override // X.InterfaceC1100440edL
    public final C1099460ebl LIZIZ() {
        return (C1099460ebl) this.LJFF.getValue();
    }

    @Override // X.InterfaceC1100440edL
    public final void LIZ(MsgStore$imProxyMessageObserver$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ.add(listener);
    }

    @Override // X.InterfaceC1100440edL
    public final void LIZJ(MsgStore$imProxyMessageObserver$1 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LJ.remove(listener);
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [X.0eds] */
    public C1100450edM(InterfaceC1100100ecn depContext, PigeonOptions pigeonOptions, IMProxyClient proxyClient, Function0 sessionInfoGetter) {
        Intrinsics.checkNotNullParameter(proxyClient, "proxyClient");
        Intrinsics.checkNotNullParameter(pigeonOptions, "pigeonOptions");
        Intrinsics.checkNotNullParameter(depContext, "depContext");
        Intrinsics.checkNotNullParameter(sessionInfoGetter, "sessionInfoGetter");
        this.LIZ = proxyClient;
        this.LIZIZ = pigeonOptions;
        this.LIZJ = depContext;
        this.LIZLLL = sessionInfoGetter;
        this.LJ = new CopyOnWriteArraySet<>();
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS856S0100000_25(this, 110));
        this.LJI = new IMProxyMessageObserver() { // from class: X.0eds
            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onLoadNewer(List<? extends IMProxyMessage> list, boolean z) {
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onLoadOlder(List<? extends IMProxyMessage> list, boolean z) {
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onQueryMessage(List<? extends IMProxyMessage> list, int i, String str) {
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onDelMessage(IMProxyMessage iMProxyMessage) {
                if (iMProxyMessage == null) {
                    return;
                }
                Iterator<IMProxyMessageObserver> it = this.LIZ.LJ.iterator();
                while (it.hasNext()) {
                    it.next().onDelMessage(iMProxyMessage);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onRecallMessage(IMProxyMessage iMProxyMessage) {
                if (iMProxyMessage == null) {
                    return;
                }
                Iterator<IMProxyMessageObserver> it = this.LIZ.LJ.iterator();
                while (it.hasNext()) {
                    it.next().onRecallMessage(iMProxyMessage);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onAddMessage(int i, IMProxyMessage message) {
                Intrinsics.checkNotNullParameter(message, "message");
                Iterator<IMProxyMessageObserver> it = this.LIZ.LJ.iterator();
                while (it.hasNext()) {
                    it.next().onAddMessage(i, message);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onUpdateMessage(List<? extends IMProxyMessage> list, Map<String, Map<String, String>> map, int i) {
                if (list == null) {
                    return;
                }
                Iterator<IMProxyMessageObserver> it = this.LIZ.LJ.iterator();
                while (it.hasNext()) {
                    it.next().onUpdateMessage(list, map, i);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onGetMessage(List<? extends IMProxyMessage> list, int i, IMProxyReceiveMsgExtra extra) {
                Intrinsics.checkNotNullParameter(extra, "extra");
                if (list == null) {
                    return;
                }
                Iterator<IMProxyMessageObserver> it = this.LIZ.LJ.iterator();
                while (it.hasNext()) {
                    it.next().onGetMessage(list, i, extra);
                }
            }

            @Override // com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessageObserver
            public final void onSendMessage(int i, IMProxyMessage message, IMProxySendMetrics proxyMetrics) {
                Intrinsics.checkNotNullParameter(message, "message");
                Intrinsics.checkNotNullParameter(proxyMetrics, "proxyMetrics");
                Iterator<IMProxyMessageObserver> it = this.LIZ.LJ.iterator();
                while (it.hasNext()) {
                    it.next().onSendMessage(i, message, proxyMetrics);
                }
            }
        };
    }
}
