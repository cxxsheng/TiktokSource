package com.bytedance.android.live.liveinteract.revenue.starwish;

import X.C0AT1;
import X.C12M5;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import Y.AConsumerS93S0100000_5;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.revenue.starwish.net.GetStarWishSettingResponse;
import com.bytedance.android.live.liveinteract.revenue.starwish.net.StarWishApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import io.reactivex.Observable;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS357S0000000_5;

/* loaded from: classes51.dex */
public final class StarWishOutService implements C0AT1 {
    public static final StarWishOutService LIZ = new StarWishOutService();

    public final void LIZ() {
        long id;
        IRoom value;
        InterfaceC1162204Zt<IRoom> room = C309360Bxj.LJIIJ().getRoom();
        if (room != null && (value = room.getValue()) != null) {
            id = value.getId();
        } else {
            id = 0;
        }
        Observable<C12M5<GetStarWishSettingResponse>> starWishSettings = ((StarWishApi) LiveClient.get().getService(StarWishApi.class)).getStarWishSettings(id);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        starWishSettings.compose(new C945080aal()).subscribe(new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(25), 8), new AConsumerS93S0100000_5((Function1) AFLambdaS357S0000000_5.get$arr$(26), 8));
    }
}
