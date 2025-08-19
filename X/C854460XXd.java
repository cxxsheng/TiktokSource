package X;

import android.view.View;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService;
import com.ss.android.ugc.aweme.homepage.controller.service.HomePageControllerService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XXd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C854460XXd implements IHomePageControllerService {
    public static final C854460XXd LIZIZ = new C854460XXd();
    public final /* synthetic */ IHomePageControllerService LIZ;

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final int LIZ(boolean z) {
        return this.LIZ.LIZ(z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final View LIZIZ(C0XXG<C0XX8> c0xxg, boolean z, int i) {
        return this.LIZ.LIZIZ(c0xxg, z, i);
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final <T> C0XXG<T> LIZJ(String moduleUIType, C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(moduleUIType, "moduleUIType");
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        return this.LIZ.LIZJ(moduleUIType, cContext);
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final void LIZLLL(C0XXG<C0XX8> c0xxg, boolean z, String newTitle) {
        Intrinsics.checkNotNullParameter(newTitle, "newTitle");
        this.LIZ.LIZLLL(c0xxg, z, newTitle);
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final boolean LJ() {
        return this.LIZ.LJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final <T> C0XXG<T> LJFF(String moduleUIType, C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(moduleUIType, "moduleUIType");
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        return this.LIZ.LJFF(moduleUIType, cContext);
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final boolean LJI() {
        return this.LIZ.LJI();
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final void LJII(FragmentActivity activity, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LJII(activity, observer);
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final <T> C0XXG<T> LJIIIIZZ(String moduleUIType, C0XX2 cContext) {
        Intrinsics.checkNotNullParameter(moduleUIType, "moduleUIType");
        Intrinsics.checkNotNullParameter(cContext, "cContext");
        return this.LIZ.LJIIIIZZ(moduleUIType, cContext);
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final boolean LJIIIZ() {
        return this.LIZ.LJIIIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final void LJIIJ(FragmentActivity activity, Observer<Boolean> observer) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZ.LJIIJ(activity, observer);
    }

    @Override // com.ss.android.ugc.aweme.homepage.controller.IHomePageControllerService
    public final boolean LJIIJJI() {
        return this.LIZ.LJIIJJI();
    }

    public C854460XXd() {
        IHomePageControllerService iHomePageControllerServiceLJIIL;
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IHomePageControllerService.class, false);
        if (serviceFromMap != null) {
            iHomePageControllerServiceLJIIL = (IHomePageControllerService) serviceFromMap;
        } else {
            iHomePageControllerServiceLJIIL = HomePageControllerService.LJIIL();
        }
        this.LIZ = iHomePageControllerServiceLJIIL;
    }
}
