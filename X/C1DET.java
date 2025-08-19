package X;

import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.homepage.land.interceptor.BaseGeneralLandingStrategyInterceptor;
import com.ss.android.ugc.aweme.homepage.land.router.IRouteListener;
import com.ss.android.ugc.aweme.main.landing.LandingStrategyType;
import com.ss.android.ugc.aweme.main.landing.SplashAdAvoidType;
import com.ss.android.ugc.aweme.main.landing.boot.IBootLandingService;
import com.ss.android.ugc.aweme.utils.FragmentBundleDataDelegateKt;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DET, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DET implements BaseGeneralLandingStrategyInterceptor {
    public final BaseGeneralLandingStrategyInterceptor LIZ;
    public C1DEU LIZIZ;
    public C1DEZ LIZJ;
    public String LIZLLL;

    @Override // X.C1BSF
    public final SplashAdAvoidType LIZIZ() {
        return this.LIZ.LIZIZ();
    }

    @Override // com.ss.android.ugc.aweme.homepage.land.interceptor.BaseGeneralLandingStrategyInterceptor
    public final IRouteListener LIZJ() {
        return this.LIZ.LIZJ();
    }

    @Override // X.C1BSI
    public final LandingStrategyType LJII() {
        return this.LIZ.LJII();
    }

    @Override // X.C1BSF
    public final void onClear() {
        C1DEU c1deu = this.LIZIZ;
        if (c1deu != null) {
            c1deu.onClear();
        }
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZ.onClear();
    }

    public C1DET(BaseGeneralLandingStrategyInterceptor interceptorDelegate) {
        Intrinsics.checkNotNullParameter(interceptorDelegate, "interceptorDelegate");
        this.LIZ = interceptorDelegate;
    }

    @Override // X.C1BSF
    public final void LIZLLL(final FragmentActivity activity) {
        Object obj;
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(activity, "activity");
        C1DEZ c1dez = this.LIZJ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doLand strategy: ");
        sb.append(c1dez);
        sb.append(", interceptorDelegate: ");
        sb.append(this.LIZ.LJII().getType());
        C1BSE.LIZ("BootLandingServiceImpl", StringBuilderCache.release(sb));
        if (c1dez == null) {
            C1BSE.LIZ("BootLandingServiceImpl", "doLand strategy is null");
            return;
        }
        if (!Intrinsics.areEqual(c1dez.LJ(), this.LIZ.LJII().getType())) {
            C1BSE.LIZ("BootLandingServiceImpl", "doLand strategyType not valid");
            return;
        }
        String strLIZLLL = c1dez.LIZLLL();
        if (strLIZLLL != null && strLIZLLL.length() != 0) {
            String strLJFF = c1dez.LJFF();
            if (strLJFF != null && strLJFF.length() != 0) {
                C1DEU c1deu = new C1DEU(activity);
                this.LIZIZ = c1deu;
                String tabId = c1dez.LJFF();
                Intrinsics.checkNotNull(tabId);
                IRouteListener iRouteListener = new IRouteListener(activity, this) { // from class: X.1DES
                    public final /* synthetic */ C1DET a;

                    {
                        this.a = this;
                    }

                    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                    public final void onSuccess(String tabId2, IRouteListener.SuccessType type) {
                        Intrinsics.checkNotNullParameter(tabId2, "tabId");
                        Intrinsics.checkNotNullParameter(type, "type");
                        IRouteListener iRouteListenerLIZJ = this.a.LIZJ();
                        if (iRouteListenerLIZJ != null) {
                            iRouteListenerLIZJ.onSuccess(tabId2, type);
                        }
                        C1DEZ c1dez2 = C192267103q.LIZ;
                        C1DET c1det = this.a;
                        C192267103q.LIZ = c1det.LIZJ;
                        Keva keva = C1DEQ.LIZ;
                        String str3 = c1det.LIZLLL;
                        Keva keva2 = C1DEQ.LIZ;
                        keva2.storeInt("current_landing_count", keva2.getInt("current_landing_count", 0) + 1);
                    }

                    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                    public final void Lx(Bundle bundle, String str3, String str4) {
                        C1013620cNJ.LIZ(str3, str4, bundle);
                    }

                    @Override // com.ss.android.ugc.aweme.homepage.land.router.IRouteListener
                    public final void onFailed(String tabId2, String url, IRouteListener.FailType type) {
                        Intrinsics.checkNotNullParameter(tabId2, "tabId");
                        Intrinsics.checkNotNullParameter(url, "url");
                        Intrinsics.checkNotNullParameter(type, "type");
                        IRouteListener iRouteListenerLIZJ = this.a.LIZJ();
                        if (iRouteListenerLIZJ != null) {
                            iRouteListenerLIZJ.onFailed(tabId2, url, type);
                        }
                    }
                };
                Intrinsics.checkNotNullParameter(tabId, "tabId");
                String str3 = c1deu.LIZIZ;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("start landing strategy, tabId: ");
                sb2.append(tabId);
                sb2.append(", strategy: ");
                sb2.append(c1dez);
                sb2.append(", scene:");
                sb2.append("cold_landing");
                C1BSE.LIZ(str3, StringBuilderCache.release(sb2));
                c1deu.LJIILJJIL = iRouteListener;
                Bundle bundle = new Bundle();
                FragmentBundleDataDelegateKt.put(bundle, "tabid", tabId);
                FragmentBundleDataDelegateKt.put(bundle, "route_scene", "cold_landing");
                c1deu.LJIIIIZZ = "cold_landing";
                c1deu.LJIIIZ = c1dez;
                c1deu.LIZJ = tabId;
                Map<String, Object> mapLIZ = c1dez.LIZ();
                Object obj2 = null;
                if (mapLIZ != null) {
                    obj = mapLIZ.get("enter_from");
                } else {
                    obj = null;
                }
                if (obj instanceof String) {
                    str = (String) obj;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                c1deu.LIZLLL = str;
                Map<String, Object> mapLIZ2 = c1dez.LIZ();
                if (mapLIZ2 != null) {
                    obj2 = mapLIZ2.get("enter_method");
                }
                if (!(obj2 instanceof String) || (str2 = (String) obj2) == null) {
                    str2 = "";
                }
                c1deu.LJ = str2;
                String strLIZLLL2 = c1dez.LIZLLL();
                if (strLIZLLL2 == null) {
                    strLIZLLL2 = "";
                }
                c1deu.LJFF = strLIZLLL2;
                FragmentBundleDataDelegateKt.put(bundle, "hp_landing_stg_id", strLIZLLL2);
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("HomePageGenericLandingManager_");
                sb3.append(c1deu.LJFF);
                FragmentBundleDataDelegateKt.put(bundle, "route_cid", StringBuilderCache.release(sb3));
                FragmentBundleDataDelegateKt.put(bundle, "enter_from", c1deu.LIZLLL);
                FragmentBundleDataDelegateKt.put(bundle, "enter_method", c1deu.LJ);
                Map<String, Object> mapLIZ3 = c1dez.LIZ();
                if (mapLIZ3 != null) {
                    for (Map.Entry<String, Object> entry : mapLIZ3.entrySet()) {
                        FragmentBundleDataDelegateKt.put(bundle, entry.getKey(), entry.getValue());
                    }
                }
                String str4 = c1deu.LIZJ;
                String str5 = c1deu.LJI;
                String str6 = c1deu.LIZLLL;
                String str7 = c1deu.LJ;
                String str8 = c1dez.LJI;
                if (str8 == null) {
                    str8 = "";
                }
                String strLIZLLL3 = c1dez.LIZLLL();
                if (strLIZLLL3 == null) {
                    strLIZLLL3 = "";
                }
                String strLJ = c1dez.LJ();
                if (strLJ == null) {
                    strLJ = "";
                }
                C1BQQ.LIZIZ(str4, str5, str6, str7, "cold_landing", str8, strLIZLLL3, strLJ, c1dez.LIZ());
                InterfaceC1146810fq8 interfaceC1146810fq8 = c1deu.LJIIJJI;
                if (interfaceC1146810fq8 != null) {
                    c1deu.LJIIJ.LJFF(c1deu.LIZ, c1deu.LJIIZILJ);
                    interfaceC1146810fq8.z81(bundle, c1deu.LIZ);
                    return;
                }
                return;
            }
            C1BSE.LIZ("BootLandingServiceImpl", "doLand tabId is null or empty");
            return;
        }
        C1BSE.LIZ("BootLandingServiceImpl", "doLand strategyId is empty");
    }

    @Override // X.C1BSI
    public final String LIZ(IBootLandingService landingService, C1DEZ c1dez) {
        boolean z;
        Intrinsics.checkNotNullParameter(landingService, "landingService");
        String curUserId = AccountProxyService.userService().getCurUserId();
        this.LIZLLL = curUserId;
        if (curUserId != null && curUserId.length() != 0) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C1BSE.LIZ("BootLandingServiceImpl", "handle uid is null or empty");
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handle strategy: ");
        sb.append(c1dez);
        sb.append(", interceptorDelegate: ");
        sb.append(this.LIZ.LJII().getType());
        C1BSE.LIZ("BootLandingServiceImpl", StringBuilderCache.release(sb));
        if (c1dez == null) {
            C1BSE.LIZ("BootLandingServiceImpl", "handle strategy is null");
            return null;
        }
        if (!Intrinsics.areEqual(c1dez.LJ(), this.LIZ.LJII().getType())) {
            C1BSE.LIZ("BootLandingServiceImpl", "handle strategy type not equals");
            return null;
        }
        this.LIZJ = c1dez;
        return this.LIZ.LIZ(landingService, c1dez);
    }
}
