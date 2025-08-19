package X;

import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.live.revlink.impl.LynxCentralManager;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16z4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20995116z4 {
    public final C20870416ex LIZ;
    public final RevLinkInfraAnchorScope LIZIZ;
    public final LinkScope LIZJ;
    public final InterfaceC1487320ohL LIZLLL;
    public final InterfaceC20968816up LJ;
    public final InterfaceC20888916hw LJFF;
    public final InterfaceC1641590siA LJI;
    public final InterfaceC1628390sMs LJII;
    public final InterfaceC20896516jA LJIIIIZZ;
    public final InterfaceC20897816jN LJIIIZ;
    public final Function0<InterfaceC20938716py> LJIIJ;
    public final InterfaceC20908316l4 LJIIJJI;
    public final InterfaceC20913016lp LJIIL;
    public final String LJIILIIL;
    public final InterfaceC20886116hU LJIILJJIL;
    public final C14OB LJIILL;
    public final InterfaceC20894416ip LJIILLIIL;
    public final InterfaceC20883616h5 LJIIZILJ;
    public RevLinkStreamInteractScope LJIJ;
    public C20974716vm LJIJI;
    public final CompositeDisposable LJIJJ;

    public C20995116z4(C20870416ex launchParam, RevLinkInfraAnchorScope infraScope, LinkScope linkScope, InterfaceC1487320ohL revRoomService, LynxCentralManager lynxCentralService, InterfaceC20888916hw roomDataCenterService, InterfaceC1641590siA interfaceC1641590siA, InterfaceC1628390sMs interfaceC1628390sMs, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20897816jN interfaceC20897816jN, Function0 liveVideoClientFactoryGetter, C20994816z1 frameRenderService, C170U dialogLaunchService, String selfUID, C21120917eG performanceMonitor, InterfaceC20869316em interfaceC20869316em, C20995216z5 commonService, C20994916z2 windowService) {
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        Intrinsics.checkNotNullParameter(infraScope, "infraScope");
        Intrinsics.checkNotNullParameter(linkScope, "linkScope");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(lynxCentralService, "lynxCentralService");
        Intrinsics.checkNotNullParameter(roomDataCenterService, "roomDataCenterService");
        Intrinsics.checkNotNullParameter(liveVideoClientFactoryGetter, "liveVideoClientFactoryGetter");
        Intrinsics.checkNotNullParameter(frameRenderService, "frameRenderService");
        Intrinsics.checkNotNullParameter(dialogLaunchService, "dialogLaunchService");
        Intrinsics.checkNotNullParameter(selfUID, "selfUID");
        Intrinsics.checkNotNullParameter(performanceMonitor, "performanceMonitor");
        Intrinsics.checkNotNullParameter(commonService, "commonService");
        Intrinsics.checkNotNullParameter(windowService, "windowService");
        this.LIZ = launchParam;
        this.LIZIZ = infraScope;
        this.LIZJ = linkScope;
        this.LIZLLL = revRoomService;
        this.LJ = lynxCentralService;
        this.LJFF = roomDataCenterService;
        this.LJI = interfaceC1641590siA;
        this.LJII = interfaceC1628390sMs;
        this.LJIIIIZZ = interfaceC20896516jA;
        this.LJIIIZ = interfaceC20897816jN;
        this.LJIIJ = liveVideoClientFactoryGetter;
        this.LJIIJJI = frameRenderService;
        this.LJIIL = dialogLaunchService;
        this.LJIILIIL = selfUID;
        this.LJIILJJIL = performanceMonitor;
        this.LJIILL = interfaceC20869316em;
        this.LJIILLIIL = commonService;
        this.LJIIZILJ = windowService;
        this.LJIJJ = new CompositeDisposable();
    }
}
