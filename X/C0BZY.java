package X;

import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.profile.api.service.ILiveProfileProxyService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.IRoomContextService;
import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZY, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BZY {
    public static InterfaceC1591810rPs LIZ() {
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomDataContext(null, 0L);
    }

    public static final ILiveProfileProxyService LIZJ() {
        IService iServiceLJIIJ = ServiceManager.LJIIJ(ILiveProfileProxyService.class);
        Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
        return (ILiveProfileProxyService) iServiceLJIIJ;
    }

    public static InterfaceC956770atc LIZIZ(DataCenter dataCenter, int i) {
        if ((i & 1) != 0) {
            dataCenter = null;
        }
        return ((IRoomContextService) ServiceManager.LJIIJ(IRoomContextService.class)).getRoomProfileService(dataCenter, 0L);
    }
}
