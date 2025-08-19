package X;

import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import java.util.Map;

@BindsService(serviceFullName = "webcast.revenue.biz.revlink.LoadLinkerService")
/* renamed from: X.16xx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20988216xx extends AioContainerService {
    @BindsRpc(rpcName = "LoadLinker")
    void loadLinker(@RpcParam(paramName = Scene.SCENE_SERVICE) long j, @RpcParam(paramName = "channel_id") long j2, @RpcParam(paramName = "is_starter") boolean z, @RpcParam(paramName = "log_info") C20895616j1 c20895616j1);

    @BindsRpc(rpcName = "UnloadLinker")
    void unloadLinker(@RpcParam(paramName = Scene.SCENE_SERVICE) long j, @RpcParam(paramName = "source") String str);

    @BindsRpc(rpcName = "UpdateLinkInfo")
    void updateLinkInfo(@RpcParam(paramName = "log_map") Map<String, String> map, @RpcParam(paramName = "channel_id") long j, @RpcParam(paramName = "battle_params") Map<String, String> map2);
}
