package X;

import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.homepage.api.IHomeDataService;
import com.ss.android.ugc.aweme.homepage.multitabs.utils.MultiTabChangeEvent;
import com.ss.android.ugc.aweme.homepage.tab.HomeDataServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BPH, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BPH implements IHomeDataService {
    public static final C1BPH LIZJ = new C1BPH();
    public final /* synthetic */ IHomeDataService LIZIZ;

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LIZ(String... tabIds) {
        Intrinsics.checkNotNullParameter(tabIds, "tabIds");
        this.LIZIZ.LIZ(tabIds);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LIZIZ(C1BJ2 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZIZ.LIZIZ(interceptor);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LIZJ(C975560bNv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.LIZJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final boolean LIZLLL() {
        return this.LIZIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJ(C975560bNv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.LJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJFF() {
        this.LIZIZ.LJFF();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJI(MultiTabChangeEvent.Reason reason) {
        this.LIZIZ.LJI(reason);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final String LJII() {
        return this.LIZIZ.LJII();
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJIIIIZZ(C21293218El requestParam) {
        Intrinsics.checkNotNullParameter(requestParam, "requestParam");
        this.LIZIZ.LJIIIIZZ(requestParam);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJIIIZ(C1BPE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.LJIIIZ(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJIIJ(C1BPE listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZIZ.LJIIJ(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void LJIIJJI(C1BJ2 interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.LIZIZ.LJIIJJI(interceptor);
    }

    @Override // com.ss.android.ugc.aweme.homepage.api.IHomeDataService
    public final void initData() {
        this.LIZIZ.initData();
    }

    public C1BPH() {
        IHomeDataService iHomeDataServiceLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomeDataService.class, false);
        if (serviceFromMap != null) {
            iHomeDataServiceLJIIL = (IHomeDataService) serviceFromMap;
        } else {
            iHomeDataServiceLJIIL = HomeDataServiceImpl.LJIIL();
        }
        this.LIZIZ = iHomeDataServiceLJIIL;
    }
}
