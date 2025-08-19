package X;

import com.bytedance.android.livesdk.message.model.IPetEffectInfo;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;
import java.util.List;

@BindsService(serviceFullName = "webcast.revenue.biz.live_pet.LivePetService")
/* renamed from: X.17Og, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21063917Og extends AioContainerService {
    @BindsRpc(rpcName = "ObserveGiftEffectEvent")
    Observable<C779040UaR> observeGiftEffectEvent(@RpcParam(paramName = "gift_ids") List<Long> list);

    @BindsRpc(rpcName = "ObserveGiftTrayEvent")
    Observable<C21061417Nh> observeGiftTrayEvent(@RpcParam(paramName = "gift_ids") List<Long> list);

    @BindsRpc(rpcName = "ObserveLinkRegion")
    Observable<C1920670zyI> observeLinkRegion();

    @BindsRpc(rpcName = "ObservePetEffectInfo")
    Observable<IPetEffectInfo> observePetEffectInfo();

    @BindsRpc(rpcName = "ObservePetRegion")
    Observable<C21064217Oj> observePetRegion();

    @BindsRpc(rpcName = "UnloadPet")
    void unloadPet();
}
