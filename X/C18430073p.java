package X;

import androidx.core.view.MotionEventCompat;
import com.bytedance.android.livesdk.chatroom.replay_api.service.VSApplicationScope;
import com.bytedance.android.livesdk.chatroom.vs_host.business.VSCastScreenService;
import com.bytedance.android.livesdk.chatroom.vs_host.business.VSEventService;
import com.bytedance.android.livesdk.chatroom.vs_host.foundation.VSHybridService;
import com.bytedance.android.livesdk.chatroom.vs_host.foundation.VSUserService;
import com.bytedance.android.livesdk.chatroom.vs_host.impl.VSInjectLiveEggService;
import com.bytedance.android.livesdk.chatroom.vs_host.impl.VSInteractiveService;
import com.bytedance.android.livesdk.chatroom.vs_host.impl.VSLoggerService;
import com.bytedance.android.livesdk.vs.model.VSDataCenterScope;
import com.bytedance.android.scope.internal.ModuleManifest;
import com.bytedance.android.scope.internal.ServiceDescriptor;
import com.bytedance.android.scope.internal.ServiceFactory;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.experiment.GsonReflectExperiment;
import java.util.Collection;
import java.util.Collections;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.073p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C18430073p implements ModuleManifest, ServiceFactory {
    public static final C18430073p LIZIZ = new C18430073p();
    public final ServiceDescriptor[] LIZ = {new ServiceDescriptor(C07R1.class, Collections.singleton(InterfaceC1733006jl.class), this, 0), new ServiceDescriptor(VSCastScreenService.class, Collections.singleton(InterfaceC1715206gt.class), this, 1), new ServiceDescriptor(C2347571GoC.class, Collections.singleton(InterfaceC1721406ht.class), this, 2), new ServiceDescriptor(C1930607aX.class, Collections.singleton(InterfaceC18357070u.class), this, 3), new ServiceDescriptor(C1628206Iz.class, Collections.singleton(InterfaceC1627506Is.class), this, 4), new ServiceDescriptor(C1583970rDE.class, Collections.singleton(InterfaceC1899607Pj.class), this, 5), new ServiceDescriptor(VSEventService.class, Collections.singleton(InterfaceC1731706jY.class), this, 6), new ServiceDescriptor(C1695406dh.class, Collections.singleton(InterfaceC1706306fS.class), this, 7), new ServiceDescriptor(C18439073y.class, Collections.singleton(C06Z0.class), this, 8), new ServiceDescriptor(C06XJ.class, Collections.singleton(C071F.class), this, 9), new ServiceDescriptor(C18437073w.class, Collections.singleton(AnonymousClass0716.class), this, 10), new ServiceDescriptor(C18340070d.class, Collections.singleton(C070T.class), this, 11), new ServiceDescriptor(C077B.class, Collections.singleton(C070I.class), this, 12), new ServiceDescriptor(C07G2.class, Collections.singleton(InterfaceC1736606kL.class), this, 13), new ServiceDescriptor(C074I.class, Collections.singleton(C070E.class), this, 14), new ServiceDescriptor(C18436073v.class, Collections.singleton(InterfaceC1741506l8.class), this, 15), new ServiceDescriptor(C1805306vQ.class, Collections.singleton(InterfaceC1712106gO.class), this, 16), new ServiceDescriptor(C1875707Ge.class, Collections.singleton(InterfaceC1884007Jj.class), this, 17), new ServiceDescriptor(C1615606Ed.class, Collections.singleton(C06JR.class), this, 18), new ServiceDescriptor(C927550a8U.class, Collections.singleton(InterfaceC18371071i.class), this, 19), new ServiceDescriptor(C940860aTx.class, Collections.singleton(InterfaceC18480075n.class), this, 20), new ServiceDescriptor(VSHybridService.class, Collections.singleton(InterfaceC18425073k.class), this, 21), new ServiceDescriptor(AnonymousClass0749.class, Collections.singleton(C074B.class), this, 22), new ServiceDescriptor(C1461750o26.class, Collections.singleton(AnonymousClass0756.class), this, 23), new ServiceDescriptor(C274060Aht.class, Collections.singleton(C071A.class), this, 24), new ServiceDescriptor(C1727806iv.class, Collections.singleton(InterfaceC1727606it.class), this, 25), new ServiceDescriptor(C277000Amd.class, Collections.singleton(InterfaceC18360070x.class), this, 26), new ServiceDescriptor(AnonymousClass0740.class, Collections.singleton(InterfaceC18417073c.class), this, 27), new ServiceDescriptor(C1951007dp.class, Collections.singleton(InterfaceC18422073h.class), this, 28), new ServiceDescriptor(C18431073q.class, Collections.singleton(InterfaceC18421073g.class), this, 29), new ServiceDescriptor(VSUserService.class, Collections.singleton(InterfaceC18428073n.class), this, 30), new ServiceDescriptor(C1647506Qk.class, Collections.singleton(InterfaceC1647606Ql.class), this, 31), new ServiceDescriptor(C1578500r4P.class, Collections.singleton(C07KQ.class), this, 32), new ServiceDescriptor(C1583430rCM.class, Collections.singleton(InterfaceC1584750rEU.class), this, 33), new ServiceDescriptor(AnonymousClass0748.class, Collections.singleton(InterfaceC1884507Jo.class), this, 34), new ServiceDescriptor(C1611906Cs.class, Collections.singleton(InterfaceC1617706Ey.class), this, 35), new ServiceDescriptor(C18433073s.class, Collections.singleton(InterfaceC1607870rpm.class), this, 36), new ServiceDescriptor(VSInjectLiveEggService.class, Collections.singleton(InterfaceC1608120rqB.class), this, 37), new ServiceDescriptor(C18432073r.class, Collections.singleton(AnonymousClass0742.class), this, 38), new ServiceDescriptor(VSInteractiveService.class, Collections.singleton(InterfaceC1923107Yk.class), this, 39), new ServiceDescriptor(C18435073u.class, Collections.singleton(InterfaceC1883307Jc.class), this, 40), new ServiceDescriptor(VSLoggerService.class, Collections.singleton(InterfaceC18484075r.class), this, 41), new ServiceDescriptor(AnonymousClass0741.class, Collections.singleton(AnonymousClass0747.class), this, 42), new ServiceDescriptor(C1GLG.class, Collections.singleton(InterfaceC1958407f1.class), this, 43), new ServiceDescriptor(C1623730sFM.class, Collections.singleton(InterfaceC1767406pJ.class), this, 44), new ServiceDescriptor(C18438073x.class, Collections.singleton(C06FA.class), this, 45), new ServiceDescriptor(C18453074m.class, Collections.singleton(InterfaceC1832006zj.class), this, 46), new ServiceDescriptor(C1952907e8.class, Collections.singleton(InterfaceC1959607fD.class), this, 47), new ServiceDescriptor(C18434073t.class, Collections.singleton(AnonymousClass0745.class), this, 48), new ServiceDescriptor(C1660506Vk.class, Collections.singleton(InterfaceC1628606Jd.class), this, 49), new ServiceDescriptor(C1832306zm.class, Collections.singleton(InterfaceC1675206aR.class), this, 50), new ServiceDescriptor(C18500076h.class, Collections.singleton(C074W.class), this, 51), new ServiceDescriptor(C07JW.class, Collections.singleton(C07JV.class), this, 52)};

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<Class<? extends InterfaceC1530005s7>> getScopes() {
        return CollectionsKt__CollectionsKt.listOf((Object[]) new Class[]{VSApplicationScope.class, VSDataCenterScope.class});
    }

    @Override // com.bytedance.android.scope.internal.ModuleManifest
    public final Collection<ServiceDescriptor> getServicesInScope(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        if (Intrinsics.areEqual(scopeCls, VSApplicationScope.class)) {
            ServiceDescriptor[] serviceDescriptorArr = this.LIZ;
            return CollectionsKt__CollectionsKt.listOf((Object[]) new ServiceDescriptor[]{serviceDescriptorArr[0], serviceDescriptorArr[1], serviceDescriptorArr[2], serviceDescriptorArr[3], serviceDescriptorArr[4], serviceDescriptorArr[5], serviceDescriptorArr[6], serviceDescriptorArr[7], serviceDescriptorArr[8], serviceDescriptorArr[9], serviceDescriptorArr[10], serviceDescriptorArr[11], serviceDescriptorArr[12], serviceDescriptorArr[13], serviceDescriptorArr[14], serviceDescriptorArr[15], serviceDescriptorArr[16], serviceDescriptorArr[17], serviceDescriptorArr[18], serviceDescriptorArr[19], serviceDescriptorArr[20], serviceDescriptorArr[21], serviceDescriptorArr[22], serviceDescriptorArr[23], serviceDescriptorArr[24], serviceDescriptorArr[25], serviceDescriptorArr[26], serviceDescriptorArr[27], serviceDescriptorArr[28], serviceDescriptorArr[29], serviceDescriptorArr[30], serviceDescriptorArr[31], serviceDescriptorArr[32], serviceDescriptorArr[33], serviceDescriptorArr[34], serviceDescriptorArr[35], serviceDescriptorArr[36], serviceDescriptorArr[37], serviceDescriptorArr[38], serviceDescriptorArr[39], serviceDescriptorArr[40], serviceDescriptorArr[41], serviceDescriptorArr[42], serviceDescriptorArr[43], serviceDescriptorArr[44], serviceDescriptorArr[45], serviceDescriptorArr[46], serviceDescriptorArr[47], serviceDescriptorArr[48], serviceDescriptorArr[49], serviceDescriptorArr[50], serviceDescriptorArr[51]});
        }
        if (Intrinsics.areEqual(scopeCls, VSDataCenterScope.class)) {
            return Collections.singletonList(this.LIZ[52]);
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
                return new C07R1();
            case 1:
                return new VSCastScreenService();
            case 2:
                return new C2347571GoC();
            case 3:
                return new C1930607aX();
            case 4:
                return new C1628206Iz();
            case 5:
                return new C1583970rDE();
            case 6:
                return new VSEventService();
            case 7:
                return new C1695406dh();
            case 8:
                return new C18439073y();
            case 9:
                return new C06XJ();
            case 10:
                return new C18437073w();
            case 11:
                return new C18340070d();
            case 12:
                return new C077B();
            case 13:
                return new C07G2();
            case 14:
                return new C074I();
            case 15:
                return new C18436073v();
            case 16:
                return new C1805306vQ();
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return new C1875707Ge();
            case 18:
                return new C1615606Ed();
            case 19:
                return new C927550a8U();
            case 20:
                return new C940860aTx();
            case 21:
                return new VSHybridService();
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return new AnonymousClass0749();
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return new C1461750o26();
            case 24:
                return new C274060Aht();
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return new C1727806iv();
            case 26:
                return new C277000Amd();
            case GsonReflectExperiment.GSON_REDEX_CACHE_NEED /* 27 */:
                return new AnonymousClass0740();
            case 28:
                return new C1951007dp();
            case 29:
                return new C18431073q();
            case 30:
                return new VSUserService();
            case 31:
                return new C1647506Qk();
            case 32:
                return new C1578500r4P();
            case MotionEventCompat.AXIS_GENERIC_2 /* 33 */:
                return new C1583430rCM();
            case MotionEventCompat.AXIS_GENERIC_3 /* 34 */:
                return new AnonymousClass0748();
            case MotionEventCompat.AXIS_GENERIC_4 /* 35 */:
                return new C1611906Cs();
            case MotionEventCompat.AXIS_GENERIC_5 /* 36 */:
                return new C18433073s();
            case MotionEventCompat.AXIS_GENERIC_6 /* 37 */:
                return new VSInjectLiveEggService();
            case MotionEventCompat.AXIS_GENERIC_7 /* 38 */:
                return new C18432073r();
            case MotionEventCompat.AXIS_GENERIC_8 /* 39 */:
                return new VSInteractiveService();
            case 40:
                return new C18435073u();
            case MotionEventCompat.AXIS_GENERIC_10 /* 41 */:
                return new VSLoggerService();
            case MotionEventCompat.AXIS_GENERIC_11 /* 42 */:
                return new AnonymousClass0741();
            case MotionEventCompat.AXIS_GENERIC_12 /* 43 */:
                return new C1GLG();
            case MotionEventCompat.AXIS_GENERIC_13 /* 44 */:
                return new C1623730sFM();
            case MotionEventCompat.AXIS_GENERIC_14 /* 45 */:
                return new C18438073x();
            case MotionEventCompat.AXIS_GENERIC_15 /* 46 */:
                return new C18453074m();
            case MotionEventCompat.AXIS_GENERIC_16 /* 47 */:
                return new C1952907e8();
            case 48:
                return new C18434073t();
            case 49:
                return new C1660506Vk();
            case 50:
                return new C1832306zm();
            case 51:
                return new C18500076h();
            case 52:
                return new C07JW(((VSDataCenterScope) C17W8.LIZJ(context, VSDataCenterScope.class, "dataCenter")).getDataCenter());
            default:
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Undefined service index ");
                sb.append(serviceFactoryIndex);
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
        }
    }
}
