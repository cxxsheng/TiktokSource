package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.format.revenue.scope.FormatRevenueInstanceScope;
import com.bytedance.android.live.core.scope.LivePreviewScope;
import com.bytedance.android.live.core.scope.LiveRoomScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revenue.platform.network.api.IDynamicHostNetworkService;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.live.revenue.platform.network.dynamic.DynamicHostNetworkServiceImpl;
import com.bytedance.android.live.revenue.platform.network.impl.ResponsePBDataDecoder;
import com.bytedance.android.live.revenue.platform.room.impl.RoomMessageService;
import com.bytedance.android.livesdk.room.api.IBackendHandler;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17VP, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17VP implements ModuleManifest, ServiceFactory {
    public static final C17VP LIZIZ = new C17VP();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C20969716uy.class, Collections.singleton(InterfaceC20969616ux.class), this, 0), new ServiceDescriptor(C17VU.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21082917Vo.class, InterfaceC1539505te.class}), this, 1), new ServiceDescriptor(C17G5.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1642330sjM.class, InterfaceC1636450sZs.class}), this, 2), new ServiceDescriptor(RoomMessageService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1641580si9.class, InterfaceC1641590siA.class, InterfaceC1628400sMt.class}), this, 3), new ServiceDescriptor(C21082517Vk.class, Collections.singleton(C17W2.class), this, 4), new ServiceDescriptor(C21066317Pe.class, Collections.singleton(InterfaceC21066517Pg.class), this, 5), new ServiceDescriptor(C926140a6D.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1641580si9.class, InterfaceC1628400sMt.class}), this, 6), new ServiceDescriptor(C0ZT8.class, SetsKt__SetsKt.emptySet(), this, 7), new ServiceDescriptor(C20969716uy.class, Collections.singleton(InterfaceC20969616ux.class), this, 8), new ServiceDescriptor(C21082617Vl.class, Collections.singleton(C17W2.class), this, 9), new ServiceDescriptor(C17G5.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1642330sjM.class, InterfaceC1636450sZs.class, C17G6.class}), this, 10), new ServiceDescriptor(RoomMessageService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1641580si9.class, InterfaceC1641590siA.class, InterfaceC1628400sMt.class}), this, 11), new ServiceDescriptor(C21066317Pe.class, Collections.singleton(InterfaceC21066517Pg.class), this, 12), new ServiceDescriptor(C21093417Zp.class, Collections.singleton(InterfaceC654300Pej.class), this, 13), new ServiceDescriptor(C1EWC.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC20867516eU.class, InterfaceC21223717uq.class}), this, 14), new ServiceDescriptor(C1457840nvn.class, Collections.singleton(InterfaceC1461010o0u.class), this, 15), new ServiceDescriptor(C21123717ei.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21093617Zr.class, InterfaceC21122117eS.class}), this, 16), new ServiceDescriptor(C21130517fo.class, SetsKt__SetsKt.emptySet(), this, 17), new ServiceDescriptor(C21130117fk.class, Collections.singleton(InterfaceC21130717fq.class), this, 18), new ServiceDescriptor(C21092317Ze.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{C17W5.class, C21092317Ze.class}), this, 19), new ServiceDescriptor(C21081617Vb.class, SetsKt__SetsKt.emptySet(), this, 20), new ServiceDescriptor(C21081717Vc.class, Collections.singleton(InterfaceC1610406Cd.class), this, 21), new ServiceDescriptor(C21140717hS.class, Collections.singleton(C17WA.class), this, 22), new ServiceDescriptor(C21227317vQ.class, Collections.singleton(InterfaceC21128017fP.class), this, 23), new ServiceDescriptor(C21093817Zt.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{C17AI.class, InterfaceC210086172z.class}), this, 24), new ServiceDescriptor(C17ZX.class, Collections.singleton(InterfaceC21068717Qc.class), this, 25), new ServiceDescriptor(C21104017bX.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21103617bT.class, InterfaceC1439720nSZ.class}), this, 26), new ServiceDescriptor(C17VS.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1643650slU.class, InterfaceC1480530oWO.class}), this, 27), new ServiceDescriptor(C21099217al.class, Collections.singleton(InterfaceC21099117ak.class), this, 28), new ServiceDescriptor(C1428920nB9.class, Collections.singleton(C17I1.class), this, 29), new ServiceDescriptor(C17N5.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC20878216gD.class, InterfaceC1651660syP.class, InterfaceC20867216eR.class}), this, 30), new ServiceDescriptor(C21081917Ve.class, Collections.singleton(InterfaceC21083117Vq.class), this, 31), new ServiceDescriptor(C17PX.class, Collections.singleton(C17PW.class), this, 32), new ServiceDescriptor(C1422790n1G.class, Collections.singleton(InterfaceC1643240skp.class), this, 33), new ServiceDescriptor(C21082217Vh.class, Collections.singleton(InterfaceC21082717Vm.class), this, 34), new ServiceDescriptor(DynamicHostNetworkServiceImpl.class, Collections.singleton(IDynamicHostNetworkService.class), this, 35), new ServiceDescriptor(C21067917Pu.class, Collections.singleton(INetworkService.class), this, 36), new ServiceDescriptor(ResponsePBDataDecoder.class, SetsKt__SetsKt.emptySet(), this, 37), new ServiceDescriptor(C17VX.class, SetsKt__SetsKt.emptySet(), this, 38), new ServiceDescriptor(C17W6.class, Collections.singleton(InterfaceC21082017Vf.class), this, 39), new ServiceDescriptor(C17RR.class, Collections.singleton(C17RS.class), this, 40), new ServiceDescriptor(C21063417Ob.class, Collections.singleton(InterfaceC21063317Oa.class), this, 41), new ServiceDescriptor(C17VW.class, Collections.singleton(InterfaceC921420Zyb.class), this, 42), new ServiceDescriptor(C17MQ.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC824070WEg.class, InterfaceC21124717es.class, InterfaceC21124817et.class, C17MS.class, InterfaceC1449450niG.class, InterfaceC21082417Vj.class}), this, 43), new ServiceDescriptor(C634402St.class, Collections.singleton(InterfaceC1643230sko.class), this, 44), new ServiceDescriptor(C21082317Vi.class, Collections.singleton(InterfaceC21082817Vn.class), this, 45), new ServiceDescriptor(C912870Zko.class, Collections.singleton(InterfaceC912890Zkq.class), this, 46), new ServiceDescriptor(C1642930skK.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1643150skg.class, InterfaceC1642850skC.class}), this, 47), new ServiceDescriptor(C17VQ.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1486810ogW.class, C17VT.class}), this, 48), new ServiceDescriptor(C21082117Vg.class, Collections.singleton(InterfaceC21083017Vp.class), this, 49), new ServiceDescriptor(C17VR.class, Collections.singleton(InterfaceC1935507bK.class), this, 50), new ServiceDescriptor(C17WJ.class, SetsKt__SetsKt.emptySet(), this, 51), new ServiceDescriptor(C1638890sdo.class, Collections.singleton(InterfaceC1638900sdp.class), this, 52), new ServiceDescriptor(C21082517Vk.class, Collections.singleton(C17W2.class), this, 53), new ServiceDescriptor(C17VV.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21082917Vo.class, InterfaceC1539505te.class}), this, 54), new ServiceDescriptor(C1628220sMb.class, Collections.singleton(InterfaceC1628150sMU.class), this, 55), new ServiceDescriptor(C1644560smx.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1643890sls.class, InterfaceC1814206wr.class}), this, 56), new ServiceDescriptor(C1644620sn3.class, Collections.singleton(InterfaceC1640640sgd.class), this, 57)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{FormatRevenueInstanceScope.class, LivePreviewScope.class, LiveRoomScope.class, RevenueGlobalScope.class, RevenueInstanceScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, FormatRevenueInstanceScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5]});
        }
        if (Intrinsics.areEqual(scopeCls, LivePreviewScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[6], serviceDescriptorArr2[7]});
        }
        if (Intrinsics.areEqual(scopeCls, LiveRoomScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr3 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr3[8], serviceDescriptorArr3[9], serviceDescriptorArr3[10], serviceDescriptorArr3[11], serviceDescriptorArr3[12]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr4 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr4[13], serviceDescriptorArr4[14], serviceDescriptorArr4[15], serviceDescriptorArr4[16], serviceDescriptorArr4[17], serviceDescriptorArr4[18], serviceDescriptorArr4[19], serviceDescriptorArr4[20], serviceDescriptorArr4[21], serviceDescriptorArr4[22], serviceDescriptorArr4[23], serviceDescriptorArr4[24], serviceDescriptorArr4[25], serviceDescriptorArr4[26], serviceDescriptorArr4[27], serviceDescriptorArr4[28], serviceDescriptorArr4[29], serviceDescriptorArr4[30], serviceDescriptorArr4[31], serviceDescriptorArr4[32], serviceDescriptorArr4[33], serviceDescriptorArr4[34], serviceDescriptorArr4[35], serviceDescriptorArr4[36], serviceDescriptorArr4[37], serviceDescriptorArr4[38], serviceDescriptorArr4[39], serviceDescriptorArr4[40], serviceDescriptorArr4[41], serviceDescriptorArr4[42], serviceDescriptorArr4[43], serviceDescriptorArr4[44], serviceDescriptorArr4[45], serviceDescriptorArr4[46], serviceDescriptorArr4[47], serviceDescriptorArr4[48], serviceDescriptorArr4[49]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr5 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr5[50], serviceDescriptorArr5[51], serviceDescriptorArr5[52], serviceDescriptorArr5[53], serviceDescriptorArr5[54], serviceDescriptorArr5[55], serviceDescriptorArr5[56], serviceDescriptorArr5[57]});
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Undefined Scope ");
        sb.append(scopeCls);
        throw new IllegalArgumentException(StringBuilderCache.release(sb));
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        switch (serviceFactoryIndex) {
            case 0:
                return new C20969716uy();
            case 1:
                return new C17VU(C17W8.LIZ(context, C17W2.class));
            case 2:
                return new C17G5((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService"));
            case 3:
                return new RoomMessageService((InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"));
            case 4:
                return new C17W2() { // from class: X.17Vk
                };
            case 5:
                return new C21066317Pe((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC926160a6F) C17W8.LIZJ(context, InterfaceC926160a6F.class, "roomPlayer"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"));
            case 6:
                return new C926140a6D(((LivePreviewScope) C17W8.LIZJ(context, LivePreviewScope.class, "dependencyResolver")).getPreviewDependencyResolver(), (InterfaceC926150a6E) C17W8.LIZJ(context, InterfaceC926150a6E.class, "converter"));
            case 7:
                return new C0ZT8(((LivePreviewScope) C17W8.LIZJ(context, LivePreviewScope.class, "dependencyResolver")).getPreviewDependencyResolver());
            case 8:
                return new C20969716uy();
            case 9:
                return new C17W2() { // from class: X.17Vl
                };
            case 10:
                return new C17G5((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService"));
            case 11:
                return new RoomMessageService((InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"));
            case 12:
                return new C21066317Pe((InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC926160a6F) C17W8.LIZJ(context, InterfaceC926160a6F.class, "roomPlayer"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"));
            case 13:
                return new C21093417Zp();
            case 14:
                return new C1EWC();
            case 15:
                return new C1457840nvn();
            case 16:
                return new C21123717ei((C17AI) C17W8.LIZJ(context, C17AI.class, "hybridService"));
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new C21130517fo((InterfaceC21130717fq) C17W8.LIZJ(context, InterfaceC21130717fq.class, "nativeDriver"), (InterfaceC1530005s7) C17W8.LIZJ(context, InterfaceC1530005s7.class, "scope"));
            case 18:
                return new C21130117fk((InterfaceC21093617Zr) C17W8.LIZJ(context, InterfaceC21093617Zr.class, "rpcService"));
            case 19:
                return new C21092317Ze((C17AI) C17W8.LIZJ(context, C17AI.class, "hybridService"), (InterfaceC21122117eS) C17W8.LIZJ(context, InterfaceC21122117eS.class, "centerDriverService"));
            case 20:
                return new C21081617Vb((C17AI) C17W8.LIZJ(context, C17AI.class, "hybridService"), (InterfaceC21082417Vj) C17W8.LIZJ(context, InterfaceC21082417Vj.class, "krossContainerService"));
            case 21:
                return new C21081717Vc();
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new C21140717hS((C21123717ei) C17W8.LIZJ(context, C21123717ei.class, "rpcService"), (InterfaceC21122117eS) C17W8.LIZJ(context, InterfaceC21122117eS.class, "centerService"));
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new C21227317vQ();
            case 24:
                return new C21093817Zt((InterfaceC21093917Zu) C17W8.LIZJ(context, InterfaceC21093917Zu.class, "hostService"));
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new C17ZX((C17AI) C17W8.LIZJ(context, C17AI.class, "hybridService"));
            case 26:
                return new C21104017bX();
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new C17VS();
            case 28:
                return new C21099217al();
            case 29:
                return new C1428920nB9();
            case 30:
                return new C17N5();
            case 31:
                return new C21081917Ve((InterfaceC1633170sUa) C17W8.LIZJ(context, InterfaceC1633170sUa.class, "service"));
            case 32:
                return new C17PX();
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return new C1422790n1G();
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return new C21082217Vh();
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return new DynamicHostNetworkServiceImpl((InterfaceC1430390nDW) C17W8.LIZJ(context, InterfaceC1430390nDW.class, "hostNetworkService"));
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new C21067917Pu((InterfaceC1430390nDW) C17W8.LIZJ(context, InterfaceC1430390nDW.class, "networkService"), (ResponsePBDataDecoder) C17W8.LIZJ(context, ResponsePBDataDecoder.class, "decoder"));
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new ResponsePBDataDecoder((InterfaceC1430390nDW) C17W8.LIZJ(context, InterfaceC1430390nDW.class, "networkService"));
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new C17VX((InterfaceC21082017Vf) C17W8.LIZJ(context, InterfaceC21082017Vf.class, "spongePreferenceService"));
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new C17W6((C17RQ) C17W8.LIZJ(context, C17RQ.class, "pluginPropertyService"));
            case 40:
                return new C17RR((C17RQ) C17W8.LIZJ(context, C17RQ.class, "service"));
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new C21063417Ob();
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new C17VW(C17W8.LIZ(context, IBackendHandler.class));
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return new C17MQ((C17AI) C17W8.LIZJ(context, C17AI.class, "hybridServiceImpl"));
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return new C634402St();
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return new C21082317Vi();
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return new C912870Zko();
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return new C1642930skK((InterfaceC1417320msR) C17W8.LIZJ(context, InterfaceC1417320msR.class, "traceService"));
            case 48:
                return new C17VQ((C17PT) C17W8.LIZJ(context, C17PT.class, "revUserService"));
            case 49:
                return new InterfaceC21083017Vp() { // from class: X.17Vg
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    {
                        new LinkedHashMap();
                    }
                };
            case 50:
                return new C17VR(((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "inst")).getRevenueInstance());
            case 51:
                return new C17WJ((InterfaceC20969616ux) C17W8.LIZJ(context, InterfaceC20969616ux.class, "lynxCardService"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (InterfaceC21093617Zr) C17W8.LIZJ(context, InterfaceC21093617Zr.class, "rpcService"), (InterfaceC21122117eS) C17W8.LIZJ(context, InterfaceC21122117eS.class, "centerService"), (RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "scope"), (C21092317Ze) C17W8.LIZJ(context, C21092317Ze.class, "nativeHostServiceImpl"));
            case 52:
                return new C1638890sdo((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), (InterfaceC1638400sd1) C17W8.LIZJ(context, InterfaceC1638400sd1.class, "interactivityRoomService"));
            case 53:
                return new C17W2() { // from class: X.17Vk
                };
            case 54:
                final InterfaceC1605870rmY revenueInstance = ((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "inst")).getRevenueInstance();
                final C1277710jFG c1277710jFGLIZ = C17W8.LIZ(context, C17W2.class);
                return new C17VU(revenueInstance, c1277710jFGLIZ) { // from class: X.17VV
                    public final InterfaceC1605870rmY b;

                    @Override // X.C17VU, X.C07VH
                    public final void onStart() {
                        InterfaceC1605870rmY interfaceC1605870rmY = this.b;
                        interfaceC1605870rmY.LIZJ(interfaceC1605870rmY.getScope(), InterfaceC1539505te.class);
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(c1277710jFGLIZ);
                        Intrinsics.checkNotNullParameter(revenueInstance, "inst");
                        Intrinsics.checkNotNullParameter(c1277710jFGLIZ, "roomStateDispatcher");
                        this.b = revenueInstance;
                    }
                };
            case 55:
                return new C1628220sMb((InterfaceC1634610sWu) C17W8.LIZJ(context, InterfaceC1634610sWu.class, "revStiService"));
            case 56:
                return new C1644560smx((InterfaceC1644580smz) C17W8.LIZJ(context, InterfaceC1644580smz.class, "service"), (InterfaceC1644590sn0) C17W8.LIZJ(context, InterfaceC1644590sn0.class, "animService"), (InterfaceC1644400smh) C17W8.LIZJ(context, InterfaceC1644400smh.class, "roomService"), ((RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instance")).getRevenueInstance());
            case 57:
                return new C1644620sn3((InterfaceC1644610sn2) C17W8.LIZJ(context, InterfaceC1644610sn2.class, "revVsService"), (InterfaceC1642330sjM) C17W8.LIZJ(context, InterfaceC1642330sjM.class, "roomDataService"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
