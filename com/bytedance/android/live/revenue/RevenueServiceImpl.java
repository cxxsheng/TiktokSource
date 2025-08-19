package com.bytedance.android.live.revenue;

import X.C17MP;
import X.InterfaceC1428520nAV;
import X.InterfaceC1610406Cd;
import X.InterfaceC1935207bH;
import X.InterfaceC1936107bQ;
import X.InterfaceC921420Zyb;
import com.bytedance.android.live.core.scope.LiveRoomScope;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public class RevenueServiceImpl implements IRevenueService, ILiveRevenueService {
    public final Lazy hybridService$delegate;
    public final Lazy roomRequestService$delegate;
    public final Lazy widgetService$delegate;

    @Override // com.bytedance.android.live.revenue.ILiveRevenueService
    public InterfaceC1935207bH createLiveRoomInstance() {
        return new InterfaceC1935207bH() { // from class: X.0swj
            public final LiveRoomScope LIZ;
            public final C1634670sX0 LIZIZ;

            @Override // X.InterfaceC1935207bH
            public final InterfaceC1936207bR LIZ() {
                return this.LIZIZ;
            }

            @Override // X.InterfaceC1935207bH
            public final LiveRoomScope LIZLLL() {
                return this.LIZ;
            }

            @Override // X.InterfaceC1935207bH
            public final void start() {
                C21234017wV.LIZ(this.LIZ);
            }

            @Override // X.InterfaceC1935207bH
            public final void stop() {
                C21234017wV.LIZJ(this.LIZ);
                ((LinkedHashMap) this.LIZIZ.LIZ).clear();
            }

            {
                LiveRoomScope.__ScopeImpl __scopeimpl = new LiveRoomScope.__ScopeImpl(RevenueGlobalScope.Companion);
                __scopeimpl.setRoomInstance(this);
                __scopeimpl.__buildScope();
                this.LIZ = __scopeimpl;
                this.LIZIZ = new C1634670sX0();
            }
        };
    }

    @Override // com.bytedance.android.live.revenue.ILiveRevenueService
    public InterfaceC1428520nAV getHybridService() {
        return (InterfaceC1428520nAV) this.hybridService$delegate.getValue();
    }

    @Override // com.bytedance.android.live.revenue.ILiveRevenueService
    public InterfaceC921420Zyb getRoomRequestService() {
        return (InterfaceC921420Zyb) this.roomRequestService$delegate.getValue();
    }

    @Override // com.bytedance.android.live.revenue.ILiveRevenueService
    public InterfaceC1610406Cd getWidgetService() {
        return (InterfaceC1610406Cd) this.widgetService$delegate.getValue();
    }

    public RevenueServiceImpl() {
        LiveInitAssistant liveInitAssistant = LiveInitAssistant.INSTANCE;
        liveInitAssistant.markTimeStart("revenue_service_init_duration");
        liveInitAssistant.getClass();
        if (!LiveInitAssistant.LJII.LIZIZ) {
            RevenueInitializer.INSTANCE.ensureInitialized();
        }
        liveInitAssistant.markTimeEnd("revenue_service_init_duration");
        this.hybridService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(59));
        this.roomRequestService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(60));
        this.widgetService$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(61));
    }

    @Override // com.bytedance.android.live.revenue.ILiveRevenueService
    public InterfaceC1936107bQ createRevenueInstance(InterfaceC1935207bH roomInstance) {
        Intrinsics.checkNotNullParameter(roomInstance, "roomInstance");
        RevenueInitializer.INSTANCE.ensureInitialized();
        return new C17MP(roomInstance);
    }
}
