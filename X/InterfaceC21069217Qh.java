package X;

import com.bytedance.platform.aio.context.AioCallContext;
import com.bytedance.scene.Scene;
import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import com.bytedance.tools.kcp.aio.runtime.RouterMethod;
import com.bytedance.tools.kcp.aio.runtime.RpcParam;
import io.reactivex.Single;

@BindsService(serviceFullName = "webcast.revenue.biz.rank.RankRouter")
/* renamed from: X.17Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public interface InterfaceC21069217Qh extends AioContainerService {
    @BindsRpc(rpcName = "OpenAudienceListOpt")
    @RouterMethod(fallbackUrl = "sslocal://webcast_redirect?entry=webcast_revenue_rank_list_lynx__audience_list_rl3", type = 2)
    Single<C17MJ> openAudienceListOpt(AioCallContext aioCallContext, @RpcParam(paramName = "enableStraigtOut") boolean z, @RpcParam(paramName = "enableSkeleton") boolean z2, @RpcParam(paramName = "audienceListOptEnable") boolean z3, @RpcParam(paramName = "source") String str, @RpcParam(paramName = "is_openlive_lite") boolean z4, @RpcParam(paramName = Scene.SCENE_SERVICE) String str2, @RpcParam(paramName = "audienceCount") int i, @RpcParam(paramName = "sec_anchor_id") String str3, @RpcParam(paramName = "anchor_id") String str4, @RpcParam(paramName = "sec_user_id") String str5, @RpcParam(paramName = "room_id") String str6, @RpcParam(paramName = "enter_from") String str7, @RpcParam(paramName = "ktvRankTab") int i2, @RpcParam(paramName = "avatarFormat") String str8, @RpcParam(paramName = "player_rank_forbidden_code") String str9);

    @BindsRpc(rpcName = "OpenHonorRankOpt")
    @RouterMethod(fallbackUrl = "sslocal://webcast_redirect?entry=webcast_revenue_rank_list_lynx__honor_rank_opt", type = 2)
    void openHonorRankOpt(@RpcParam(paramName = "room_id") String str, @RpcParam(paramName = "honor_rank_type") long j, @RpcParam(paramName = "honor_index") long j2, @RpcParam(paramName = "is_openlive_lite") String str2, @RpcParam(paramName = "page_from") String str3);
}
