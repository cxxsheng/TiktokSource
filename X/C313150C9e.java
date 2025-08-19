package X;

import android.content.Context;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.live.core.log.ALogger;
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
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import java.util.ArrayList;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C9e, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C313150C9e implements C07VH, C0C8G {
    public final InterfaceC1642330sjM a;
    public InterfaceC313400CAd b;
    public InterfaceC299080Bh9 c;
    public C316200CKx d;
    public MultiLinkAdminManager e;
    public MultiLinkGuestManager f;
    public C0PCD g;

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public /* bridge */ /* synthetic */ void onCreate() {
        C268550AXq.LIZ(this);
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public /* bridge */ /* synthetic */ void onDestroy() {
        C268550AXq.LIZIZ(this);
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public /* bridge */ /* synthetic */ void onPause() {
        C268550AXq.LIZJ(this);
    }

    @Override // X.C0C8G
    public final InterfaceC313180C9h Gh() {
        return this.f;
    }

    @Override // X.C0C8G
    public final InterfaceC312040C4x Gh1() {
        return this.g;
    }

    @Override // X.C0C8G
    public final InterfaceC313210C9k r1() {
        return this.e;
    }

    @Override // X.C0C8G
    public final InterfaceC299080Bh9 DD() {
        InterfaceC299080Bh9 interfaceC299080Bh9 = this.c;
        if (interfaceC299080Bh9 == null) {
            return null;
        }
        return interfaceC299080Bh9;
    }

    @Override // X.C0C8G
    public final C0CBI LJLJLJ() {
        C316200CKx c316200CKx = this.d;
        if (c316200CKx == null) {
            return null;
        }
        return c316200CKx;
    }

    @Override // X.C0C8G
    public final InterfaceC313400CAd mw() {
        InterfaceC313400CAd interfaceC313400CAd = this.b;
        if (interfaceC313400CAd == null) {
            return null;
        }
        return interfaceC313400CAd;
    }

    @Override // X.C0C8G, X.InterfaceC268520AXn
    public final void onResume() {
        if (C313340C9x.LIZ.getValue().booleanValue() && C295710Bbi.LIZ.getValue().LIZ && this.g == null && LinkPanelUtilKt.LJIILIIL(null)) {
            C0PCD c0pcd = new C0PCD(this);
            this.g = c0pcd;
            c0pcd.LIZLLL();
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStart: call in room[");
        sb.append(this.a.getRoom().getId());
        sb.append("], stack = ");
        sb.append(Log.getStackTraceString(new Exception("call onStart")));
        ALogger.e("MultiLinkComponentV2", StringBuilderCache.release(sb));
    }

    @Override // X.C07VH
    public final void onStop() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onStop: call in room[");
        sb.append(this.a.getRoom().getId());
        sb.append("], stack = ");
        sb.append(Log.getStackTraceString(new Exception("call onStop")));
        ALogger.e("MultiLinkComponentV2", StringBuilderCache.release(sb));
    }

    @Override // X.C0C8G
    public final void release() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("release: call in room[");
        sb.append(this.a.getRoom().getId());
        sb.append("], stack = ");
        sb.append(Log.getStackTraceString(new Exception("call release")));
        ALogger.e("MultiLinkComponentV2", StringBuilderCache.release(sb));
        C0PCD c0pcd = this.g;
        if (c0pcd != null) {
            c0pcd.LIZJ();
        }
        InterfaceC299080Bh9 interfaceC299080Bh9 = null;
        this.g = null;
        MultiLinkAdminManager multiLinkAdminManager = this.e;
        if (multiLinkAdminManager != null) {
            multiLinkAdminManager.f5911m.clear();
            IMessageManager iMessageManager = multiLinkAdminManager.n;
            if (iMessageManager != null) {
                iMessageManager.removeMessageListener(multiLinkAdminManager);
            }
        }
        this.e = null;
        MultiLinkGuestManager multiLinkGuestManager = this.f;
        if (multiLinkGuestManager != null) {
            ((ArrayList) multiLinkGuestManager.o).clear();
            ((ArrayList) multiLinkGuestManager.f5912m).clear();
            IMessageManager iMessageManager2 = multiLinkGuestManager.q;
            if (iMessageManager2 != null) {
                iMessageManager2.removeMessageListener(multiLinkGuestManager);
            }
        }
        this.f = null;
        C316200CKx c316200CKx = this.d;
        if (c316200CKx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRtcManager");
            c316200CKx = null;
        }
        c316200CKx.i.clear();
        C316200CKx c316200CKx2 = this.d;
        if (c316200CKx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRtcManager");
            c316200CKx2 = null;
        }
        InterfaceC313450CAi interfaceC313450CAi = c316200CKx2.f;
        if (interfaceC313450CAi != null) {
            interfaceC313450CAi.clearListener();
        }
        if (this.a.isAnchor()) {
            InterfaceC313400CAd interfaceC313400CAd = this.b;
            if (interfaceC313400CAd == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mLinkService");
                interfaceC313400CAd = null;
            }
            interfaceC313400CAd.LJ(new C0CLC() { // from class: X.0C9N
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
        InterfaceC299080Bh9 interfaceC299080Bh92 = this.c;
        if (interfaceC299080Bh92 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGuestLinkService");
        } else {
            interfaceC299080Bh9 = interfaceC299080Bh92;
        }
        interfaceC299080Bh9.detach();
    }

    public C313150C9e(InterfaceC1642330sjM roomDataService) {
        Intrinsics.checkNotNullParameter(roomDataService, "roomDataService");
        this.a = roomDataService;
    }

    @Override // X.C0C8G
    public final void init(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init: call in room[");
        sb.append(this.a.getRoom().getId());
        sb.append("], stack = ");
        sb.append(Log.getStackTraceString(new Exception("call init")));
        ALogger.e("MultiLinkComponentV2", StringBuilderCache.release(sb));
        InterfaceC313400CAd interfaceC313400CAdCreateMultiLinkService = ((ILiveLinkService) ServiceManager.LJIIJ(ILiveLinkService.class)).createMultiLinkService(context, this.a.isAnchor());
        this.b = interfaceC313400CAdCreateMultiLinkService;
        C316200CKx c316200CKx = null;
        if (interfaceC313400CAdCreateMultiLinkService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkService");
            interfaceC313400CAdCreateMultiLinkService = null;
        }
        interfaceC313400CAdCreateMultiLinkService.LIZIZ();
        InterfaceC313400CAd interfaceC313400CAd = this.b;
        if (interfaceC313400CAd == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkService");
            interfaceC313400CAd = null;
        }
        long id = this.a.getRoom().getId();
        String ownerUserIdString = this.a.getRoom().getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
        interfaceC313400CAd.LJJ(id, ownerUserIdString, null);
        InterfaceC299080Bh9 interfaceC299080Bh9CreateGuestLinkService = ((ILiveLinkService) ServiceManager.LJIIJ(ILiveLinkService.class)).createGuestLinkService(context, this.a.isAnchor());
        this.c = interfaceC299080Bh9CreateGuestLinkService;
        if (interfaceC299080Bh9CreateGuestLinkService == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGuestLinkService");
            interfaceC299080Bh9CreateGuestLinkService = null;
        }
        interfaceC299080Bh9CreateGuestLinkService.LIZIZ();
        InterfaceC299080Bh9 interfaceC299080Bh9 = this.c;
        if (interfaceC299080Bh9 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mGuestLinkService");
            interfaceC299080Bh9 = null;
        }
        long id2 = this.a.getRoom().getId();
        String ownerUserIdString2 = this.a.getRoom().getOwnerUserIdString();
        Intrinsics.checkNotNullExpressionValue(ownerUserIdString2, "getOwnerUserIdString(...)");
        interfaceC299080Bh9.LJIILJJIL(id2, ownerUserIdString2);
        InterfaceC313400CAd interfaceC313400CAd2 = this.b;
        if (interfaceC313400CAd2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mLinkService");
            interfaceC313400CAd2 = null;
        }
        this.d = new C316200CKx(interfaceC313400CAd2);
        C316200CKx c316200CKx2 = this.d;
        if (c316200CKx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRtcManager");
            c316200CKx2 = null;
        }
        this.e = new MultiLinkAdminManager(c316200CKx2);
        C316200CKx c316200CKx3 = this.d;
        if (c316200CKx3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRtcManager");
            c316200CKx3 = null;
        }
        this.f = new MultiLinkGuestManager(c316200CKx3);
        if (C295700Bbh.LIZIZ()) {
            this.g = new C0PCD(this);
        }
        C316200CKx c316200CKx4 = this.d;
        if (c316200CKx4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRtcManager");
            c316200CKx4 = null;
        }
        c316200CKx4.getClass();
        c316200CKx4.f = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).createLinkRoomRtcManager(c316200CKx4.b);
        C316200CKx c316200CKx5 = this.d;
        if (c316200CKx5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRtcManager");
        } else {
            c316200CKx = c316200CKx5;
        }
        c316200CKx.a.LJIJJ(c316200CKx.F, true);
        c316200CKx.a.LJIILLIIL(c316200CKx.E, true);
        C0PCD c0pcd = this.g;
        if (c0pcd != null) {
            c0pcd.LIZLLL();
        }
    }
}
