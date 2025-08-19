package X;

import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.interactivity.virtualinteract.api.VirtualInteractRetrofitApi;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.CallContext;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS505S0200000_32;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mvh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1419340mvh extends BaseStatefulMethod<C1419350mvi, C2030807qh> {
    public Disposable a;

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void onTerminate() {
        Disposable disposable = this.a;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(C1419350mvi c1419350mvi, CallContext context) {
        String string;
        Observable<C941030aUE<C261770A7o>> observableSubscribeOn;
        Observable<C941030aUE<C261770A7o>> observableObserveOn;
        C1419350mvi params = c1419350mvi;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        VirtualInteractRetrofitApi virtualInteractRetrofitApi = (VirtualInteractRetrofitApi) LiveClient.get().getService(VirtualInteractRetrofitApi.class);
        Disposable disposableSubscribe = null;
        if (virtualInteractRetrofitApi != null) {
            Pair[] pairArr = new Pair[3];
            Long lLIZJ = params.LIZJ();
            if (lLIZJ != null) {
                string = lLIZJ.toString();
            } else {
                string = null;
            }
            pairArr[0] = TuplesKt.to("room_id", string);
            pairArr[1] = TuplesKt.to("game_type", params.LIZIZ());
            pairArr[2] = TuplesKt.to("command_type", params.LIZ());
            Observable<C941030aUE<C261770A7o>> observableSendInteractionCommand = virtualInteractRetrofitApi.sendInteractionCommand(new HashMap<>(MapsKt__MapsKt.mapOf(pairArr)));
            if (observableSendInteractionCommand != null && (observableSubscribeOn = observableSendInteractionCommand.subscribeOn(Schedulers.io())) != null && (observableObserveOn = observableSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
                disposableSubscribe = observableObserveOn.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS505S0200000_32(this, params, 244), 518), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this, 1148), 518));
            }
        }
        this.a = disposableSubscribe;
    }
}
