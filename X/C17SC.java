package X;

import com.bytedance.revenue.platform.api.core.rx.BehaviorObservable;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Single;

@BindsService(serviceFullName = "webcast.revenue.biz.luckyBox.LuckyBoxClientService")
/* renamed from: X.17SC, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17SC extends AioContainerService {
    @BindsRpc(rpcName = "ActivateIconFirst")
    void activateIconFirst();

    @BindsRpc(rpcName = "AdjustToTempStateWidth")
    void adjustToTempStateWidth();

    @BindsRpc(rpcName = "CreateLuckyBoxShortTouchItem")
    void createLuckyBoxShortTouchItem(@RpcParam(paramName = "lucky_box_show_touch_init_data") String str, @RpcParam(paramName = "is_show_entrance_animation") boolean z, @RpcParam(paramName = "lucky_box_ani_veiw_init_data") String str2);

    @BindsRpc(rpcName = "GetTempStateDuration")
    Single<C17SJ> getTempStateDuration(@RpcParam(paramName = "temp_status") int i);

    @BindsRpc(rpcName = "ObserveLuckyBoxShortTouchTempState")
    BehaviorObservable<C17SK> observeLuckyBoxShortTouchTempState();

    @BindsRpc(rpcName = "RemoveLuckyBoxShortTouchItem")
    void removeLuckyBoxShortTouchItem();

    @BindsRpc(rpcName = "RequestShowTempState")
    void requestShowTempState(@RpcParam(paramName = "temp_status") int i);

    @BindsRpc(rpcName = "ShowNormalState")
    void showNormalState();

    @BindsRpc(rpcName = "UpdateDiamondCountForTempState")
    void updateDiamondCountForTempState(@RpcParam(paramName = "diamond_count") long j);
}
