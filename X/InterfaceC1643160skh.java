package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.effect.EffectTrackService")
/* renamed from: X.0skh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1643160skh extends AioContainerService {
    @BindsRpc(rpcName = "TrackPlayInfoForSlardar")
    void trackPlayInfoForSlardar(@RpcParam(paramName = "slardar_key") String str, @RpcParam(paramName = "slardar_info") String str2);
}
