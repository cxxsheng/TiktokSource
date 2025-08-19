package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdk.chatroom.replay.cache.CacheService;
import com.bytedance.android.livesdk.chatroom.replay.cache.ReplayPlayServiceImp;
import com.bytedance.android.livesdk.chatroom.replay.highlight.ReplayInnerHighLightService;
import com.bytedance.android.livesdk.chatroom.replay.interactionmsg.danmaku.ReplayDanmakuService;
import com.bytedance.android.livesdk.chatroom.replay.paid.ReplayInnerPaidTicketService;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayInnerPreloadService;
import com.bytedance.android.livesdk.chatroom.replay.player.ReplayPreRequestService;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.ICameraSwitchTimeExternalService;
import com.bytedance.android.livesdk.chatroom.replay_api.service.out.IReplayExternalVideoService;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayFragmentScope;
import com.bytedance.android.livesdk.chatroom.vs_base.base.ReplayInteractionFragmentScope;
import com.bytedance.android.livesdk.interactivity.interactive.VSMsgBoardService;
import com.bytedance.android.livesdk.interactivity.publicscreen.topcontainer.likeegg.api.VSLikeEggService;
import com.bytedance.android.livesdk.vs.model.VSDataCenterScope;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06n7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1753806n7 implements ModuleManifest, ServiceFactory {
    public static final C1753806n7 LIZIZ = new C1753806n7();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C1612906Dc.class, Collections.singleton(InterfaceC1608306Bi.class), this, 0), new ServiceDescriptor(C1613506Di.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1608806Bn.class, InterfaceC1154204Wr.class}), this, 1), new ServiceDescriptor(C06JQ.class, Collections.singleton(InterfaceC1626006Id.class), this, 2), new ServiceDescriptor(C1754506nE.class, Collections.singleton(InterfaceC1754706nG.class), this, 3), new ServiceDescriptor(C1728506j2.class, Collections.singleton(InterfaceC1725006iT.class), this, 4), new ServiceDescriptor(C1751006mf.class, Collections.singleton(IReplayExternalVideoService.class), this, 5), new ServiceDescriptor(C06JF.class, Collections.singleton(C06J0.class), this, 6), new ServiceDescriptor(C18386071x.class, Collections.singleton(AnonymousClass0710.class), this, 7), new ServiceDescriptor(C06Y5.class, Collections.singleton(InterfaceC1667106Xy.class), this, 8), new ServiceDescriptor(CacheService.class, Collections.singleton(InterfaceC1725306iW.class), this, 9), new ServiceDescriptor(C1753606n5.class, Collections.singleton(InterfaceC1407110mby.class), this, 10), new ServiceDescriptor(C1753306n2.class, Collections.singleton(C072I.class), this, 11), new ServiceDescriptor(ReplayPlayServiceImp.class, Collections.singleton(InterfaceC2266921DhP.class), this, 12), new ServiceDescriptor(C1810406wF.class, Collections.singleton(InterfaceC1819506xi.class), this, 13), new ServiceDescriptor(ReplayInnerPreloadService.class, Collections.singleton(C071T.class), this, 14), new ServiceDescriptor(ReplayPreRequestService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1407100mbx.class, AnonymousClass0717.class}), this, 15), new ServiceDescriptor(AnonymousClass0735.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1810006wB.class, InterfaceC930830aDm.class}), this, 16), new ServiceDescriptor(C070F.class, Collections.singleton(C070K.class), this, 17), new ServiceDescriptor(C1753906n8.class, Collections.singleton(InterfaceC1758906nw.class), this, 18), new ServiceDescriptor(C06JT.class, Collections.singleton(InterfaceC1609406Bt.class), this, 19), new ServiceDescriptor(C1756006nT.class, Collections.singleton(InterfaceC18471075e.class), this, 20), new ServiceDescriptor(C1754206nB.class, Collections.singleton(InterfaceC1754606nF.class), this, 21), new ServiceDescriptor(C06Z8.class, Collections.singleton(InterfaceC1772706qA.class), this, 22), new ServiceDescriptor(C06Y6.class, Collections.singleton(InterfaceC1772606q9.class), this, 23), new ServiceDescriptor(C920020ZwL.class, Collections.singleton(ICameraSwitchTimeExternalService.class), this, 24), new ServiceDescriptor(C07JK.class, Collections.singleton(InterfaceC1876007Gh.class), this, 25), new ServiceDescriptor(C1767906pO.class, Collections.singleton(InterfaceC1129404Nd.class), this, 26), new ServiceDescriptor(C1883607Jf.class, Collections.singleton(InterfaceC1876707Go.class), this, 27), new ServiceDescriptor(C1615806Ef.class, Collections.singleton(C06E2.class), this, 28), new ServiceDescriptor(C1667006Xx.class, Collections.singleton(C06FZ.class), this, 29), new ServiceDescriptor(C1758706nu.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1754906nI.class, InterfaceC1773006qD.class}), this, 30), new ServiceDescriptor(C1922407Yd.class, Collections.singleton(C06H3.class), this, 31), new ServiceDescriptor(VSMsgBoardService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC1613306Dg.class, InterfaceC1815206x1.class}), this, 32), new ServiceDescriptor(VSLikeEggService.class, Collections.singleton(InterfaceC1758406nr.class), this, 33), new ServiceDescriptor(C1754806nH.class, Collections.singleton(C04MT.class), this, 34), new ServiceDescriptor(ReplayDanmakuService.class, Collections.singleton(InterfaceC1726106ie.class), this, 35), new ServiceDescriptor(ReplayInnerPaidTicketService.class, Collections.singleton(InterfaceC1818606xZ.class), this, 36), new ServiceDescriptor(C1754006n9.class, Collections.singleton(InterfaceC1818206xV.class), this, 37), new ServiceDescriptor(C2349471GrG.class, Collections.singleton(InterfaceC1740106ku.class), this, 38), new ServiceDescriptor(C1738706kg.class, Collections.singleton(InterfaceC1739206kl.class), this, 39), new ServiceDescriptor(C1728806j5.class, Collections.singleton(InterfaceC1701806ej.class), this, 40), new ServiceDescriptor(ReplayInnerHighLightService.class, Collections.singleton(InterfaceC1718806hT.class), this, 41), new ServiceDescriptor(C1754306nC.class, Collections.singleton(InterfaceC1706806fX.class), this, 42), new ServiceDescriptor(C1729206j9.class, Collections.singleton(InterfaceC1730406jL.class), this, 43)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{VSApplicationScope.class, ReplayFragmentScope.class, ReplayInteractionFragmentScope.class, VSDataCenterScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, VSApplicationScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5], serviceDescriptorArr[6], serviceDescriptorArr[7], serviceDescriptorArr[8], serviceDescriptorArr[9], serviceDescriptorArr[10], serviceDescriptorArr[11], serviceDescriptorArr[12], serviceDescriptorArr[13], serviceDescriptorArr[14], serviceDescriptorArr[15], serviceDescriptorArr[16], serviceDescriptorArr[17], serviceDescriptorArr[18], serviceDescriptorArr[19], serviceDescriptorArr[20], serviceDescriptorArr[21], serviceDescriptorArr[22], serviceDescriptorArr[23], serviceDescriptorArr[24], serviceDescriptorArr[25], serviceDescriptorArr[26], serviceDescriptorArr[27], serviceDescriptorArr[28], serviceDescriptorArr[29], serviceDescriptorArr[30], serviceDescriptorArr[31], serviceDescriptorArr[32], serviceDescriptorArr[33], serviceDescriptorArr[34]});
        }
        if (Intrinsics.areEqual(scopeCls, ReplayFragmentScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[35], serviceDescriptorArr2[36], serviceDescriptorArr2[37], serviceDescriptorArr2[38], serviceDescriptorArr2[39]});
        }
        if (Intrinsics.areEqual(scopeCls, ReplayInteractionFragmentScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr3 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr3[40], serviceDescriptorArr3[41], serviceDescriptorArr3[42]});
        }
        if (Intrinsics.areEqual(scopeCls, VSDataCenterScope.class)) {
            return Collections.singletonList(this.LIZ[43]);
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
                return new C1612906Dc();
            case 1:
                return new C1613506Di();
            case 2:
                return new C06JQ();
            case 3:
                return new C1754506nE();
            case 4:
                return new C1728506j2((VSApplicationScope) C17W8.LIZJ(context, VSApplicationScope.class, "scope"));
            case 5:
                return new C1751006mf();
            case 6:
                return new C06JF();
            case 7:
                return new C18386071x((VSApplicationScope) C17W8.LIZJ(context, VSApplicationScope.class, "scope"));
            case 8:
                return new C06Y5((VSApplicationScope) C17W8.LIZJ(context, VSApplicationScope.class, "scope"));
            case 9:
                return new CacheService((VSApplicationScope) C17W8.LIZJ(context, VSApplicationScope.class, "scope"));
            case 10:
                return new C1753606n5((InterfaceC1753706n6) C17W8.LIZJ(context, InterfaceC1753706n6.class, "replayExternalCommonService"));
            case 11:
                return new C1753306n2();
            case 12:
                return new ReplayPlayServiceImp();
            case 13:
                return new C1810406wF();
            case 14:
                return new ReplayInnerPreloadService();
            case 15:
                return new ReplayPreRequestService();
            case 16:
                return new AnonymousClass0735();
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new C070F();
            case 18:
                return new C1753906n8();
            case 19:
                return new C06JT();
            case 20:
                return new C1756006nT();
            case 21:
                return new C1754206nB();
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new C06Z8((VSApplicationScope) C17W8.LIZJ(context, VSApplicationScope.class, "scope"));
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new C06Y6((VSApplicationScope) C17W8.LIZJ(context, VSApplicationScope.class, "scope"));
            case 24:
                return new C920020ZwL();
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new C07JK();
            case 26:
                return new C1767906pO();
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new C1883607Jf();
            case 28:
                return new C1615806Ef();
            case 29:
                return new C1667006Xx();
            case 30:
                return new C1758706nu();
            case 31:
                return new C1922407Yd();
            case 32:
                return new VSMsgBoardService();
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return new VSLikeEggService();
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return new C1754806nH();
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return new ReplayDanmakuService();
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new ReplayInnerPaidTicketService();
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new C1754006n9(((ReplayFragmentScope) C17W8.LIZJ(context, ReplayFragmentScope.class, "playFragment")).getPlayFragment(), (InterfaceC1731706jY) C17W8.LIZJ(context, InterfaceC1731706jY.class, "injectEventService"));
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new C2349471GrG();
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new C1738706kg((ReplayFragmentScope) C17W8.LIZJ(context, ReplayFragmentScope.class, "scope"));
            case 40:
                return new C1728806j5((ReplayFragmentScope) C17W8.LIZJ(context, ReplayFragmentScope.class, "replayFragmentScope"), (C1819006xd) C17W8.LIZJ(context, C1819006xd.class, "replayEpisodeHelper"));
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new ReplayInnerHighLightService((ReplayFragmentScope) C17W8.LIZJ(context, ReplayFragmentScope.class, "replayFragmentScope"), (ReplayInteractionFragmentScope) C17W8.LIZJ(context, ReplayInteractionFragmentScope.class, "replayInteractionFragmentScope"), (C1819006xd) C17W8.LIZJ(context, C1819006xd.class, "episodeHelper"), (InterfaceC1669606Yx) C17W8.LIZJ(context, InterfaceC1669606Yx.class, "playerService"));
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new C1754306nC(((ReplayInteractionFragmentScope) C17W8.LIZJ(context, ReplayInteractionFragmentScope.class, "interactionFragment")).getInteractionFragment());
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return new C1729206j9(((VSDataCenterScope) C17W8.LIZJ(context, VSDataCenterScope.class, "dataCenter")).getDataCenter());
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
