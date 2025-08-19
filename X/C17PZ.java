package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;
import io.reactivex.Observable;

@BindsService(serviceFullName = "webcast.game.biz.teamPlay.TeamPlayService")
/* renamed from: X.17PZ, reason: invalid class name */
/* loaded from: classes39.dex */
public interface C17PZ extends AioContainerService, C07VH {
    @BindsRpc(rpcName = "ObserveTeamPlayInfo")
    Observable<C17VI> observeTeamPlayInfo();
}
