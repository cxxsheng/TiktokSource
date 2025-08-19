package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.pizza_impl.PizzaServiceImpl;
import com.ss.android.ugc.pizza_api.IPizzaService;
import com.ss.android.ugc.pizza_api.PzDomainName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254751D6w implements IPizzaService {
    public static final C2254751D6w LIZIZ = new C2254751D6w();
    public final /* synthetic */ IPizzaService LIZ;

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LIZ(PzDomainName domain, C1790310wa2 config) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(config, "config");
        this.LIZ.LIZ(domain, config);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final boolean LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LIZJ() {
        this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LIZLLL(String domain, InterfaceC968640bCl log) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(log, "log");
        this.LIZ.LIZLLL(domain, log);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJ() {
        this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final boolean LJFF(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        return this.LIZ.LJFF(domain);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJI(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.LIZ.LJI(domain);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJII() {
        this.LIZ.LJII();
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJIIIIZZ(Class strategyClass, String type) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(strategyClass, "strategyClass");
        this.LIZ.LJIIIIZZ(strategyClass, type);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final InterfaceC1791130wbM LJIIIZ(String domain, C1790900waz c1790900waz) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        return this.LIZ.LJIIIZ(domain, c1790900waz);
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void LJIIJ(String str) {
        this.LIZ.LJIIJ("cold_launch");
    }

    @Override // com.ss.android.ugc.pizza_api.IPizzaService
    public final void initData() {
        this.LIZ.initData();
    }

    public C2254751D6w() {
        IPizzaService iPizzaServiceLJIIJJI;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IPizzaService.class, false);
        if (serviceFromMap != null) {
            iPizzaServiceLJIIJJI = (IPizzaService) serviceFromMap;
        } else {
            iPizzaServiceLJIIJJI = PizzaServiceImpl.LJIIJJI();
        }
        this.LIZ = iPizzaServiceLJIIJJI;
    }
}
