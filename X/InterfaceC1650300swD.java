package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Single;
import java.util.List;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.AssetService")
/* renamed from: X.0swD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1650300swD extends AioContainerService {
    @BindsRpc(rpcName = "RequireAssets")
    Single<C1650540swb> requireAssets(@RpcParam(paramName = "asset_ids") List<Long> list);
}
