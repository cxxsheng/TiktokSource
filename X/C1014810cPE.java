package X;

import com.bytedance.android.locallife.core.service.LifeServiceManager;
import com.bytedance.locallife.groupon.host.ILifeGrouponService;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.0cPE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1014810cPE {
    public static final ILifeGrouponService LIZ() {
        ConcurrentHashMap<Class<?>, Object> concurrentHashMap = LifeServiceManager.LIZ;
        ILifeGrouponService iLifeGrouponService = (ILifeGrouponService) LifeServiceManager.LIZ(ILifeGrouponService.class);
        if (iLifeGrouponService == null) {
            return new ILifeGrouponService() { // from class: X.1JI1
                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIU getGrouponWsService() {
                    return null;
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIY getGroupDebugService() {
                    return new C1JIY() { // from class: X.1JI6
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIV getGrouponAwemeService() {
                    return new C1JIV() { // from class: X.1JI2
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIW getGrouponCityUtilsService() {
                    return new C1JIW() { // from class: X.1JI3
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final InterfaceC1006800cCJ getGrouponClientAiService() {
                    return new InterfaceC1006800cCJ() { // from class: X.1JI4
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIX getGrouponConfigService() {
                    return new C1JIX() { // from class: X.1JI5
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIZ getGrouponDiamondService() {
                    return new C1JIZ() { // from class: X.1JI7
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final InterfaceC2410531JIa getGrouponDrainageService() {
                    return new InterfaceC2410531JIa() { // from class: X.1JI8
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final InterfaceC2410541JIb getGrouponEventService() {
                    return new InterfaceC2410541JIb() { // from class: X.1JI9
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final InterfaceC2410551JIc getGrouponFeedPrefService() {
                    return new InterfaceC2410551JIc() { // from class: X.1JIA
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final InterfaceC2410561JId getGrouponFeedService() {
                    return new InterfaceC2410561JId() { // from class: X.1JIB
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final InterfaceC2410521JHz getGrouponHalfScreenService() {
                    return new InterfaceC2410521JHz() { // from class: X.1JI0
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIM getGrouponHomepageService() {
                    return new C1JIM() { // from class: X.1JIC
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIO getGrouponLocationService() {
                    return new C1JIO() { // from class: X.1JID
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIP getGrouponMobService() {
                    return new C1JIP() { // from class: X.1JIE
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIN getGrouponOfflineStateMob() {
                    return new C1JIN() { // from class: X.1JIF
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIR getGrouponPerformanceService() {
                    return new C1JIR() { // from class: X.1JIG
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIS getGrouponPinTopService() {
                    return new C1JIS() { // from class: X.1JIH
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final InterfaceC1006300cBV getGrouponSearchService() {
                    return new InterfaceC1006300cBV() { // from class: X.1JII
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final InterfaceC1006310cBW getGrouponTabService() {
                    return new InterfaceC1006310cBW() { // from class: X.1JIJ
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIT getGrouponUtilsService() {
                    return new C1JIT() { // from class: X.1JIK
                    };
                }

                @Override // com.bytedance.locallife.groupon.host.ILifeGrouponService
                public final C1JIQ getUserDataCollectService() {
                    return new C1JIQ() { // from class: X.1JIL
                    };
                }
            };
        }
        return iLifeGrouponService;
    }
}
