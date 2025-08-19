package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;
import java.util.List;
import java.util.Map;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.GiftDialogService")
/* renamed from: X.0syG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1651570syG extends AioContainerService {
    @BindsRpc(rpcName = "DismissGiftDialog")
    void dismissGiftDialog(@RpcParam(paramName = "source") String str);

    @BindsRpc(rpcName = "locateGiftByConfig")
    void locateGiftById(@RpcParam(paramName = "gift_id") long j);

    @BindsRpc(rpcName = "ObserveClientAIInfoById")
    Observable<C1651590syI> observeClientAIInfoById(@RpcParam(paramName = "gift_id") long j);

    @BindsRpc(rpcName = "ObserveCurrentSelectStatus")
    Observable<C1651650syO> observeCurrentSelectStatus();

    @BindsRpc(rpcName = "ObserveSearchVisible")
    Observable<C1651630syM> observeSearchVisible();

    @BindsRpc(rpcName = "ObserveSelectedGift")
    Observable<C1651620syL> observeSelectedGift();

    @BindsRpc(rpcName = "ObserveSelectedInfo")
    Observable<C1651120sxX> observeSelectedInfo(@RpcParam(paramName = "extra_pb_definition") String str, @RpcParam(paramName = "extra_fq_name") String str2);

    @BindsRpc(rpcName = "ObserveSelectedPage")
    Observable<C1651580syH> observeSelectedPageInfo(@RpcParam(paramName = "extra_pb_definition") String str, @RpcParam(paramName = "extra_fq_name") String str2);

    @BindsRpc(rpcName = "ObserveSmallGiftCombo")
    Observable<C1651610syK> observeSmallGiftCombo();

    @BindsRpc(rpcName = "ObserveTopViewVisible")
    Observable<C1651640syN> observeTopViewVisible();

    @BindsRpc(rpcName = "RequirePanelGiftList")
    C1651600syJ requirePanelGiftList(@RpcParam(paramName = "gift_ids") List<Long> list);

    @BindsRpc(rpcName = "SendGiftSpeedLog")
    void sendGiftSpeedLog(@RpcParam(paramName = "params") Map<String, Double> map);

    @BindsRpc(rpcName = "SendLog")
    void sendLog(@RpcParam(paramName = "log_params") List<C0CYW> list);
}
