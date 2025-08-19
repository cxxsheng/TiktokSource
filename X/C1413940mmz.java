package X;

import Y.AConsumerS117S0100000_30;
import Y.AFunctionS479S0100000_48;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsConnectState;
import com.ss.ugc.live.sdk.platform.network.ws.base.LiveWsMessage;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import org.json.JSONObject;

/* renamed from: X.0mmz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1413940mmz implements InterfaceC2257021DFp {
    public final /* synthetic */ C2257311DGs LIZ;

    @Override // X.InterfaceC2257021DFp
    public void onReceiveConnectEvent(LiveWsConnectState liveWsConnectState, JSONObject jSONObject) {
    }

    public C1413940mmz(C2257311DGs c2257311DGs) {
        this.LIZ = c2257311DGs;
    }

    @Override // X.InterfaceC2257021DFp
    public final void LIZ(LiveWsMessage liveWsMessage) {
        Single.just(liveWsMessage).map(new AFunctionS479S0100000_48(this, 35)).subscribeOn(Schedulers.single()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS117S0100000_30(this, 572), new Consumer<Throwable>() { // from class: X.0mmy
            @Override // io.reactivex.functions.Consumer
            public final void accept(Throwable th) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("receive host message error: ");
                sb.append(th.getMessage());
                C2257081DFv.LIZ(StringBuilderCache.release(sb));
            }
        });
    }
}
