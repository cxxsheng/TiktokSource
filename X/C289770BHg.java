package X;

import Y.AConsumerS94S0100000_6;
import Y.AFunctionS440S0100000_6;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdk.commerce.LiveCommerceApi;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C289770BHg extends AbstractC2284641ENv<Object> {
    public int v;
    public long w;
    public final MutableLiveData<Integer> x = new MutableLiveData<>();
    public final C289860BHp<Long> y = new C289860BHp<>("live_commerce_banner_last_close_id", -1L);

    @Override // X.InterfaceC19895912mA
    public final Observable bG0(boolean z, Long l) {
        if (z) {
            this.v = 0;
        }
        C1713006gX.LIZLLL().getClass();
        Observable<R> map = ((LiveCommerceApi) LiveClient.get().getService(LiveCommerceApi.class)).fetchLiveCommerce("https://hotsoon.snssdk.com/hotsoon/commerce/live/promotions/", this.w, this.v, 10, "live").doOnNext(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 558), 326)).map(new AFunctionS440S0100000_6(new ALambdaS77S0110000_6(z, this, 21), 30));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }
}
