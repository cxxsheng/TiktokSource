package X;

import android.content.Context;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.LinkPlayerInfo;
import com.bytedance.android.live.multilink.ktv.SongUniqueInfo;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.ktvimpl.base.KtvContext;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdk.user.IMiddlewareUserCenter;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.util.KotlinTypeUtilsKt;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BcW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C296210BcW implements C0PV5 {
    public final KtvContext LIZIZ;
    public final InterfaceC1591810rPs LIZJ;
    public final DataCenter LIZLLL;
    public final InterfaceC639450Ovs LJ;
    public final C296180BcT LJFF;
    public final String LJI;
    public final C269970AbI LJII;
    public final C311010C0y LJIIIIZZ;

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
        return ((C296180BcT) getRoomEntity()).LIZ();
    }

    @Override // X.C0PV5
    public final boolean isAnchor() {
        return ((C296180BcT) getRoomEntity()).isAnchor();
    }

    @Override // X.C0PV5
    public final String currentUidString() {
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        String currentUserIdStr;
        String str = this.LJI;
        if (str == null) {
            IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
            if (iMiddlewareUserService == null || (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) == null || (currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr()) == null) {
                return "";
            }
            return currentUserIdStr;
        }
        return str;
    }

    /* JADX WARN: Type inference failed for: r1v4, types: [X.0AbI] */
    /* JADX WARN: Type inference failed for: r2v0, types: [X.0C0y] */
    public C296210BcW(KtvContext ktvContext, InterfaceC1591810rPs roomContext, DataCenter dataCenter, InterfaceC639450Ovs interfaceC639450Ovs) {
        String currentUserIdStr;
        IMiddlewareUserCenter iMiddlewareUserCenterUser;
        Intrinsics.checkNotNullParameter(ktvContext, "ktvContext");
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        this.LIZIZ = ktvContext;
        this.LIZJ = roomContext;
        this.LIZLLL = dataCenter;
        this.LJ = interfaceC639450Ovs;
        this.LJFF = new C296180BcT(ktvContext, roomContext, interfaceC639450Ovs);
        IMiddlewareUserService iMiddlewareUserService = (IMiddlewareUserService) ServiceManager.getService(IMiddlewareUserService.class);
        if (iMiddlewareUserService != null && (iMiddlewareUserCenterUser = iMiddlewareUserService.user()) != null) {
            currentUserIdStr = iMiddlewareUserCenterUser.getCurrentUserIdStr();
        } else {
            currentUserIdStr = null;
        }
        this.LJI = currentUserIdStr;
        this.LJII = new C0PV6() { // from class: X.0AbI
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
        final IRoom value = room != null ? room.getValue() : null;
        this.LJIIIIZZ = new InterfaceC650460PWn(value) { // from class: X.0C0y
            public final IRoom LIZ;
            public List<LinkPlayerInfo> LIZIZ;

            @Override // X.InterfaceC650460PWn
            public final List<LinkPlayerInfo> getOnlineUserList() {
                List mutableList;
                List<ILinkPlayerInfoBridge> onlineUserList;
                C0CF1.LLLIIIIL.getClass();
                C0CF1 c0cf1LIZ = C0CC3.LIZ();
                if (c0cf1LIZ != null && (onlineUserList = c0cf1LIZ.getOnlineUserList()) != null) {
                    mutableList = CollectionsKt___CollectionsKt.toMutableList((Collection) onlineUserList);
                } else {
                    mutableList = null;
                }
                List<LinkPlayerInfo> listCastMutableElementType = KotlinTypeUtilsKt.castMutableElementType(mutableList);
                this.LIZIZ = listCastMutableElementType;
                return listCastMutableElementType;
            }

            @Override // X.InterfaceC650460PWn
            public final boolean isAudienceLinkEngineOn() {
                C0CF1.LLLIIIIL.getClass();
                C0CF1 c0cf1LIZ = C0CC3.LIZ();
                if (c0cf1LIZ != null && c0cf1LIZ.isEngineOn()) {
                    return true;
                }
                return false;
            }

            {
                this.LIZ = value;
            }
        };
    }
}
