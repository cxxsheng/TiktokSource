package X;

import android.content.Context;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BcY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296230BcY implements C0PV5 {
    public final KtvContext LIZIZ;
    public final InterfaceC1591810rPs LIZJ;
    public final DataCenter LIZLLL;
    public final InterfaceC639450Ovs LJ;
    public final C296190BcU LJFF;
    public final String LJI;
    public final C269980AbJ LJII;
    public final C296240BcZ LJIIIIZZ;

    @Override // X.C0PV5
    public final Context currentContext() {
        return null;
    }

    @Override // X.C0PV5
    public final boolean isInFeed() {
        return false;
    }

    @Override // X.C0PV5
    public final DataCenter getDataCenter() {
        return this.LIZLLL;
    }

    @Override // X.C0PV5
    public final InterfaceC650460PWn getLinkEntity() {
        return this.LJIIIIZZ;
    }

    @Override // X.C0PV5
    public final C0PV6 getMusicEntity() {
        return this.LJII;
    }

    @Override // X.C0PV5
    public final InterfaceC650010PUu getRoomEntity() {
        return this.LJFF;
    }

    @Override // X.C0PV5
    public final boolean currentUserIsSinger() {
        return this.LIZIZ.Fl1();
    }

    @Override // X.C0PV5
    public final String getOwerUid() {
        return ((C296190BcU) getRoomEntity()).LIZ();
    }

    @Override // X.C0PV5
    public final boolean isAnchor() {
        return ((C296190BcU) getRoomEntity()).isAnchor();
    }

    @Override // X.C0PV5
    public final String currentUidString() {
        IMiddlewareUserService iMiddlewareUserService;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr = this.LJI;
        if (currentUserIdStr != null || ((iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class)) != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null)) {
            return currentUserIdStr;
        }
        return "";
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.0AbJ] */
    public C296230BcY(KtvContext ktvContext, InterfaceC1591810rPs roomContext, DataCenter dataCenter, InterfaceC639450Ovs interfaceC639450Ovs) {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LIZIZ = ktvContext;
        this.LIZJ = roomContext;
        this.LIZLLL = dataCenter;
        this.LJ = interfaceC639450Ovs;
        this.LJFF = new C296190BcU(ktvContext, roomContext, interfaceC639450Ovs);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        this.LJI = (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) ? null : currentUserIdStr;
        this.LJII = new C0PV6() { // from class: X.0AbJ
            @Override // X.C0PV6
            public final MusicPanel LIZ() {
                int i = C648950PQs.g;
                C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
                if (c648950PQsLIZ != null) {
                    return c648950PQsLIZ.cl1();
                }
                return null;
            }

            @Override // X.C0PV6
            public final List<SongUniqueInfo> LIZIZ() {
                int i = C648950PQs.g;
                C648950PQs c648950PQsLIZ = C269920AbD.LIZ();
                if (c648950PQsLIZ != null) {
                    return c648950PQsLIZ.hl1();
                }
                return null;
            }
        };
        InterfaceC1162204Zt<IRoom> room = roomContext.getRoom();
        this.LJIIIIZZ = new C296240BcZ(room != null ? room.getValue() : null);
    }
}
