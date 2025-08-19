package X;

import com.bytedance.tools.kcp.aio.runtime.AioContainerService;
import com.bytedance.tools.kcp.aio.runtime.BindsRpc;
import com.bytedance.tools.kcp.aio.runtime.BindsService;

@BindsService(serviceFullName = "webcast.revenue.biz.gift.dialog.top.GiftFansClubService")
/* renamed from: X.0swh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public interface InterfaceC1650600swh extends AioContainerService {
    @BindsRpc(rpcName = "OpenJoinFansClubPage")
    void openJoinFansClubPage();
}
