package X;

import com.bytedance.android.livesdk.link.model.IAutoMatchPreviewUser;
import com.bytedance.android.livesdk.link.model.IBattlePrecisionMatcher;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;

@BindsService(serviceFullName = "webcast.revenue.biz.revlink.AutoMatchService")
/* renamed from: X.16xy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC20988316xy extends AioContainerService {
    @BindsRpc(rpcName = "UpdateAutoMatchPredictWaitTime")
    void updateAutoMatchPredictWaitTime(@RpcParam(paramName = "match_type") long j, @RpcParam(paramName = "predict_wait_time") long j2, @RpcParam(paramName = "waited_time") long j3, @RpcParam(paramName = "preview_user") IAutoMatchPreviewUser iAutoMatchPreviewUser);

    @BindsRpc(rpcName = "UpdateAutoMatchState")
    void updateAutoMatchState(@RpcParam(paramName = "match_type") long j, @RpcParam(paramName = "event") int i);

    @BindsRpc(rpcName = "UpdateMatchBell")
    void updateMatchBell(@RpcParam(paramName = "match_type") long j, @RpcParam(paramName = "precision_match_id_str") String str, @RpcParam(paramName = "flex_activity_id") long j2, @RpcParam(paramName = "remain_time") long j3, @RpcParam(paramName = "source") int i, @RpcParam(paramName = "ownerAnchor") IBattlePrecisionMatcher iBattlePrecisionMatcher, @RpcParam(paramName = "oppositeAnchor") IBattlePrecisionMatcher iBattlePrecisionMatcher2);
}
