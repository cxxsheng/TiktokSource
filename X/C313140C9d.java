package X;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.manager.MultiLinkAdminManager;
import com.bytedance.android.live.liveinteract.manager.MultiLinkGuestManager;
import com.bytedance.android.live.liveinteract.multianchor.model.ILinkMicMessage;
import com.bytedance.android.live.livelink.api.ILiveLinkService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.link.model.bridge.ILinkMicMessageBridge;
import com.bytedance.android.livesdk.link.model.bridge.ILinkerMessageBridge;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C9d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313140C9d implements C0C8G, InterfaceC268520AXn {
    public final InterfaceC313400CAd a;
    public final C316200CKx b;
    public MultiLinkAdminManager c;
    public MultiLinkGuestManager d;
    public final InterfaceC299080Bh9 e;
    public C0PCD f;

    @Override // X.C0C8G
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public /* bridge */ /* synthetic */ void onPause() {
        C268550AXq.LIZJ(this);
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_START)
    public /* bridge */ /* synthetic */ void onStart() {
        C268550AXq.LJ(this);
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public /* bridge */ /* synthetic */ void onStop() {
        C268550AXq.LJFF(this);
    }

    @Override // X.C0C8G
    public final void release() {
    }

    @Override // X.C0C8G
    public final InterfaceC299080Bh9 DD() {
        return this.e;
    }

    @Override // X.C0C8G
    public final InterfaceC313180C9h Gh() {
        return this.d;
    }

    @Override // X.C0C8G
    public final InterfaceC312040C4x Gh1() {
        return this.f;
    }

    @Override // X.C0C8G
    public final C0CBI LJLJLJ() {
        return this.b;
    }

    @Override // X.C0C8G
    public final InterfaceC313400CAd mw() {
        return this.a;
    }

    @Override // X.C0C8G
    public final InterfaceC313210C9k r1() {
        return this.c;
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    public final void onCreate() {
        C268550AXq.LIZ(this);
        C316200CKx c316200CKx = this.b;
        c316200CKx.getClass();
        c316200CKx.f = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).createLinkRoomRtcManager(c316200CKx.b);
        C316200CKx c316200CKx2 = this.b;
        c316200CKx2.a.LJIJJ(c316200CKx2.F, true);
        c316200CKx2.a.LJIILLIIL(c316200CKx2.E, true);
        C0PCD c0pcd = this.f;
        if (c0pcd != null) {
            c0pcd.LIZLLL();
        }
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    public final void onResume() {
        C268570AXs.LIZLLL(this);
        if (C313340C9x.LIZ.getValue().booleanValue() && C295710Bbi.LIZ.getValue().LIZ && this.f == null && LinkPanelUtilKt.LJIILIIL(null)) {
            C0PCD c0pcd = new C0PCD(new C313130C9c(this));
            this.f = c0pcd;
            c0pcd.LIZLLL();
        }
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    public final void onDestroy() {
        InterfaceC313400CAd interfaceC313400CAd;
        C268550AXq.LIZIZ(this);
        C0C9Z c0c9zLIZ = C0C92.LIZ();
        if (c0c9zLIZ != null && c0c9zLIZ.isAnchor() && (interfaceC313400CAd = this.a) != null) {
            interfaceC313400CAd.LJ(new C0CLC() { // from class: X.0C9M
                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZ() {
                    return C313020C8r.LJIIJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZIZ() {
                    return C313020C8r.LIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJFF(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LIZLLL(ILinkMicMessage iLinkMicMessage) {
                    return C313020C8r.LIZLLL(iLinkMicMessage);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJ(ILinkMicMessageBridge iLinkMicMessageBridge) {
                    return C313020C8r.LJII(iLinkMicMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJFF(ILinkerMessageBridge iLinkerMessageBridge) {
                    return C313020C8r.LJIIL(iLinkerMessageBridge);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJI() {
                    return C313020C8r.LIZIZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJII() {
                    return C313020C8r.LJ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIIZZ(int i, int i2, long j, String str, String str2) {
                    return C313020C8r.LJIIIZ(str, str2);
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIIZ() {
                    return C313020C8r.LJIIJJI();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIJJI() {
                    return C313020C8r.LJIIIIZZ();
                }

                @Override // X.C0CLC
                public final /* synthetic */ Pair LJIIL() {
                    return C313020C8r.LIZJ();
                }

                @Override // X.C0CLC
                public final Pair<Boolean, String> LJIIJ() {
                    this.LIZ.getClass();
                    if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getControlServiceExternal().LJIJI()) {
                        return new Pair<>(Boolean.TRUE, "is in PK mode");
                    }
                    return new Pair<>(Boolean.FALSE, "check whether in float window");
                }
            });
        }
        C0PCD c0pcd = this.f;
        if (c0pcd != null) {
            c0pcd.LIZJ();
        }
        this.f = null;
        MultiLinkAdminManager multiLinkAdminManager = this.c;
        if (multiLinkAdminManager != null) {
            multiLinkAdminManager.f5911m.clear();
            IMessageManager iMessageManager = multiLinkAdminManager.n;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(multiLinkAdminManager);
            }
        }
        this.c = null;
        MultiLinkGuestManager multiLinkGuestManager = this.d;
        if (multiLinkGuestManager != null) {
            ((ArrayList) multiLinkGuestManager.o).clear();
            ((ArrayList) multiLinkGuestManager.f5912m).clear();
            IMessageManager iMessageManager2 = multiLinkGuestManager.q;
            if (iMessageManager2 != null) {
                iMessageManager2.removeMessageListener(multiLinkGuestManager);
            }
        }
        this.d = null;
        this.b.i.clear();
        InterfaceC313450CAi interfaceC313450CAi = this.b.f;
        if (interfaceC313450CAi != null) {
            interfaceC313450CAi.clearListener();
        }
        this.e.detach();
    }

    public C313140C9d(Context context) {
        boolean zIsAnchor;
        IRoom mRoom;
        Intrinsics.checkNotNullParameter(context, "context");
        ILiveLinkService iLiveLinkService = (ILiveLinkService) ServiceManager.LJIIJ(ILiveLinkService.class);
        C0C9Z c0c9zLIZ = C0C92.LIZ();
        if (c0c9zLIZ != null) {
            zIsAnchor = c0c9zLIZ.isAnchor();
        } else {
            zIsAnchor = false;
        }
        InterfaceC313400CAd interfaceC313400CAdCreateMultiLinkService = iLiveLinkService.createMultiLinkService(context, zIsAnchor);
        this.a = interfaceC313400CAdCreateMultiLinkService;
        ILiveLinkService iLiveLinkService2 = (ILiveLinkService) ServiceManager.LJIIJ(ILiveLinkService.class);
        C0C9Z c0c9zLIZ2 = C0C92.LIZ();
        InterfaceC299080Bh9 interfaceC299080Bh9CreateGuestLinkService = iLiveLinkService2.createGuestLinkService(context, c0c9zLIZ2 != null ? c0c9zLIZ2.isAnchor() : false);
        this.e = interfaceC299080Bh9CreateGuestLinkService;
        interfaceC313400CAdCreateMultiLinkService.LIZIZ();
        interfaceC299080Bh9CreateGuestLinkService.LIZIZ();
        C0C9Z c0c9zLIZ3 = C0C92.LIZ();
        if (c0c9zLIZ3 != null && (mRoom = c0c9zLIZ3.getMRoom()) != null) {
            long id = mRoom.getId();
            String ownerUserIdString = mRoom.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
            interfaceC313400CAdCreateMultiLinkService.LJJ(id, ownerUserIdString, null);
            long id2 = mRoom.getId();
            String ownerUserIdString2 = mRoom.getOwnerUserIdString();
            Intrinsics.checkNotNullExpressionValue(ownerUserIdString2, "getOwnerUserIdString(...)");
            interfaceC299080Bh9CreateGuestLinkService.LJIILJJIL(id2, ownerUserIdString2);
        }
        C316200CKx c316200CKx = new C316200CKx(interfaceC313400CAdCreateMultiLinkService);
        this.b = c316200CKx;
        this.c = new MultiLinkAdminManager(c316200CKx);
        this.d = new MultiLinkGuestManager(c316200CKx);
        if (C295700Bbh.LIZIZ()) {
            this.f = new C0PCD(new C313130C9c(this));
        }
    }
}
