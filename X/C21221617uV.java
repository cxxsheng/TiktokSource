package X;

import Y.AObjectS46S0000000_43;
import androidx.core.view.MotionEventCompat;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.core.scope.RevenueInstanceScope;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.VSGiftPanelScope;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.SetsKt__SetsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17uV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21221617uV implements ModuleManifest, ServiceFactory {
    public static final C21221617uV LIZIZ = new C21221617uV();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C21213917tG.class, Collections.singleton(InterfaceC21213117t8.class), this, 0), new ServiceDescriptor(C1641740siP.class, SetsKt__SetsKt.emptySet(), this, 1), new ServiceDescriptor(C21127317fI.class, SetsKt__SetsKt.emptySet(), this, 2), new ServiceDescriptor(C21142517hk.class, SetsKt__SetsKt.emptySet(), this, 3), new ServiceDescriptor(C21128117fQ.class, SetsKt__SetsKt.emptySet(), this, 4), new ServiceDescriptor(C21058717Mg.class, Collections.singleton(InterfaceC1648060ssb.class), this, 5), new ServiceDescriptor(C21206717s6.class, Collections.singleton(InterfaceC21207317sC.class), this, 6), new ServiceDescriptor(C1641720siN.class, SetsKt__SetsKt.emptySet(), this, 7), new ServiceDescriptor(C21224717v0.class, Collections.singleton(InterfaceC21226017vD.class), this, 8), new ServiceDescriptor(C21224817v1.class, Collections.singleton(InterfaceC21227217vP.class), this, 9), new ServiceDescriptor(C21225017v3.class, Collections.singleton(InterfaceC212582180z.class), this, 10), new ServiceDescriptor(C21224917v2.class, Collections.singleton(InterfaceC21227117vO.class), this, 11), new ServiceDescriptor(C21224017ut.class, Collections.singleton(InterfaceC21226817vL.class), this, 12), new ServiceDescriptor(C21223417un.class, Collections.singleton(InterfaceC21226917vM.class), this, 13), new ServiceDescriptor(C1639500sen.class, Collections.singleton(InterfaceC1639520sep.class), this, 14), new ServiceDescriptor(C21225417v7.class, SetsKt__SetsKt.emptySet(), this, 15), new ServiceDescriptor(C21222517ue.class, Collections.singleton(InterfaceC21225517v8.class), this, 16), new ServiceDescriptor(C21222417ud.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21225217v5.class, InterfaceC21225117v4.class}), this, 17), new ServiceDescriptor(C21222017uZ.class, Collections.singleton(InterfaceC21225317v6.class), this, 18), new ServiceDescriptor(C21224517uy.class, SetsKt__SetsKt.emptySet(), this, 19), new ServiceDescriptor(C21126417f9.class, SetsKt__SetsKt.emptySet(), this, 20), new ServiceDescriptor(C21222317uc.class, SetsKt__SetsKt.emptySet(), this, 21), new ServiceDescriptor(C21222717ug.class, Collections.singleton(InterfaceC1651690syS.class), this, 22), new ServiceDescriptor(C21222917ui.class, Collections.singleton(InterfaceC21226117vE.class), this, 23), new ServiceDescriptor(C212572180p.class, SetsKt__SetsKt.emptySet(), this, 24), new ServiceDescriptor(C1641450shw.class, Collections.singleton(InterfaceC212580180x.class), this, 25), new ServiceDescriptor(C21222817uh.class, Collections.singleton(C21222817uh.class), this, 26), new ServiceDescriptor(C21223217ul.class, SetsKt__SetsKt.emptySet(), this, 27), new ServiceDescriptor(C21222217ub.class, SetsKt__SetsKt.emptySet(), this, 28), new ServiceDescriptor(C21142617hl.class, SetsKt__SetsKt.emptySet(), this, 29), new ServiceDescriptor(C21223117uk.class, SetsKt__SetsKt.emptySet(), this, 30), new ServiceDescriptor(C1641550si6.class, SetsKt__SetsKt.emptySet(), this, 31), new ServiceDescriptor(C21224217uv.class, SetsKt__SetsKt.emptySet(), this, 32), new ServiceDescriptor(C21224317uw.class, SetsKt__SetsKt.emptySet(), this, 33), new ServiceDescriptor(C21224617uz.class, SetsKt__SetsKt.emptySet(), this, 34), new ServiceDescriptor(C21225917vC.class, SetsKt__SetsKt.emptySet(), this, 35), new ServiceDescriptor(C21221817uX.class, SetsKt__SetsKt.emptySet(), this, 36), new ServiceDescriptor(C1651210sxg.class, SetsKt__SetsKt.emptySet(), this, 37), new ServiceDescriptor(C21221917uY.class, SetsKt__SetsKt.emptySet(), this, 38), new ServiceDescriptor(C21207117sA.class, SetsKt__SetsKt.emptySet(), this, 39), new ServiceDescriptor(C21222617uf.class, SetsKt__SetsKt.emptySet(), this, 40), new ServiceDescriptor(C21221517uU.class, Collections.singleton(InterfaceC1651680syR.class), this, 41), new ServiceDescriptor(C21222117ua.class, Collections.singleton(InterfaceC1651060sxR.class), this, 42), new ServiceDescriptor(C1651180sxd.class, Collections.singleton(InterfaceC1651200sxf.class), this, 43), new ServiceDescriptor(C21150217iz.class, Collections.singleton(InterfaceC1648420stB.class), this, 44), new ServiceDescriptor(C21207417sD.class, Collections.singleton(InterfaceC21185417of.class), this, 45), new ServiceDescriptor(C21221717uW.class, SetsKt__SetsKt.setOf((Object[]) new Class[]{InterfaceC21199917r0.class, InterfaceC1643780slh.class}), this, 46)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{RevenueGlobalScope.class, RevenueInstanceScope.class, GiftScope.class, VSGiftPanelScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, RevenueGlobalScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5]});
        }
        if (Intrinsics.areEqual(scopeCls, RevenueInstanceScope.class)) {
            return Collections.singletonList(this.LIZ[6]);
        }
        if (Intrinsics.areEqual(scopeCls, GiftScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr2 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr2[7], serviceDescriptorArr2[8], serviceDescriptorArr2[9], serviceDescriptorArr2[10], serviceDescriptorArr2[11], serviceDescriptorArr2[12], serviceDescriptorArr2[13], serviceDescriptorArr2[14], serviceDescriptorArr2[15], serviceDescriptorArr2[16], serviceDescriptorArr2[17], serviceDescriptorArr2[18], serviceDescriptorArr2[19], serviceDescriptorArr2[20], serviceDescriptorArr2[21], serviceDescriptorArr2[22], serviceDescriptorArr2[23], serviceDescriptorArr2[24], serviceDescriptorArr2[25], serviceDescriptorArr2[26], serviceDescriptorArr2[27], serviceDescriptorArr2[28], serviceDescriptorArr2[29], serviceDescriptorArr2[30], serviceDescriptorArr2[31], serviceDescriptorArr2[32], serviceDescriptorArr2[33]});
        }
        if (Intrinsics.areEqual(scopeCls, VSGiftPanelScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr3 = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr3[34], serviceDescriptorArr3[35], serviceDescriptorArr3[36], serviceDescriptorArr3[37], serviceDescriptorArr3[38], serviceDescriptorArr3[39], serviceDescriptorArr3[40], serviceDescriptorArr3[41], serviceDescriptorArr3[42], serviceDescriptorArr3[43], serviceDescriptorArr3[44], serviceDescriptorArr3[45], serviceDescriptorArr3[46]});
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
                return new C21213917tG();
            case 1:
                return new C1641740siP((C21127317fI) C17W8.LIZJ(context, C21127317fI.class, "resourceRecordService"), (InterfaceC1641570si8) C17W8.LIZJ(context, InterfaceC1641570si8.class, "assetsService"), (C21128117fQ) C17W8.LIZJ(context, C21128117fQ.class, "resourceFileCacheService"));
            case 2:
                return new C21127317fI((C21128117fQ) C17W8.LIZJ(context, C21128117fQ.class, "fileCacheService"), (InterfaceC21128017fP) C17W8.LIZJ(context, InterfaceC21128017fP.class, "hostFileService"));
            case 3:
                return new C21142517hk();
            case 4:
                return new C21128117fQ();
            case 5:
                return new C21058717Mg((INetworkService) C17W8.LIZJ(context, INetworkService.class, "networkService"));
            case 6:
                return new C21206717s6((InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"));
            case 7:
                return new C1641720siN((C21127317fI) C17W8.LIZJ(context, C21127317fI.class, "recordService"), (C1641740siP) C17W8.LIZJ(context, C1641740siP.class, "assetCleanGlobalManageService"), (InterfaceC1641570si8) C17W8.LIZJ(context, InterfaceC1641570si8.class, "assetsService"));
            case 8:
                return new C21224717v0();
            case 9:
                return new C21224817v1();
            case 10:
                return new C21225017v3();
            case 11:
                return new C21224917v2();
            case 12:
                return new C21224017ut((InterfaceC1639520sep) C17W8.LIZJ(context, InterfaceC1639520sep.class, "kmpInRoomService"));
            case 13:
                return new C21223417un((InterfaceC21225117v4) C17W8.LIZJ(context, InterfaceC21225117v4.class, "giftDetailRepository"));
            case 14:
                return new C1639500sen();
            case 15:
                return new C07VH() { // from class: X.17v7
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }
                };
            case 16:
                return new C21222517ue((InterfaceC1651140sxZ) C17W8.LIZJ(context, InterfaceC1651140sxZ.class, "giftExtraDataStore"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"));
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new C21222417ud((InterfaceC21227017vN) C17W8.LIZJ(context, InterfaceC21227017vN.class, "giftListDao"), (InterfaceC21225717vA) C17W8.LIZJ(context, InterfaceC21225717vA.class, "giftListRemoteDataSource"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomService"), (InterfaceC21223717uq) C17W8.LIZJ(context, InterfaceC21223717uq.class, "logService"));
            case 18:
                return new C21222017uZ((InterfaceC21225817vB) C17W8.LIZJ(context, InterfaceC21225817vB.class, "propListRemoteDataSource"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"));
            case 19:
                return new C21224517uy((C21126417f9) C17W8.LIZJ(context, C21126417f9.class, "redPacketPlugin"));
            case 20:
                return new C21126417f9((InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (InterfaceC21124817et) C17W8.LIZJ(context, InterfaceC21124817et.class, "routerService"));
            case 21:
                return new C21222317uc((InterfaceC21225517v8) C17W8.LIZJ(context, InterfaceC21225517v8.class, "extraRepository"), (InterfaceC21223717uq) C17W8.LIZJ(context, InterfaceC21223717uq.class, "logService"));
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new C21222717ug((InterfaceC21223517uo) C17W8.LIZJ(context, InterfaceC21223517uo.class, "sendGiftService"), (C21222817uh) C17W8.LIZJ(context, C21222817uh.class, "bigGiftComboDialogService"), (InterfaceC21223717uq) C17W8.LIZJ(context, InterfaceC21223717uq.class, "logService"));
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new C21222917ui((GiftScope) C17W8.LIZJ(context, GiftScope.class, "scope"), ((GiftScope) C17W8.LIZJ(context, GiftScope.class, "context")).getContext(), (InterfaceC21225517v8) C17W8.LIZJ(context, InterfaceC21225517v8.class, "giftExtraRepository"), (InterfaceC21226017vD) C17W8.LIZJ(context, InterfaceC21226017vD.class, "giftDialogService"));
            case 24:
                return new C212572180p((InterfaceC1641570si8) C17W8.LIZJ(context, InterfaceC1641570si8.class, "assetService"), (InterfaceC212582180z) C17W8.LIZJ(context, InterfaceC212582180z.class, "mp4EffectPlayService"), (InterfaceC212580180x) C17W8.LIZJ(context, InterfaceC212580180x.class, "lynxEffectPlayService"), (InterfaceC1639520sep) C17W8.LIZJ(context, InterfaceC1639520sep.class, "kmpInRoomService"));
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new C1641450shw((InterfaceC20969616ux) C17W8.LIZJ(context, InterfaceC20969616ux.class, "lynxCardService"), (InterfaceC1641570si8) C17W8.LIZJ(context, InterfaceC1641570si8.class, "assetService"));
            case 26:
                return new C21222817uh(((GiftScope) C17W8.LIZJ(context, GiftScope.class, "context")).getContext(), (InterfaceC21225117v4) C17W8.LIZJ(context, InterfaceC21225117v4.class, "giftDetailRepository"));
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new C21223217ul((C21222417ud) C17W8.LIZJ(context, C21222417ud.class, "listRoomRepository"), (InterfaceC21225117v4) C17W8.LIZJ(context, InterfaceC21225117v4.class, "giftDetailRepository"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"));
            case 28:
                final InterfaceC1641570si8 interfaceC1641570si8 = (InterfaceC1641570si8) C17W8.LIZJ(context, InterfaceC1641570si8.class, "assetService");
                final InterfaceC1641590siA interfaceC1641590siA = (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService");
                final C212572180p c212572180p = (C212572180p) C17W8.LIZJ(context, C212572180p.class, "effectMessageService");
                final C21223117uk c21223117uk = (C21223117uk) C17W8.LIZJ(context, C21223117uk.class, "messageInterceptService");
                final InterfaceC21227217vP interfaceC21227217vP = (InterfaceC21227217vP) C17W8.LIZJ(context, InterfaceC21227217vP.class, "trayMessageService");
                final InterfaceC21223717uq interfaceC21223717uq = (InterfaceC21223717uq) C17W8.LIZJ(context, InterfaceC21223717uq.class, "logService");
                final InterfaceC21225117v4 interfaceC21225117v4 = (InterfaceC21225117v4) C17W8.LIZJ(context, InterfaceC21225117v4.class, "giftDetailRepository");
                final InterfaceC1636450sZs interfaceC1636450sZs = (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "coreRoomDataService");
                return new C07VH(interfaceC1641570si8, interfaceC1641590siA, c212572180p, c21223117uk, interfaceC21227217vP, interfaceC21223717uq, interfaceC21225117v4, interfaceC1636450sZs) { // from class: X.17ub
                    public final InterfaceC1641570si8 a;
                    public final InterfaceC1641590siA b;
                    public final InterfaceC21227217vP c;
                    public final InterfaceC21223717uq d;
                    public final InterfaceC21225117v4 e;
                    public final InterfaceC1636450sZs f;
                    public final CompositeDisposable g;
                    public final Map<String, List<Object>> h;

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                        this.g.clear();
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1641570si8, "assetService");
                        Intrinsics.checkNotNullParameter(interfaceC1641590siA, "messageService");
                        Intrinsics.checkNotNullParameter(c212572180p, "effectMessageService");
                        Intrinsics.checkNotNullParameter(c21223117uk, "messageInterceptService");
                        Intrinsics.checkNotNullParameter(interfaceC21227217vP, "trayMessageService");
                        Intrinsics.checkNotNullParameter(interfaceC21223717uq, "logService");
                        Intrinsics.checkNotNullParameter(interfaceC21225117v4, "giftDetailRepository");
                        Intrinsics.checkNotNullParameter(interfaceC1636450sZs, "coreRoomDataService");
                        this.a = interfaceC1641570si8;
                        this.b = interfaceC1641590siA;
                        this.c = interfaceC21227217vP;
                        this.d = interfaceC21223717uq;
                        this.e = interfaceC21225117v4;
                        this.f = interfaceC1636450sZs;
                        this.g = new CompositeDisposable();
                        this.h = new LinkedHashMap();
                    }
                };
            case 29:
                final InterfaceC1641570si8 interfaceC1641570si82 = (InterfaceC1641570si8) C17W8.LIZJ(context, InterfaceC1641570si8.class, "assetService");
                final InterfaceC1636450sZs interfaceC1636450sZs2 = (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomService");
                final InterfaceC21225217v5 interfaceC21225217v5 = (InterfaceC21225217v5) C17W8.LIZJ(context, InterfaceC21225217v5.class, "giftListRoomRepository");
                return new C07VH(interfaceC1641570si82, interfaceC1636450sZs2, interfaceC21225217v5) { // from class: X.17hl
                    public final InterfaceC1641570si8 a;
                    public final InterfaceC1636450sZs b;
                    public final InterfaceC21225217v5 c;
                    public final Lazy d;

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC1641570si82, "assetService");
                        Intrinsics.checkNotNullParameter(interfaceC1636450sZs2, "roomService");
                        Intrinsics.checkNotNullParameter(interfaceC21225217v5, "giftListRoomRepository");
                        this.a = interfaceC1641570si82;
                        this.b = interfaceC1636450sZs2;
                        this.c = interfaceC21225217v5;
                        this.d = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(163));
                    }
                };
            case 30:
                final C21224317uw c21224317uw = (C21224317uw) C17W8.LIZJ(context, C21224317uw.class, "localInterceptor");
                final C21224217uv c21224217uv = (C21224217uv) C17W8.LIZJ(context, C21224217uv.class, "giftInterceptor");
                final C1641550si6 c1641550si6 = (C1641550si6) C17W8.LIZJ(context, C1641550si6.class, "assetInterceptor");
                return new C07VH(c21224317uw, c21224217uv, c1641550si6) { // from class: X.17uk
                    public final C21224317uw a;
                    public final C21224217uv b;
                    public final C1641550si6 c;
                    public final List<Object> d;

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    @Override // X.C07VH
                    public final void onStart() {
                        ArrayList arrayList = (ArrayList) this.d;
                        arrayList.add(this.a);
                        arrayList.add(this.b);
                        arrayList.add(this.c);
                    }

                    {
                        Intrinsics.checkNotNullParameter(c21224317uw, "localInterceptor");
                        Intrinsics.checkNotNullParameter(c21224217uv, "giftInterceptor");
                        Intrinsics.checkNotNullParameter(c1641550si6, "assetInterceptor");
                        this.a = c21224317uw;
                        this.b = c21224217uv;
                        this.c = c1641550si6;
                        this.d = new ArrayList();
                    }
                };
            case 31:
                return new C1641550si6((InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (InterfaceC1641570si8) C17W8.LIZJ(context, InterfaceC1641570si8.class, "assetService"), (InterfaceC1641590siA) C17W8.LIZJ(context, InterfaceC1641590siA.class, "messageService"));
            case 32:
                final InterfaceC21225117v4 interfaceC21225117v42 = (InterfaceC21225117v4) C17W8.LIZJ(context, InterfaceC21225117v4.class, "giftDetailRepository");
                return new C07VH(interfaceC21225117v42) { // from class: X.17uv
                    public final InterfaceC21225117v4 a;

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC21225117v42, "giftDetailRepository");
                        this.a = interfaceC21225117v42;
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                final C17PT c17pt = (C17PT) C17W8.LIZJ(context, C17PT.class, "revUserService");
                return new C07VH(c17pt) { // from class: X.17uw
                    public final C17PT a;

                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    {
                        Intrinsics.checkNotNullParameter(c17pt, "revUserService");
                        this.a = c17pt;
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                final InterfaceC21225517v8 interfaceC21225517v8 = (InterfaceC21225517v8) C17W8.LIZJ(context, InterfaceC21225517v8.class, "giftExtraRepository");
                return new C07VH(interfaceC21225517v8) { // from class: X.17uz
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }

                    {
                        Intrinsics.checkNotNullParameter(interfaceC21225517v8, "giftExtraRepository");
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return new C07VH() { // from class: X.17vC
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new C21221817uX((InterfaceC21223517uo) C17W8.LIZJ(context, InterfaceC21223517uo.class, "sendGiftService"), (C21222617uf) C17W8.LIZJ(context, C21222617uf.class, "giftRechargeDataStore"), (C21221917uY) C17W8.LIZJ(context, C21221917uY.class, "giftListShowDataStore"), ((VSGiftPanelScope) C17W8.LIZJ(context, VSGiftPanelScope.class, "giftLocationInfo")).getLocationInfo(), (C21223217ul) C17W8.LIZJ(context, C21223217ul.class, "logService"), (C21222417ud) C17W8.LIZJ(context, C21222417ud.class, "giftListRoomRepository"), (C21222517ue) C17W8.LIZJ(context, C21222517ue.class, "giftExtraRepository"));
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new C07VH() { // from class: X.0sxg
                    @Override // X.C07VH
                    public final void onStart() {
                    }

                    @Override // X.C07VH
                    public final void onStop() {
                    }
                };
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new C21221917uY((InterfaceC21225217v5) C17W8.LIZJ(context, InterfaceC21225217v5.class, "giftListRepository"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "coreRoomDataService"), (InterfaceC21150317j0) C17W8.LIZJ(context, InterfaceC21150317j0.class, "walletService"), (InterfaceC21223717uq) C17W8.LIZJ(context, InterfaceC21223717uq.class, "logService"), ((VSGiftPanelScope) C17W8.LIZJ(context, VSGiftPanelScope.class, "giftLocationInfo")).getLocationInfo(), (InterfaceC1641570si8) C17W8.LIZJ(context, InterfaceC1641570si8.class, "assetService"), (InterfaceC21225317v6) C17W8.LIZJ(context, InterfaceC21225317v6.class, "propListRoomRepository"));
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new C21207117sA((InterfaceC21207317sC) C17W8.LIZJ(context, InterfaceC21207317sC.class, "profitService"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"));
            case 40:
                return new C21222617uf((InterfaceC21150317j0) C17W8.LIZJ(context, InterfaceC21150317j0.class, "walletService"));
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new C21221517uU((C21221817uX) C17W8.LIZJ(context, C21221817uX.class, "giftDialogOperationDataStore"), (C21221917uY) C17W8.LIZJ(context, C21221917uY.class, "giftListShowDataStore"), (InterfaceC21223517uo) C17W8.LIZJ(context, InterfaceC21223517uo.class, "sendGiftService"), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "coreRoomDataService"), (C21222617uf) C17W8.LIZJ(context, C21222617uf.class, "giftRechargeDataStore"), (C21224617uz) C17W8.LIZJ(context, C21224617uz.class, "giftBuffCardDataStore"), (InterfaceC21124717es) C17W8.LIZJ(context, InterfaceC21124717es.class, "routerService"), (InterfaceC1643240skp) C17W8.LIZJ(context, InterfaceC1643240skp.class, "toastService"), (InterfaceC21226117vE) C17W8.LIZJ(context, InterfaceC21226117vE.class, "openGiftDialogService"), (InterfaceC21207317sC) C17W8.LIZJ(context, InterfaceC21207317sC.class, "profitService"), (InterfaceC21225117v4) C17W8.LIZJ(context, InterfaceC21225117v4.class, "giftDetailRepository"), (C21222317uc) C17W8.LIZJ(context, C21222317uc.class, "extraDataStore"), (InterfaceC21223717uq) C17W8.LIZJ(context, InterfaceC21223717uq.class, "logService"), (C21224517uy) C17W8.LIZJ(context, C21224517uy.class, "giftSendInterceptorService"), (C21222017uZ) C17W8.LIZJ(context, C21222017uZ.class, "propListRoomRepository"), (C21222817uh) C17W8.LIZJ(context, C21222817uh.class, "bigGiftComboDialogService"));
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new C21222117ua((C21222317uc) C17W8.LIZJ(context, C21222317uc.class, "giftExtraDataStore"));
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return new C1651180sxd((C1651210sxg) C17W8.LIZJ(context, C1651210sxg.class, "groupCardDataStore"));
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return new C21150217iz((InterfaceC21150317j0) C17W8.LIZJ(context, InterfaceC21150317j0.class, "walletService"));
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return new C21207417sD((C21207117sA) C17W8.LIZJ(context, C21207117sA.class, "profitDataStore"));
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                VSGiftPanelScope vSGiftPanelScope = (VSGiftPanelScope) C17W8.LIZJ(context, VSGiftPanelScope.class, "openVsPanelParams");
                return new C21221717uW((C21221817uX) C17W8.LIZJ(context, C21221817uX.class, "giftDialogOperationDataStore"), (C21221917uY) C17W8.LIZJ(context, C21221917uY.class, "giftListShowDataStore"), (C21222617uf) C17W8.LIZJ(context, C21222617uf.class, "giftRechargeDataStore"), (C21222417ud) C17W8.LIZJ(context, C21222417ud.class, "giftListRoomRepository"), vSGiftPanelScope.getOpenParams(), vSGiftPanelScope.getLocationInfo(), (InterfaceC1636450sZs) C17W8.LIZJ(context, InterfaceC1636450sZs.class, "roomDataService"), (C21222317uc) C17W8.LIZJ(context, C21222317uc.class, "extraDataStore"), (C21207117sA) C17W8.LIZJ(context, C21207117sA.class, "profitDataStore"));
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
