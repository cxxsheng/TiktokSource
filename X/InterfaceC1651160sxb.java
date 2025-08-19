package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Observable;
import java.util.List;

@BindsService(serviceFullName = "webcast.revenue.biz.effect.ASRManagerService")
/* renamed from: X.0sxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1651160sxb extends AioContainerService {
    @BindsRpc(rpcName = "StartASREngine")
    Observable<InterfaceC21221217uR> startASREngine(@RpcParam(paramName = "hot_words_list") List<String> list);

    @BindsRpc(rpcName = "StopASREngine")
    void stopASREngine();

    @BindsRpc(rpcName = "UpdateASRHotWords")
    void updateASRHotWords(@RpcParam(paramName = "hot_words_list") List<String> list);
}
