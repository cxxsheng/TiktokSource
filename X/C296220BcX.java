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
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296220BcX implements C0PV5 {
    public final KtvContext LIZIZ;
    public final InterfaceC1591810rPs LIZJ;
    public final DataCenter LIZLLL;
    public Context LJ;
    public final C296200BcV LJFF;
    public final C296240BcZ LJI;
    public final C269960AbH LJII;

    @Override // X.C0PV5
    public final boolean isInFeed() {
        return false;
    }

    @Override // X.C0PV5
    public final Context currentContext() {
        return this.LJ;
    }

    @Override // X.C0PV5
    public final DataCenter getDataCenter() {
        return this.LIZLLL;
    }

    @Override // X.C0PV5
    public final InterfaceC650460PWn getLinkEntity() {
        return this.LJI;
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
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null && (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) != null) {
            return currentUserIdStr;
        }
        return "";
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0BcV] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0AbH] */
    public C296220BcX(KtvContext ktvContext, InterfaceC1591810rPs roomContext, DataCenter roomDataCenter) {
        IRoom value;
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        Intrinsics.checkNotNullParameter(roomDataCenter, "roomDataCenter");
        this.LIZIZ = ktvContext;
        this.LIZJ = roomContext;
        this.LIZLLL = roomDataCenter;
        this.LJFF = new C296190BcU(ktvContext, roomContext) { // from class: X.0BcV
        };
        InterfaceC1162204Zt<IRoom> room = roomContext.getRoom();
        if (room != null) {
            value = room.getValue();
        } else {
            value = null;
        }
        this.LJI = new C296240BcZ(value);
        this.LJII = new C0PV6() { // from class: X.0AbH
            @Override // X.C0PV6
            public final List<SongUniqueInfo> LIZIZ() {
                int i = C648360POl.g;
                C648360POl c648360POlLIZ = C269790Ab0.LIZ();
                if (c648360POlLIZ != null) {
                    return c648360POlLIZ.hl1();
                }
                return null;
            }

            @Override // X.C0PV6
            public final MusicPanel LIZ() {
                C307620Buv.f.getClass();
                if (C269530Aaa.LIZLLL()) {
                    C307620Buv c307620BuvLIZIZ = C269530Aaa.LIZIZ();
                    if (c307620BuvLIZIZ != null) {
                        return (MusicPanel) CollectionsKt___CollectionsKt.firstOrNull((List) c307620BuvLIZIZ.Zk1());
                    }
                    return null;
                }
                int i = C648360POl.g;
                C648360POl c648360POlLIZ = C269790Ab0.LIZ();
                if (c648360POlLIZ != null) {
                    return c648360POlLIZ.cl1();
                }
                return null;
            }
        };
    }
}
