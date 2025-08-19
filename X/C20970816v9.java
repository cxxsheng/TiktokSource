package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.revenue.core.scope.LivePlayScope;
import com.bytedance.android.live.revenue.core.scope.RevenueDataScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revlink.aio.impl.AutoMatchService;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.api.scope.LinkScope;
import com.bytedance.android.live.revlink.impl.RevLinkService;
import com.bytedance.android.live.revlink.impl.multianchor.scope.MultiLinkAnchorBackstageService;
import com.bytedance.android.live.revlink.impl.multianchor.scope.MultiLinkAnchorControlScope;
import com.bytedance.android.live.revlink.link.biz.RevLinkBizAnchorMultiScope;
import com.bytedance.android.live.revlink.link.biz.RevLinkBizAnchorPKScope;
import com.bytedance.android.live.revlink.link.biz.RevLinkBizAudienceMultiScope;
import com.bytedance.android.live.revlink.link.biz.RevLinkBizAudiencePKScope;
import com.bytedance.android.live.revlink.link.biz.service.RevLinkBizAnchorMultiService;
import com.bytedance.android.live.revlink.link.biz.service.RevLinkBizAnchorPKService;
import com.bytedance.android.live.revlink.link.core.RevLinkCoreAnchorScope;
import com.bytedance.android.live.revlink.link.core.RevLinkCoreAudienceScope;
import com.bytedance.android.live.revlink.link.core.service.AnchorUILayoutManager;
import com.bytedance.android.live.revlink.link.domain.RevLinkDomainAnchorScope;
import com.bytedance.android.live.revlink.link.domain.RevLinkDomainAudienceScope;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkBizScopeAnchorLaunchService;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkBizScopeAudienceLaunchService;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAnchorService;
import com.bytedance.android.live.revlink.link.domain.service.RevLinkDomainAudienceService;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAnchorScope;
import com.bytedance.android.live.revlink.link.infra.RevLinkInfraAudienceScope;
import com.bytedance.android.live.revlink.link.infra.lifecontrol.AudienceLifeControlService;
import com.bytedance.android.live.revlink.link.infra.lifecontrol.PKLongBizHandler;
import com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCAdvanceManagerService;
import com.bytedance.android.live.revlink.link.infra.rtcbiz.RTCBizManagerService;
import com.bytedance.android.live.revlink.link.streaminteract.RevLinkStreamInteractScope;
import com.bytedance.android.live.revlink.link.streaminteract.biz.PushModeManagerService;
import com.bytedance.android.live.revlink.link.streaminteract.stream.StreamManager;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.disposables.CompositeDisposable;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16v9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20970816v9 implements ModuleManifest, ServiceFactory {
    public static final C20970816v9 LIZIZ = new C20970816v9();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C21039417Ev.class, Collections.singleton(C17EV.class), this, 0), new ServiceDescriptor(C20896616jB.class, Collections.singleton(InterfaceC20896516jA.class), this, 1), new ServiceDescriptor(RevLinkService.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{ILinkService.class, InterfaceC20897416jJ.class}), this, 2), new ServiceDescriptor(C20897716jM.class, Collections.singleton(InterfaceC20897016jF.class), this, 3), new ServiceDescriptor(C20971316vE.class, SetsKt__SetsKt.emptySet(), this, 4), new ServiceDescriptor(C20900616jp.class, Collections.singleton(InterfaceC20901816k1.class), this, 5), new ServiceDescriptor(C20898616jV.class, Collections.singleton(InterfaceC20897816jN.class), this, 6), new ServiceDescriptor(C20885516hO.class, Collections.singleton(C20885516hO.class), this, 7), new ServiceDescriptor(C20883916h8.class, Collections.singleton(C20883916h8.class), this, 8), new ServiceDescriptor(C20883716h6.class, SetsKt__SetsKt.emptySet(), this, 9), new ServiceDescriptor(C20981216wp.class, SetsKt__SetsKt.emptySet(), this, 10), new ServiceDescriptor(C20868616ef.class, SetsKt__SetsKt.emptySet(), this, 11), new ServiceDescriptor(C20955016sb.class, SetsKt__SetsKt.emptySet(), this, 12), new ServiceDescriptor(RevLinkBizAnchorMultiService.class, SetsKt__SetsKt.emptySet(), this, 13), new ServiceDescriptor(RevLinkBizAnchorPKService.class, SetsKt__SetsKt.emptySet(), this, 14), new ServiceDescriptor(C20889916i6.class, SetsKt__SetsKt.emptySet(), this, 15), new ServiceDescriptor(C20889816i5.class, SetsKt__SetsKt.emptySet(), this, 16), new ServiceDescriptor(C20980816wl.class, SetsKt__SetsKt.emptySet(), this, 17), new ServiceDescriptor(C20975116vq.class, Collections.singleton(InterfaceC20973316vY.class), this, 18), new ServiceDescriptor(AnchorUILayoutManager.class, SetsKt__SetsKt.emptySet(), this, 19), new ServiceDescriptor(C20972516vQ.class, SetsKt__SetsKt.emptySet(), this, 20), new ServiceDescriptor(C20980716wk.class, SetsKt__SetsKt.emptySet(), this, 21), new ServiceDescriptor(C20879616gR.class, SetsKt__SetsKt.emptySet(), this, 22), new ServiceDescriptor(C20973816vd.class, SetsKt__SetsKt.emptySet(), this, 23), new ServiceDescriptor(RevLinkBizScopeAnchorLaunchService.class, SetsKt__SetsKt.emptySet(), this, 24), new ServiceDescriptor(RevLinkDomainAnchorService.class, Collections.singleton(InterfaceC20980616wj.class), this, 25), new ServiceDescriptor(RevLinkBizScopeAudienceLaunchService.class, SetsKt__SetsKt.emptySet(), this, 26), new ServiceDescriptor(RevLinkDomainAudienceService.class, SetsKt__SetsKt.emptySet(), this, 27), new ServiceDescriptor(AutoMatchService.class, Collections.singleton(InterfaceC20988316xy.class), this, 28), new ServiceDescriptor(C20987416xp.class, Collections.singleton(InterfaceC20987916xu.class), this, 29), new ServiceDescriptor(C20971616vH.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC20988216xx.class, InterfaceC20919716mu.class}), this, 30), new ServiceDescriptor(C20972816vT.class, Collections.singleton(InterfaceC1643260skr.class), this, 31), new ServiceDescriptor(MultiLinkAnchorBackstageService.class, SetsKt__SetsKt.emptySet(), this, 32), new ServiceDescriptor(C20872416fH.class, SetsKt__SetsKt.emptySet(), this, 33), new ServiceDescriptor(RTCAdvanceManagerService.class, SetsKt__SetsKt.emptySet(), this, 34), new ServiceDescriptor(RTCBizManagerService.class, Collections.singleton(InterfaceC20873116fO.class), this, 35), new ServiceDescriptor(AudienceLifeControlService.class, SetsKt__SetsKt.emptySet(), this, 36), new ServiceDescriptor(C20980916wm.class, SetsKt__SetsKt.emptySet(), this, 37), new ServiceDescriptor(C20973016vV.class, SetsKt__SetsKt.emptySet(), this, 38), new ServiceDescriptor(PushModeManagerService.class, SetsKt__SetsKt.emptySet(), this, 39), new ServiceDescriptor(C20971216vD.class, SetsKt__SetsKt.emptySet(), this, 40), new ServiceDescriptor(StreamManager.class, Collections.singleton(InterfaceC20873316fQ.class), this, 41)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{LivePlayScope.class, RevenueDataScope.class, RevenueGlobalScope.class, RevenueInstanceScope.class, LinkScope.class, MultiLinkAnchorControlScope.class, RevLinkBizAnchorMultiScope.class, RevLinkBizAnchorPKScope.class, RevLinkBizAudienceMultiScope.class, RevLinkBizAudiencePKScope.class, RevLinkCoreAnchorScope.class, RevLinkCoreAudienceScope.class, RevLinkDomainAnchorScope.class, RevLinkDomainAudienceScope.class, RevLinkInfraAnchorScope.class, RevLinkInfraAudienceScope.class, RevLinkStreamInteractScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        ServiceDescriptor serviceDescriptor;
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, LivePlayScope.class)) {
            serviceDescriptor = this.LIZ[0];
        } else if (Intrinsics.areEqual(scopeCls, RevenueDataScope.class)) {
            serviceDescriptor = this.LIZ[1];
        } else {
            if (Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
                ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
                return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[2], serviceDescriptorArr[3]});
            }
            if (Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
                serviceDescriptor = this.LIZ[4];
            } else {
                if (Intrinsics.areEqual(scopeCls, LinkScope.class)) {
                    ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[5], serviceDescriptorArr2[6], serviceDescriptorArr2[7], serviceDescriptorArr2[8], serviceDescriptorArr2[9]});
                }
                if (Intrinsics.areEqual(scopeCls, MultiLinkAnchorControlScope.class)) {
                    ServiceDescriptor[] serviceDescriptorArr3 = this.LIZ;
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr3[10], serviceDescriptorArr3[11], serviceDescriptorArr3[12]});
                }
                if (Intrinsics.areEqual(scopeCls, RevLinkBizAnchorMultiScope.class)) {
                    serviceDescriptor = this.LIZ[13];
                } else if (Intrinsics.areEqual(scopeCls, RevLinkBizAnchorPKScope.class)) {
                    serviceDescriptor = this.LIZ[14];
                } else if (Intrinsics.areEqual(scopeCls, RevLinkBizAudienceMultiScope.class)) {
                    serviceDescriptor = this.LIZ[15];
                } else if (Intrinsics.areEqual(scopeCls, RevLinkBizAudiencePKScope.class)) {
                    serviceDescriptor = this.LIZ[16];
                } else {
                    if (Intrinsics.areEqual(scopeCls, RevLinkCoreAnchorScope.class)) {
                        ServiceDescriptor[] serviceDescriptorArr4 = this.LIZ;
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr4[17], serviceDescriptorArr4[18], serviceDescriptorArr4[19]});
                    }
                    if (Intrinsics.areEqual(scopeCls, RevLinkCoreAudienceScope.class)) {
                        ServiceDescriptor[] serviceDescriptorArr5 = this.LIZ;
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr5[20], serviceDescriptorArr5[21], serviceDescriptorArr5[22]});
                    }
                    if (Intrinsics.areEqual(scopeCls, RevLinkDomainAnchorScope.class)) {
                        ServiceDescriptor[] serviceDescriptorArr6 = this.LIZ;
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr6[23], serviceDescriptorArr6[24], serviceDescriptorArr6[25]});
                    }
                    if (Intrinsics.areEqual(scopeCls, RevLinkDomainAudienceScope.class)) {
                        ServiceDescriptor[] serviceDescriptorArr7 = this.LIZ;
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr7[26], serviceDescriptorArr7[27]});
                    }
                    if (Intrinsics.areEqual(scopeCls, RevLinkInfraAnchorScope.class)) {
                        ServiceDescriptor[] serviceDescriptorArr8 = this.LIZ;
                        return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr8[28], serviceDescriptorArr8[29], serviceDescriptorArr8[30], serviceDescriptorArr8[31], serviceDescriptorArr8[32], serviceDescriptorArr8[33], serviceDescriptorArr8[34], serviceDescriptorArr8[35]});
                    }
                    if (!Intrinsics.areEqual(scopeCls, RevLinkInfraAudienceScope.class)) {
                        if (Intrinsics.areEqual(scopeCls, RevLinkStreamInteractScope.class)) {
                            ServiceDescriptor[] serviceDescriptorArr9 = this.LIZ;
                            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr9[37], serviceDescriptorArr9[38], serviceDescriptorArr9[39], serviceDescriptorArr9[40], serviceDescriptorArr9[41]});
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("Undefined Scope ");
                        sb.append(scopeCls);
                        throw new IllegalArgumentException(StringBuilderCache.release(sb));
                    }
                    serviceDescriptor = this.LIZ[36];
                }
            }
        }
        return Collections.singletonList(serviceDescriptor);
    }

    @Override // com.bytedance.android.scope.internal.ServiceFactory
    public final C07VH instantiateService(ServiceDescriptor serviceDesc, C17W9 context) {
        Intrinsics.checkNotNullParameter(serviceDesc, "serviceDesc");
        Intrinsics.checkNotNullParameter(context, "context");
        int serviceFactoryIndex = serviceDesc.getServiceFactoryIndex();
        switch (serviceFactoryIndex) {
            case 0:
                return new C21039417Ev((InterfaceC1650830sx4) C17W8.LIZJ(context, InterfaceC1650830sx4.class, "dataScopeProvider"));
            case 1:
                return new C20896616jB();
            case 2:
                return new RevLinkService();
            case 3:
                return new C20897716jM();
            case 4:
                return new C20971316vE((InterfaceC20868916ei) C17W8.LIZJ(context, InterfaceC20868916ei.class, "revenueDataScopeProviderService"), (RevenueInstanceScope) C17W8.LIZJ(context, RevenueInstanceScope.class, "instanceScope"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"));
            case 5:
                return new C20900616jp(((LinkScope) C17W8.LIZJ(context, LinkScope.class, "revenueDataScope")).getLinkDataScope(), (InterfaceC20900816jr) C17W8.LIZJ(context, InterfaceC20900816jr.class, "linkStoreService"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), (C17PT) C17W8.LIZIZ(context, C17PT.class), (InterfaceC20938116ps) C17W8.LIZJ(context, InterfaceC20938116ps.class, "revInternalService"));
            case 6:
                return new C20898616jV((InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "revRoomDataService"), (InterfaceC20901816k1) C17W8.LIZJ(context, InterfaceC20901816k1.class, "linkFakeGlobalService"), (C20883716h6) C17W8.LIZIZ(context, C20883716h6.class));
            case 7:
                return new C20885516hO((InterfaceC20901816k1) C17W8.LIZJ(context, InterfaceC20901816k1.class, "linkFakeGlobalService"));
            case 8:
                return new C20883916h8((InterfaceC1413680mmZ) C17W8.LIZJ(context, InterfaceC1413680mmZ.class, "profitCheckService"), (InterfaceC20901816k1) C17W8.LIZJ(context, InterfaceC20901816k1.class, "linkFakeGlobalService"));
            case 9:
                return new C20883716h6((InterfaceC20901816k1) C17W8.LIZJ(context, InterfaceC20901816k1.class, "linkFakeGlobalService"));
            case 10:
                return new C20981216wp((InterfaceC20941316qO) C17W8.LIZIZ(context, InterfaceC20941316qO.class), (C20955016sb) C17W8.LIZJ(context, C20955016sb.class, "linkDialogService"));
            case 11:
                return new C20868616ef((MultiLinkAnchorControlScope) C17W8.LIZJ(context, MultiLinkAnchorControlScope.class, "scope"));
            case 12:
                MultiLinkAnchorControlScope multiLinkAnchorControlScope = (MultiLinkAnchorControlScope) C17W8.LIZJ(context, MultiLinkAnchorControlScope.class, "context");
                return new C20955016sb(multiLinkAnchorControlScope.getContext(), multiLinkAnchorControlScope.getLifeCycle());
            case 13:
                RevLinkStreamInteractScope revLinkStreamInteractScope = (RevLinkStreamInteractScope) C17W8.LIZJ(context, RevLinkBizAnchorMultiScope.class, "context");
                return new RevLinkBizAnchorMultiService(revLinkStreamInteractScope.getContext(), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), (RevLinkDomainAnchorService) C17W8.LIZJ(context, RevLinkDomainAnchorService.class, "domainService"), revLinkStreamInteractScope.getAnchorRtcManager(), revLinkStreamInteractScope.getLinkInternalDataSet(), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"), (C20971216vD) C17W8.LIZJ(context, C20971216vD.class, "streamMixManagerService"), (C20885516hO) C17W8.LIZJ(context, C20885516hO.class, "multiPkScopeService"), (PushModeManagerService) C17W8.LIZJ(context, PushModeManagerService.class, "pushManager"), (AnchorUILayoutManager) C17W8.LIZJ(context, AnchorUILayoutManager.class, "uiLayoutManager"), (InterfaceC20897816jN) C17W8.LIZJ(context, InterfaceC20897816jN.class, "internalLinkService"), (InterfaceC20919716mu) C17W8.LIZJ(context, InterfaceC20919716mu.class, "dynamicLinkInfoService"), (RTCAdvanceManagerService) C17W8.LIZJ(context, RTCAdvanceManagerService.class, "rtcAdvanceManagerService"));
            case 14:
                RevLinkStreamInteractScope revLinkStreamInteractScope2 = (RevLinkStreamInteractScope) C17W8.LIZJ(context, RevLinkBizAnchorPKScope.class, "context");
                return new RevLinkBizAnchorPKService(revLinkStreamInteractScope2.getContext(), (AnchorUILayoutManager) C17W8.LIZJ(context, AnchorUILayoutManager.class, "uiLayoutManager"), revLinkStreamInteractScope2.getLinkInternalDataSet(), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), (RevLinkDomainAnchorService) C17W8.LIZJ(context, RevLinkDomainAnchorService.class, "domainService"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"), (InterfaceC20897816jN) C17W8.LIZJ(context, InterfaceC20897816jN.class, "internalLinkService"), revLinkStreamInteractScope2.getAnchorRtcManager(), (C20971216vD) C17W8.LIZJ(context, C20971216vD.class, "streamMixManagerService"));
            case 15:
                return new C20889916i6(((RevLinkCoreAudienceScope) C17W8.LIZJ(context, RevLinkBizAudienceMultiScope.class, "context")).getContext(), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"), (C20883916h8) C17W8.LIZJ(context, C20883916h8.class, "pkProfitReportService"), (C20885516hO) C17W8.LIZJ(context, C20885516hO.class, "multiPkScopeService"), (RevLinkDomainAudienceService) C17W8.LIZJ(context, RevLinkDomainAudienceService.class, "domainService"));
            case 16:
                return new C20889816i5(((RevLinkCoreAudienceScope) C17W8.LIZJ(context, RevLinkBizAudiencePKScope.class, "context")).getContext(), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"), (C20883916h8) C17W8.LIZJ(context, C20883916h8.class, "pkProfitReportService"), (C20885516hO) C17W8.LIZJ(context, C20885516hO.class, "multiPkScopeService"), (RevLinkDomainAudienceService) C17W8.LIZJ(context, RevLinkDomainAudienceService.class, "domainService"));
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new C20980816wl((RevLinkCoreAnchorScope) C17W8.LIZJ(context, RevLinkCoreAnchorScope.class, "coreAnchorScope"));
            case 18:
                RevLinkStreamInteractScope revLinkStreamInteractScope3 = (RevLinkStreamInteractScope) C17W8.LIZJ(context, RevLinkCoreAnchorScope.class, "dynamicLayoutClient");
                return new C20975116vq(revLinkStreamInteractScope3.getDynamicLayoutClient(), (InterfaceC20873116fO) C17W8.LIZJ(context, InterfaceC20873116fO.class, "rtcDataContext"), revLinkStreamInteractScope3.getContext());
            case 19:
                return new AnchorUILayoutManager((InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (C20975116vq) C17W8.LIZJ(context, C20975116vq.class, "dynamicLayoutManger"), ((RevLinkStreamInteractScope) C17W8.LIZJ(context, RevLinkCoreAnchorScope.class, "context")).getContext());
            case 20:
                final C20974816vn context2 = ((RevLinkCoreAudienceScope) C17W8.LIZJ(context, RevLinkCoreAudienceScope.class, "context")).getContext();
                return new C07VH(context2) { // from class: X.16vQ
                    public final C20974816vn a;

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        C21223317um.LIZJ(4, "AudienceCoreService", String.valueOf(this.a.getChannelID()), null);
                    }

                    {
                        Intrinsics.checkNotNullParameter(context2, "context");
                        this.a = context2;
                    }
                };
            case 21:
                final RevLinkCoreAudienceScope revLinkCoreAudienceScope = (RevLinkCoreAudienceScope) C17W8.LIZJ(context, RevLinkCoreAudienceScope.class, "coreAudienceScope");
                return new C07VH(revLinkCoreAudienceScope) { // from class: X.16wk
                    public final RevLinkCoreAudienceScope a;
                    public RevLinkDomainAudienceScope b;

                    @Override // X.C07VH
                    public final void onStop() {
                        RevLinkDomainAudienceScope revLinkDomainAudienceScope = this.b;
                        if (revLinkDomainAudienceScope != null) {
                            C20981016wn.LIZIZ(revLinkDomainAudienceScope);
                        }
                        this.b = null;
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        RevLinkCoreAudienceScope coreScope = this.a;
                        Intrinsics.checkNotNullParameter(coreScope, "coreScope");
                        RevLinkDomainAudienceScope.__ScopeImpl __scopeimpl = new RevLinkDomainAudienceScope.__ScopeImpl(coreScope);
                        __scopeimpl.__buildScope();
                        this.b = __scopeimpl;
                        C21234017wV.LIZ(__scopeimpl);
                    }

                    {
                        Intrinsics.checkNotNullParameter(revLinkCoreAudienceScope, "coreAudienceScope");
                        this.a = revLinkCoreAudienceScope;
                    }
                };
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new C20879616gR();
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new C07VH() { // from class: X.16vd
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }
                };
            case 24:
                return new RevLinkBizScopeAnchorLaunchService(((RevLinkStreamInteractScope) C17W8.LIZJ(context, RevLinkDomainAnchorScope.class, "context")).getContext(), (RevLinkDomainAnchorScope) C17W8.LIZJ(context, RevLinkDomainAnchorScope.class, "domainAnchorScope"));
            case MotionEventCompat.AXIS_TILT /* 25 */:
                RevLinkStreamInteractScope revLinkStreamInteractScope4 = (RevLinkStreamInteractScope) C17W8.LIZJ(context, RevLinkDomainAnchorScope.class, "context");
                return new RevLinkDomainAnchorService((InterfaceC20973316vY) C17W8.LIZJ(context, InterfaceC20973316vY.class, "layoutContext"), revLinkStreamInteractScope4.getContext(), revLinkStreamInteractScope4.getAnchorRtcManager(), revLinkStreamInteractScope4.getLinkOutManager(), (AnchorUILayoutManager) C17W8.LIZJ(context, AnchorUILayoutManager.class, "uiLayoutManager"), (PushModeManagerService) C17W8.LIZJ(context, PushModeManagerService.class, "pushManager"), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), (C20971216vD) C17W8.LIZJ(context, C20971216vD.class, "streamMixManager"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"), (RevLinkBizScopeAnchorLaunchService) C17W8.LIZJ(context, RevLinkBizScopeAnchorLaunchService.class, "bizLaunchService"));
            case 26:
                return new RevLinkBizScopeAudienceLaunchService(((RevLinkCoreAudienceScope) C17W8.LIZJ(context, RevLinkDomainAudienceScope.class, "context")).getContext(), (RevLinkDomainAudienceScope) C17W8.LIZJ(context, RevLinkDomainAudienceScope.class, "domainAudienceScope"));
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new RevLinkDomainAudienceService(((RevLinkCoreAudienceScope) C17W8.LIZJ(context, RevLinkDomainAudienceScope.class, "context")).getContext(), (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"), (RevLinkBizScopeAudienceLaunchService) C17W8.LIZJ(context, RevLinkBizScopeAudienceLaunchService.class, "bizLauncherService"));
            case 28:
                return new AutoMatchService((InterfaceC20901816k1) C17W8.LIZIZ(context, InterfaceC20901816k1.class));
            case 29:
                return new C20987416xp((InterfaceC20901816k1) C17W8.LIZIZ(context, InterfaceC20901816k1.class));
            case 30:
                return new C20971616vH();
            case 31:
                return new C20972816vT((InterfaceC20901816k1) C17W8.LIZIZ(context, InterfaceC20901816k1.class));
            case 32:
                return new MultiLinkAnchorBackstageService((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), ((RevLinkInfraAnchorScope) C17W8.LIZJ(context, RevLinkInfraAnchorScope.class, "linkService")).getLinkInstanceService());
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                final InterfaceC1487320ohL interfaceC1487320ohL = (InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService");
                final InterfaceC1641590siA interfaceC1641590siA = (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService");
                final InterfaceC1628390sMs interfaceC1628390sMs = (InterfaceC1628390sMs) C17W8.LIZIZ(context, InterfaceC1628390sMs.class);
                final RevLinkInfraAnchorScope revLinkInfraAnchorScope = (RevLinkInfraAnchorScope) C17W8.LIZJ(context, RevLinkInfraAnchorScope.class, "infraScope");
                return new C07VH(interfaceC1487320ohL, interfaceC1641590siA, interfaceC1628390sMs, revLinkInfraAnchorScope) { // from class: X.16fH
                    public final InterfaceC1487320ohL a;
                    public final InterfaceC1641590siA b;
                    public final InterfaceC1628390sMs c;
                    public final RevLinkInfraAnchorScope d;
                    public final PKLongBizHandler e;

                    @Override // X.C07VH
                    public final void onStart() {
                        PKLongBizHandler pKLongBizHandler = this.e;
                        if (pKLongBizHandler != null) {
                            pKLongBizHandler.LIZ();
                        }
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                        PKLongBizHandler pKLongBizHandler = this.e;
                        if (pKLongBizHandler != null) {
                            pKLongBizHandler.LJ.clear();
                        }
                    }

                    {
                        PKLongBizHandler pKLongBizHandler;
                        Intrinsics.checkNotNullParameter(interfaceC1487320ohL, "revRoomService");
                        Intrinsics.checkNotNullParameter(interfaceC1641590siA, "messageService");
                        Intrinsics.checkNotNullParameter(revLinkInfraAnchorScope, "infraScope");
                        this.a = interfaceC1487320ohL;
                        this.b = interfaceC1641590siA;
                        this.c = interfaceC1628390sMs;
                        this.d = revLinkInfraAnchorScope;
                        new CompositeDisposable();
                        if (C20864816e3.LIZ()) {
                            pKLongBizHandler = new PKLongBizHandler(true, interfaceC1641590siA, interfaceC1628390sMs, interfaceC1487320ohL);
                        } else {
                            pKLongBizHandler = null;
                        }
                        this.e = pKLongBizHandler;
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                RevLinkInfraAnchorScope revLinkInfraAnchorScope2 = (RevLinkInfraAnchorScope) C17W8.LIZJ(context, RevLinkInfraAnchorScope.class, "linkInstanceService");
                return new RTCAdvanceManagerService((RTCBizManagerService) C17W8.LIZJ(context, RTCBizManagerService.class, "bizManagerService"), revLinkInfraAnchorScope2.getLinkInstanceService(), revLinkInfraAnchorScope2.getAnchorRtcManager(), revLinkInfraAnchorScope2.getLinkInternalDataSet(), revLinkInfraAnchorScope2.getRevLinkHostService(), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageManagerService"));
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                RevLinkInfraAnchorScope revLinkInfraAnchorScope3 = (RevLinkInfraAnchorScope) C17W8.LIZJ(context, RevLinkInfraAnchorScope.class, "linkInstanceService");
                return new RTCBizManagerService((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "roomService"), revLinkInfraAnchorScope3.getLinkInstanceService(), revLinkInfraAnchorScope3.getAnchorRtcManager());
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new AudienceLifeControlService((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), (InterfaceC1628390sMs) C17W8.LIZJ(context, InterfaceC1628390sMs.class, "messageManagerService"), ((RevLinkInfraAudienceScope) C17W8.LIZJ(context, RevLinkInfraAudienceScope.class, "linkDataSet")).getLinkInternalDataSet(), (InterfaceC20901816k1) C17W8.LIZJ(context, InterfaceC20901816k1.class, "linkInstanceService"));
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new C20980916wm((RevLinkStreamInteractScope) C17W8.LIZJ(context, RevLinkStreamInteractScope.class, "streamInteractScope"));
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new C07VH() { // from class: X.16vV
                    @Override // X.C07VH
                    public final void onStart() {
                        C21223317um.LIZJ(4, "StreamInteractScopeTestService", "onStart", null);
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                        C21223317um.LIZJ(4, "StreamInteractScopeTestService", "onEnd", null);
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new PushModeManagerService((InterfaceC1487320ohL) C17W8.LIZJ(context, InterfaceC1487320ohL.class, "revRoomService"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"), ((RevLinkStreamInteractScope) C17W8.LIZJ(context, RevLinkStreamInteractScope.class, "context")).getContext());
            case 40:
                RevLinkStreamInteractScope revLinkStreamInteractScope5 = (RevLinkStreamInteractScope) C17W8.LIZJ(context, RevLinkStreamInteractScope.class, "rtcManager");
                return new C20971216vD(revLinkStreamInteractScope5.getAnchorRtcManager(), revLinkStreamInteractScope5.getContext());
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new StreamManager((InterfaceC20873116fO) C17W8.LIZJ(context, InterfaceC20873116fO.class, "rtcManagerDataContext"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
