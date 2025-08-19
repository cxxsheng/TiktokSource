package X;

import com.ss.android.ugc.aweme.framework.services.ServiceManager;
import com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService;
import com.ss.android.ugc.aweme.main.landing.LandingStrategyType;
import com.ss.android.ugc.aweme.main.landing.SplashAdAvoidType;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BRF, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BRF implements C1BSF {
    public C1BRG LIZ;

    @Override // X.C1BSF
    public final SplashAdAvoidType LIZIZ() {
        return SplashAdAvoidType.DoLanding;
    }

    @Override // X.C1BSI
    public final LandingStrategyType LJII() {
        return LandingStrategyType.HTSColdBootLandingInterceptor;
    }

    @Override // X.C1BSF
    public final void onClear() {
        C1BRG c1brg = this.LIZ;
        if (c1brg != null) {
            c1brg.onClear();
        }
        this.LIZ = null;
        IAwemeHotsoonService iAwemeHotsoonService = (IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class);
        if (iAwemeHotsoonService != null) {
            iAwemeHotsoonService.LJIIJJI();
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0024  */
    @Override // X.C1BSF
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(final androidx.fragment.app.FragmentActivity r5) {
        /*
            r4 = this;
            java.lang.String r0 = "activity"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            kotlin.jvm.internal.Ref$ObjectRef r3 = new kotlin.jvm.internal.Ref$ObjectRef
            r3.<init>()
            com.ss.android.ugc.aweme.framework.services.ServiceManager r1 = com.ss.android.ugc.aweme.framework.services.ServiceManager.get()
            java.lang.Class<com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService> r0 = com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService.class
            java.lang.Object r0 = r1.getService(r0)
            com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService r0 = (com.ss.android.ugc.aweme.hotsoon.core.api.IAwemeHotsoonService) r0
            r0.LIZJ()
            java.lang.String r1 = "IFeedListType.RECOMMEND"
            r3.element = r1
            int r0 = r1.hashCode()
            switch(r0) {
                case -632559347: goto L5b;
                case -493378336: goto L5f;
                case 683426840: goto L6a;
                case 865337397: goto L75;
                default: goto L24;
            }
        L24:
            java.lang.String r2 = "homepage_hot"
        L26:
            java.util.ArrayList<java.lang.String> r0 = X.C1BQP.LIZ
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "aweme://land_tab?tabid="
            r1.append(r0)
            r1.append(r2)
            java.lang.String r0 = "&enter_method="
            r1.append(r0)
            java.lang.String r0 = "general_cold_launch"
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.String r0 = "HtsColdBootLandingInterceptor"
            java.lang.String r2 = X.C1BQP.LIZIZ(r1, r0)
            X.1BRH r0 = X.C1BRH.LIZIZ
            X.1BRG r1 = r0.LJ(r5)
            r4.LIZ = r1
            if (r1 == 0) goto L5a
            X.0cWd r0 = new X.0cWd
            r0.<init>()
            r1.LIZ(r2, r0)
        L5a:
            return
        L5b:
            r1.equals(r1)
            goto L24
        L5f:
            java.lang.String r0 = "IFeedListType.FOLLOW"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L24
            java.lang.String r2 = "homepage_follow"
            goto L26
        L6a:
            java.lang.String r0 = "IFeedListType.HOMEPAGE_TAB_LIVE"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L24
            java.lang.String r2 = "homepage_tablive"
            goto L26
        L75:
            java.lang.String r0 = "IFeedListType.HOTSOON_VIDEO"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L24
            java.lang.String r2 = "homepage_video_hotsoon"
            goto L26
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1BRF.LIZLLL(androidx.fragment.app.FragmentActivity):void");
    }

    @Override // X.C1BSI
    public final String LIZ(IBootLandingService landingService, C1DEZ c1dez) {
        Intrinsics.checkNotNullParameter(landingService, "landingService");
        ((IAwemeHotsoonService) ServiceManager.get().getService(IAwemeHotsoonService.class)).LJIIJ();
        return null;
    }
}
