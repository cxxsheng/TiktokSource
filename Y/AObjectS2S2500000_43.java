package Y;

import X.C1634510sWk;
import X.C21093317Zo;
import X.C21130617fp;
import X.C21132317g6;
import X.InterfaceC21124217en;
import X.InterfaceC21132617g9;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.platform.aio.channel.RpcException;
import com.bytedance.platform.aio.channel.js.model.BytesContentType;
import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.revenue.platform.api.core.rx.DisposableKt;
import com.google.gson.JsonObject;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Function;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class AObjectS2S2500000_43 implements Function1 {
    public final int $t;
    public Object l2;
    public Object l3;
    public Object l4;
    public Object l5;
    public Object l6;
    public String s0;
    public String s1;

    @Override // kotlin.jvm.functions.Function1
    public final Object invoke(Object obj) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj);
            case 1:
                return invoke$1(this, obj);
            default:
                return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:9:0x003d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object invoke$1(Y.AObjectS2S2500000_43 r8, java.lang.Object r9) {
        /*
            java.lang.Object r0 = r8.l2
            X.17ej r0 = (X.AbstractC21123817ej) r0
            java.lang.String r7 = r8.s0
            java.lang.Object r4 = r8.l3
            java.util.Set r4 = (java.util.Set) r4
            java.lang.String r3 = r8.s1
            java.lang.Object r2 = r8.l4
            java.lang.Object r5 = r8.l5
            io.reactivex.disposables.CompositeDisposable r5 = (io.reactivex.disposables.CompositeDisposable) r5
            java.lang.Object r6 = r8.l6
            io.reactivex.ObservableEmitter r6 = (io.reactivex.ObservableEmitter) r6
            X.17en r9 = (X.InterfaceC21124217en) r9
            java.util.List<java.lang.String> r0 = r0.d
            java.util.ArrayList r0 = (java.util.ArrayList) r0
            boolean r0 = r0.contains(r7)
            if (r0 != 0) goto L3d
            X.17eT r1 = X.InterfaceC21122117eS.LJJLJ
            com.bytedance.android.live.revenue.platform.container.api.CenterServiceType r0 = com.bytedance.android.live.revenue.platform.container.api.CenterServiceType.PRE_CENTER_SERVICE
            r1.getClass()
            java.util.Set r0 = X.C21122217eT.LIZ(r0)
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r0)
            if (r0 != 0) goto L3d
            com.bytedance.platform.aio.channel.RpcException r0 = X.C21129117fa.LIZLLL(r7)
            r6.onError(r0)
        L3a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L3d:
            X.17el r0 = r9.LIZIZ(r2, r7, r3)
            io.reactivex.Observable<R> r4 = r0.LIZ
            Y.AObjectS331S0100000_42 r1 = new Y.AObjectS331S0100000_42
            r0 = 18
            r1.<init>(r6, r0)
            Y.AConsumerS129S0100000_42 r3 = new Y.AConsumerS129S0100000_42
            r0 = 121(0x79, float:1.7E-43)
            r3.<init>(r1, r0)
            Y.AObjectS331S0100000_42 r2 = new Y.AObjectS331S0100000_42
            r0 = 19
            r2.<init>(r6, r0)
            Y.AConsumerS129S0100000_42 r1 = new Y.AConsumerS129S0100000_42
            r0 = 122(0x7a, float:1.71E-43)
            r1.<init>(r2, r0)
            io.reactivex.disposables.Disposable r0 = r4.subscribe(r3, r1)
            com.bytedance.revenue.platform.api.core.rx.DisposableKt.bind(r0, r5)
            goto L3a
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AObjectS2S2500000_43.invoke$1(Y.AObjectS2S2500000_43, java.lang.Object):java.lang.Object");
    }

    public static final Object invoke$0(AObjectS2S2500000_43 aObjectS2S2500000_43, Object obj) {
        final C21132317g6 c21132317g6 = (C21132317g6) aObjectS2S2500000_43.l2;
        final BytesContentType bytesContentType = (BytesContentType) aObjectS2S2500000_43.l3;
        final InterfaceC21132617g9 interfaceC21132617g9 = (InterfaceC21132617g9) aObjectS2S2500000_43.l4;
        InterfaceC21124217en interfaceC21124217en = (InterfaceC21124217en) aObjectS2S2500000_43.l5;
        final String str = aObjectS2S2500000_43.s0;
        final String str2 = aObjectS2S2500000_43.s1;
        CompositeDisposable compositeDisposable = (CompositeDisposable) aObjectS2S2500000_43.l6;
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.google.gson.JsonObject");
        Pair<View, String> pairInvoke = c21132317g6.LIZLLL.invoke();
        final View first = pairInvoke.getFirst();
        final String second = pairInvoke.getSecond();
        AioCallContext aioCallContext = c21132317g6.LIZJ;
        Intrinsics.checkNotNull(aioCallContext, "null cannot be cast to non-null type com.bytedance.platform.aio.context.MutableAioCallContext");
        C21093317Zo c21093317Zo = C21093317Zo.LIZ;
        c21093317Zo.getClass();
        ((C1634510sWk) aioCallContext).LIZ((AioCallContext.Key) C21093317Zo.LJ.getValue(c21093317Zo, C21093317Zo.LIZIZ[2]), bytesContentType);
        DisposableKt.bind(interfaceC21124217en.LIZIZ(new C21130617fp((JsonObject) obj, first, second, interfaceC21132617g9.getChannelId(), c21132317g6.LIZJ), str, str2).LIZ.flatMap(new Function() { // from class: X.17fz
            @Override // io.reactivex.functions.Function
            public final Object apply(Object it) {
                C21132317g6 c21132317g62 = c21132317g6;
                BytesContentType bytesContentType2 = bytesContentType;
                Intrinsics.checkNotNullParameter(it, "it");
                c21132317g62.getClass();
                C658270Pl8.LIZ(InterfaceC1638250scm.class);
                Single singleJust = Single.just(c21132317g62.LIZIZ.LIZIZ(it, bytesContentType2));
                Intrinsics.checkNotNullExpressionValue(singleJust, "just(t)");
                return singleJust.toObservable();
            }
        }).doOnComplete(new AActionS602S0100000_43(interfaceC21132617g9, 53)).subscribe(new AConsumerS130S0100000_43((Object) new AObjectS23S2100000_43(interfaceC21132617g9, str, str2, 4), 904), new AConsumerS130S0100000_43((Object) new Function1() { // from class: X.17g0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                String str3 = str;
                String str4 = str2;
                InterfaceC21132617g9 interfaceC21132617g92 = interfaceC21132617g9;
                BytesContentType bytesContentType2 = bytesContentType;
                C21132317g6 c21132317g62 = c21132317g6;
                View view = first;
                String str5 = second;
                Throwable th = (Throwable) obj2;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("write err ");
                sb.append(str3);
                sb.append(", methodId: ");
                sb.append(str4);
                sb.append("  ");
                sb.append(th);
                C21223317um.LIZJ(4, "RevenueJsMethodServer", StringBuilderCache.release(sb), null);
                if (th instanceof RpcException) {
                    RpcException rpcException = (RpcException) th;
                    interfaceC21132617g92.LJ(rpcException.getRpcCategory(), rpcException.getRpcMessage(), rpcException.getRpcExtra(), bytesContentType2);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("unknown error, message: ");
                    sb2.append(th.getMessage());
                    interfaceC21132617g92.LJ("internal_error", StringBuilderCache.release(sb2), c21132317g62.LIZIZ.LIZ(th), bytesContentType2);
                    String channelId = interfaceC21132617g92.getChannelId();
                    Intrinsics.checkNotNull(th);
                    C21132017g3.LIZJ(view, str5, channelId, str3, str4, th, "android", "lynx");
                }
                interfaceC21132617g92.close();
                return Unit.INSTANCE;
            }
        }, 905)), compositeDisposable);
        return Unit.INSTANCE;
    }

    public AObjectS2S2500000_43(Object obj, String str, Object obj2, String str2, Object obj3, Object obj4, Object obj5, int i) {
        this.$t = i;
        this.l2 = obj;
        this.s0 = str;
        this.l3 = obj2;
        this.s1 = str2;
        this.l4 = obj3;
        this.l5 = obj4;
        this.l6 = obj5;
    }
}
