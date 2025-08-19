package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS2S2500000_43;
import android.view.View;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.container.api.CenterServiceType;
import com.bytedance.android.live.revenue.platform.container.impl.core.NotifyServiceCenterStateRequest;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.channel.AbstractChannelClient;
import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17g6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21132317g6<T, R> implements InterfaceC21134017gN<T, R> {
    public final InterfaceC21133317gG LIZ;
    public final InterfaceC21132817gB<T, R> LIZIZ;
    public final AioCallContext LIZJ;
    public final Function0<Pair<View, String>> LIZLLL;
    public final CompositeDisposable LJ;

    public C21132317g6(C21123917ek serviceHub, C21132517g8 typeAdapter, AioCallContext aioCallContext, Function0 getMonitorParams) {
        Intrinsics.checkNotNullParameter(serviceHub, "serviceHub");
        Intrinsics.checkNotNullParameter(typeAdapter, "typeAdapter");
        Intrinsics.checkNotNullParameter(aioCallContext, "aioCallContext");
        Intrinsics.checkNotNullParameter(getMonitorParams, "getMonitorParams");
        this.LIZ = serviceHub;
        this.LIZIZ = typeAdapter;
        this.LIZJ = aioCallContext;
        this.LIZLLL = getMonitorParams;
        this.LJ = new CompositeDisposable();
    }

    @Override // X.InterfaceC21134017gN
    public final void LIZ(final String interfaceId, final String methodId, final AbstractChannelClient.a channel, BytesContentType preferredContentType) {
        Intrinsics.checkNotNullParameter(interfaceId, "interfaceId");
        Intrinsics.checkNotNullParameter(methodId, "methodId");
        Intrinsics.checkNotNullParameter(channel, "channel");
        Intrinsics.checkNotNullParameter(preferredContentType, "preferredContentType");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onAccept interfaceid: ");
        sb.append(interfaceId);
        sb.append(", methodId: ");
        sb.append(methodId);
        C21223317um.LIZLLL("RevenueJsMethodServer", StringBuilderCache.release(sb));
        InterfaceC21124217en interfaceC21124217enLIZIZ = this.LIZ.LIZIZ(interfaceId);
        if (interfaceC21124217enLIZIZ == null) {
            interfaceC21124217enLIZIZ = new InterfaceC21124217en() { // from class: X.17eh
                @Override // X.InterfaceC21124217en
                public final boolean LIZ(String interfaceId2) {
                    Intrinsics.checkNotNullParameter(interfaceId2, "interfaceId");
                    return true;
                }

                @Override // X.InterfaceC21124217en
                public final void LIZJ(C21123917ek serviceHub) {
                    Intrinsics.checkNotNullParameter(serviceHub, "serviceHub");
                }

                @Override // X.InterfaceC21124217en
                public final void LJII(C21123917ek serviceHub) {
                    Intrinsics.checkNotNullParameter(serviceHub, "serviceHub");
                }

                @Override // X.InterfaceC21124217en
                public final C21124017el LIZIZ(Object arguments, String interfaceId2, String methodId2) {
                    NotifyServiceCenterStateRequest.State stateLJIILL;
                    Intrinsics.checkNotNullParameter(interfaceId2, "interfaceId");
                    Intrinsics.checkNotNullParameter(methodId2, "methodId");
                    Intrinsics.checkNotNullParameter(arguments, "arguments");
                    C21130017fj c21130017fj = new C21130017fj(((C21130617fp) arguments).LIZ, System.currentTimeMillis());
                    if (!C671060QDt.LIZIZ().getServiceCenter()) {
                        Observable observableError = Observable.error(C21129117fa.LIZLLL(interfaceId2));
                        Intrinsics.checkNotNullExpressionValue(observableError, "error(throwable)");
                        return new C21124017el(observableError, (Object) null, 6);
                    }
                    RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
                    ScopeManager.LIZ.getClass();
                    InterfaceC21122117eS interfaceC21122117eS = (InterfaceC21122117eS) ScopeManager.LJFF(companion, InterfaceC21122117eS.class);
                    if (interfaceC21122117eS != null) {
                        stateLJIILL = interfaceC21122117eS.LJIILL();
                    } else {
                        stateLJIILL = null;
                    }
                    if (stateLJIILL == NotifyServiceCenterStateRequest.State.STOPPED) {
                        Observable observableError2 = Observable.error(C21129117fa.LIZLLL(interfaceId2));
                        Intrinsics.checkNotNullExpressionValue(observableError2, "error(throwable)");
                        return new C21124017el(observableError2, (Object) null, 6);
                    }
                    Object objLJFF = ScopeManager.LJFF(companion, InterfaceC21122117eS.class);
                    Intrinsics.checkNotNull(objLJFF);
                    C21122217eT c21122217eT = InterfaceC21122117eS.LJJLJ;
                    CenterServiceType centerServiceType = CenterServiceType.BUSINESS_SERVICE;
                    c21122217eT.getClass();
                    return new C21124017el(((InterfaceC21122117eS) objLJFF).LJJIIJ(C21122217eT.LIZ(centerServiceType), interfaceId2, methodId2, c21130017fj, false), (Object) null, 6);
                }
            };
        }
        C21132717gA c21132717gA = new C21132717gA();
        channel.LIZ(c21132717gA);
        final CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJ.add(compositeDisposable);
        channel.LJIIIIZZ = new InterfaceC21135717ge() { // from class: X.17gF
            @Override // X.InterfaceC21135717ge
            public final void LIZ(boolean z) {
            }

            @Override // X.InterfaceC21135717ge
            public final void LIZIZ() {
                compositeDisposable.dispose();
            }
        };
        DisposableKt.bind(c21132717gA.LIZJ.take(1L).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS2S2500000_43(this, interfaceId, preferredContentType, methodId, channel, interfaceC21124217enLIZIZ, compositeDisposable, 0), 901), new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.17g1
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                C21132317g6 c21132317g6 = this.a;
                InterfaceC21132617g9 interfaceC21132617g9 = channel;
                String str = interfaceId;
                String str2 = methodId;
                Throwable th = (Throwable) obj;
                Pair<View, String> pairInvoke = c21132317g6.LIZLLL.invoke();
                View first = pairInvoke.getFirst();
                String second = pairInvoke.getSecond();
                String channelId = interfaceC21132617g9.getChannelId();
                Intrinsics.checkNotNull(th);
                C21132017g3.LIZJ(first, second, channelId, str, str2, th, "android", "lynx");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("write err ");
                sb2.append(str);
                sb2.append(", methodId: ");
                sb2.append(str2);
                sb2.append("  ");
                sb2.append(th);
                C21223317um.LIZJ(4, "RevenueJsMethodServer", StringBuilderCache.release(sb2), null);
                return Unit.INSTANCE;
            }
        }, 902)), this.LJ);
    }
}
