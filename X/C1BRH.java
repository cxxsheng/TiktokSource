package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.homepage.land.router.HomePageRouteServiceImpl;
import com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import java.util.List;
import kotlin.Deprecated;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BRH, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BRH implements IHomePageRouteService {
    public static final C1BRH LIZIZ = new C1BRH();
    public final /* synthetic */ IHomePageRouteService LIZ = HomePageRouteServiceImpl.LJIIIIZZ();

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final List<IRouteListener> LIZ() {
        return this.LIZ.LIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final Class<? extends C1BSI> LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final boolean LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final C20199513u2 LIZLLL() {
        return this.LIZ.LIZLLL();
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final C1BRG LJ(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        return this.LIZ.LJ(activity);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final void LJFF(LifecycleOwner lifecycleOwner, IRouteListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.LJFF(lifecycleOwner, listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final void LJI(boolean z) {
        this.LIZ.LJI(z);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final void LJII(String str, C20199513u2 c20199513u2) {
        this.LIZ.LJII(str, c20199513u2);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    @Deprecated(message = "use @addRouteListener(LifecycleOwner, IRouteListener)")
    public final void addRouteListener(IRouteListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.addRouteListener(listener);
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final Bundle getRouteParams() {
        return this.LIZ.getRouteParams();
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.router.IHomePageRouteService
    public final void removeRouteListener(IRouteListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.LIZ.removeRouteListener(listener);
    }
}
