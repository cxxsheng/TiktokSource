package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2recommend.landing.C2LandingStore;
import com.ss.android.ugc.aweme.main.landing.LandingStrategyType;
import com.ss.android.ugc.aweme.main.landing.SplashAdAvoidType;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BLB, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BLB implements C1BSF {
    @Override // X.C1BSI
    public final String LIZ(IBootLandingService landingService, C1DEZ c1dez) {
        Intrinsics.checkNotNullParameter(landingService, "landingService");
        return "C2_TAB_LANDING_SCHEMA";
    }

    @Override // X.C1BSF
    public final void onClear() {
    }

    @Override // X.C1BSF
    public final SplashAdAvoidType LIZIZ() {
        return SplashAdAvoidType.ShowSplashAd;
    }

    @Override // X.C1BSI
    public final LandingStrategyType LJII() {
        return LandingStrategyType.C2MemoryLandingOptimize;
    }

    @Override // X.C1BSF
    public final void LIZLLL(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        C788130Up6.LIZ.getClass();
        InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, activity);
        if (interfaceC1146810fq8 != null) {
            Bundle bundle = new Bundle();
            bundle.putString("tabid", "homepage_square");
            EnterMethod enterMethod = EnterMethod.MEMORY_LANDING;
            bundle.putString("enter_from", enterMethod.getMethod());
            bundle.putString("enter_method", enterMethod.getMethod());
            bundle.putString("route_cid", "C2LandingOptimizeStrategyInterceptor_doLand");
            interfaceC1146810fq8.z81(bundle, activity);
            Lazy lazy = C2LandingStore.LIZ;
        }
    }
}
