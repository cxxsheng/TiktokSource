package X;

import Y.AObjectS204S0200000_43;
import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.live.revlink.impl.LynxCentralManager;
import com.bytedance.android.live.revlink.link.core.RevLinkCoreAudienceScope;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAudienceScope;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16z3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20995016z3 {
    public final C20870216ev LIZ;
    public final RevLinkInfraAudienceScope LIZIZ;
    public final LinkScope LIZJ;
    public final InterfaceC1487320ohL LIZLLL;
    public final InterfaceC20968816up LJ;
    public final InterfaceC20888916hw LJFF;
    public final InterfaceC1641590siA LJI;
    public final InterfaceC1628390sMs LJII;
    public final InterfaceC20896516jA LJIIIIZZ;
    public final InterfaceC20897816jN LJIIIZ;
    public final String LJIIJ;
    public final InterfaceC20886116hU LJIIJJI;
    public final InterfaceC20884016h9 LJIIL;
    public final InterfaceC20883616h5 LJIILIIL;
    public C20974816vn LJIILJJIL;
    public RevLinkCoreAudienceScope LJIILL;

    public final C20974816vn LIZ(C20870216ev c20870216ev) {
        AObjectS204S0200000_43 aObjectS204S0200000_43 = new AObjectS204S0200000_43(this, c20870216ev, 62);
        C20996716zK c20996716zK = new C20996716zK();
        aObjectS204S0200000_43.invoke(c20996716zK);
        C20974616vl c20974616vlLIZ = C20995616z9.LIZ(c20996716zK);
        InterfaceC20870116eu interfaceC20870116eu = c20996716zK.LJIJJLI;
        InterfaceC20895416iz interfaceC20895416iz = c20996716zK.LJIL;
        InterfaceC20884016h9 interfaceC20884016h9 = c20996716zK.LJJ;
        if (interfaceC20884016h9 != null) {
            return new C20974816vn(c20974616vlLIZ, interfaceC20870116eu, interfaceC20895416iz, interfaceC20884016h9);
        }
        throw new Error("null instance");
    }

    public C20995016z3(C20870216ev launchParam, RevLinkInfraAudienceScope infraScope, LinkScope linkScope, InterfaceC1487320ohL revRoomService, LynxCentralManager lynxCentralService, InterfaceC20888916hw roomDataCenterService, InterfaceC1641590siA interfaceC1641590siA, InterfaceC1628390sMs interfaceC1628390sMs, InterfaceC20896516jA interfaceC20896516jA, InterfaceC20897816jN interfaceC20897816jN, String selfUID, C21120917eG performanceMonitor, C20995416z7 commonService, C20994916z2 windowService) {
        Intrinsics.checkNotNullParameter(launchParam, "launchParam");
        Intrinsics.checkNotNullParameter(infraScope, "infraScope");
        Intrinsics.checkNotNullParameter(linkScope, "linkScope");
        Intrinsics.checkNotNullParameter(revRoomService, "revRoomService");
        Intrinsics.checkNotNullParameter(lynxCentralService, "lynxCentralService");
        Intrinsics.checkNotNullParameter(roomDataCenterService, "roomDataCenterService");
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
        this.LJIIJ = selfUID;
        this.LJIIJJI = performanceMonitor;
        this.LJIIL = commonService;
        this.LJIILIIL = windowService;
    }
}
