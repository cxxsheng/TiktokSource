package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.ss.android.ugc.aweme.c2feed.helper.EnterMethod;
import com.ss.android.ugc.aweme.c2recommend.landing.C2LandingExp;
import com.ss.android.ugc.aweme.c2recommend.landing.C2LandingRememberCount;
import com.ss.android.ugc.aweme.c2recommend.landing.C2LandingStore;
import com.ss.android.ugc.aweme.main.landing.LandingStrategyType;
import com.ss.android.ugc.aweme.main.landing.SplashAdAvoidType;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BLA, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BLA implements C1BSF {
    @Override // X.C1BSF
    public final void onClear() {
    }

    @Override // X.C1BSF
    public final SplashAdAvoidType LIZIZ() {
        return SplashAdAvoidType.ShowSplashAd;
    }

    @Override // X.C1BSI
    public final LandingStrategyType LJII() {
        return LandingStrategyType.C2Landing;
    }

    @Override // X.C1BSF
    public final void LIZLLL(FragmentActivity activity) {
        String method;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C788130Up6.LIZ.getClass();
        InterfaceC1146810fq8 interfaceC1146810fq8 = (InterfaceC1146810fq8) C788130Up6.LJFF(InterfaceC1146810fq8.class, activity);
        if (interfaceC1146810fq8 != null) {
            Bundle bundle = new Bundle();
            bundle.putString("tabid", "homepage_square");
            if (((Number) C2LandingExp.LIZIZ.getValue()).intValue() == 2) {
                method = EnterMethod.C2_RECOMMEND_DEFAULT_LANDING.getMethod();
            } else {
                method = EnterMethod.MEMORY_LANDING.getMethod();
            }
            bundle.putString("enter_from", method);
            bundle.putString("enter_method", method);
            bundle.putString("route_cid", "C2Landing_doLand");
            interfaceC1146810fq8.z81(bundle, activity);
            Lazy lazy = C2LandingStore.LIZ;
        }
        if (((Number) C2LandingExp.LIZIZ.getValue()).intValue() == 2) {
            Lazy lazy2 = C2LandingStore.LIZ;
            ((Keva) lazy2.getValue()).storeInt("switch_to_c2_count", ((Keva) lazy2.getValue()).getInt("switch_to_c2_count", 0) + 1);
        }
    }

    @Override // X.C1BSI
    public final String LIZ(IBootLandingService landingService, C1DEZ c1dez) {
        Intrinsics.checkNotNullParameter(landingService, "landingService");
        int iIntValue = ((Number) C2LandingExp.LIZIZ.getValue()).intValue();
        if (!((Boolean) C2LandingExp.LIZ.getValue()).booleanValue()) {
            return null;
        }
        if (iIntValue == 1) {
            if (((Keva) C2LandingStore.LIZ.getValue()).getBoolean("switch_to_c2", false)) {
                return "C2_TAB_LANDING_SCHEMA";
            }
        } else if (iIntValue == 2 && ((Keva) C2LandingStore.LIZ.getValue()).getInt("switch_to_c2_count", 0) < ((Number) C2LandingRememberCount.LIZ.getValue()).intValue()) {
            return "C2_TAB_LANDING_SCHEMA";
        }
        return null;
    }
}
