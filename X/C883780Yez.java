package X;

import Y.AObjectS159S0100000_21;
import android.content.Context;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.tips.DuxTips;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.absettings.SearchGroupBuyWithoutLoggingLocationOptExp;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.feed.model.nearby.NearbyPageType;
import com.ss.android.ugc.aweme.search.location.SearchLifeLocationRequest;
import com.ss.android.ugc.aweme.search.model.SearchEnterParam;
import com.ss.android.ugc.aweme.search.model.SearchResultParam;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.EventBus;

/* renamed from: X.0Yez, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883780Yez extends RequestLocationModule {
    public static boolean o;
    public C0Z4H<C898510Z6o> j;
    public Map<String, Object> k;
    public C1172020gUn l;

    /* renamed from: m, reason: collision with root package name */
    public final C883720Yet f2623m = new C0Z19() { // from class: X.0Yet
        @Override // X.C0Z19
        public final void LIZIZ() {
            InterfaceC894620YwT interfaceC894620YwT = this.LIZ.d;
            if (interfaceC894620YwT != null) {
                interfaceC894620YwT.reset();
            }
        }

        @Override // X.C0Z19
        public final void showLoading() {
            InterfaceC894620YwT interfaceC894620YwT = this.LIZ.d;
            if (interfaceC894620YwT != null) {
                interfaceC894620YwT.showLoading();
            }
        }
    };
    public final C883770Yey n = new InterfaceC883870Yf8() { // from class: X.0Yey
        @Override // X.InterfaceC883870Yf8
        public final void LIZ(C1172020gUn requestEnv, Map requestParams) {
            Intrinsics.checkNotNullParameter(requestParams, "requestParams");
            Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
            Map<String, Object> map = this.LIZ.k;
            if (map != null) {
                map.putAll(requestParams);
            }
            C1172020gUn c1172020gUn = this.LIZ.l;
            if (c1172020gUn != null) {
                C1172030gUo c1172030gUoLIZIZ = requestEnv.LIZIZ(SearchRequestTrigger.POI_REQUEST_LOCATION_REFETCH);
                c1172030gUoLIZIZ.LIZ(c1172020gUn);
                requestEnv = c1172030gUoLIZIZ.LIZIZ();
            }
            C883780Yez c883780Yez = this.LIZ;
            C0Z4H<C898510Z6o> c0z4h = c883780Yez.j;
            if (c0z4h != null) {
                Map map2 = c883780Yez.k;
                if (map2 == null) {
                    map2 = new HashMap();
                }
                c0z4h.LJJLIIIJL(requestEnv, map2);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule
    public final boolean L0() {
        return o;
    }

    public final void M0() {
        FragmentActivity fragmentActivity;
        C0ZHL c0zhlB0;
        Fragment fragment;
        PageConfig pageConfig;
        String str;
        boolean zAreEqual;
        InterfaceC884220Yfh interfaceC884220Yfh;
        PageConfig pageConfig2;
        String str2;
        DuxTips duxTips;
        C0Z2H c0z2h;
        Context context;
        String enterSearchFrom;
        String str3;
        C0Z2H c0z2h2;
        String str4;
        FragmentActivity fragmentActivity2;
        C0Z2H c0z2h3;
        C0ZHL c0zhlB02 = B0();
        if (c0zhlB02 != null && (fragmentActivity = c0zhlB02.LIZJ) != null && (c0zhlB0 = B0()) != null && (fragment = c0zhlB0.LIZIZ) != null) {
            C0ZHL c0zhlB03 = B0();
            PageConfig pageConfig3 = null;
            if (c0zhlB03 != null) {
                pageConfig = c0zhlB03.LJ;
            } else {
                pageConfig = null;
            }
            if ((pageConfig instanceof C0Z2H) && (c0z2h3 = (C0Z2H) pageConfig) != null) {
                str = c0z2h3.LIZLLL;
            } else {
                str = null;
            }
            if (str != null && str.length() != 0) {
                zAreEqual = Intrinsics.areEqual("poi", str);
            } else {
                zAreEqual = false;
            }
            String str5 = "default";
            if (zAreEqual) {
                interfaceC884220Yfh = new InterfaceC884220Yfh() { // from class: X.0Yf0
                    @Override // X.InterfaceC884220Yfh
                    public final void LIZ() {
                        C883780Yez.o = true;
                    }

                    @Override // X.InterfaceC884220Yfh
                    public final boolean LIZIZ() {
                        String str6;
                        SearchResultParam searchResultParamLJIIIZ;
                        SearchEnterParam searchEnterParam;
                        Map<String, String> lifeLogicExtra;
                        C0ZHL c0zhlB04 = this.LIZ.B0();
                        if (c0zhlB04 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB04)) != null && (searchEnterParam = searchResultParamLJIIIZ.getSearchEnterParam()) != null && (lifeLogicExtra = searchEnterParam.getLifeLogicExtra()) != null) {
                            str6 = lifeLogicExtra.get("search_scene");
                        } else {
                            str6 = null;
                        }
                        if (Intrinsics.areEqual(str6, "fullpage_search_to_detailpage")) {
                            return false;
                        }
                        return !C883780Yez.o;
                    }
                };
            } else {
                if (K0() != null) {
                    boolean z = SearchLifeLocationRequest.LIZ;
                    C0ZHL c0zhlB04 = B0();
                    if (c0zhlB04 != null) {
                        pageConfig2 = c0zhlB04.LJ;
                    } else {
                        pageConfig2 = null;
                    }
                    if (!(pageConfig2 instanceof C0Z2H) || (c0z2h = (C0Z2H) pageConfig2) == null || (str2 = c0z2h.LIZLLL) == null) {
                        str2 = "default";
                    }
                    InterfaceC883840Yf5 interfaceC883840Yf5K0 = K0();
                    if (interfaceC883840Yf5K0 != null) {
                        duxTips = interfaceC883840Yf5K0.get();
                    } else {
                        duxTips = null;
                    }
                    SearchLifeLocationRequest.LIZJ(str2, duxTips, false);
                }
                interfaceC884220Yfh = null;
            }
            C0ZHL c0zhlB05 = B0();
            if (c0zhlB05 != null) {
                context = c0zhlB05.LIZ;
            } else {
                context = null;
            }
            if (C1168140gOX.LJIILIIL(context)) {
                C0ZHL c0zhlB06 = B0();
                if (c0zhlB06 != null) {
                    fragmentActivity2 = c0zhlB06.LIZJ;
                } else {
                    fragmentActivity2 = null;
                }
                SearchEnterParam searchEnterParam = C1168140gOX.LJIJI(fragmentActivity2).a;
                if (searchEnterParam == null || TextUtils.isEmpty(searchEnterParam.getEnterSearchFrom()) || (enterSearchFrom = searchEnterParam.getEnterSearchFrom()) == null) {
                    enterSearchFrom = "life_mall_channel";
                }
            } else {
                enterSearchFrom = "search_result";
            }
            C880420YYz c880420YYzLIZ = C880410YYy.LIZ(fragment);
            if (c880420YYzLIZ != null) {
                str3 = c880420YYzLIZ.a;
            } else {
                str3 = null;
            }
            C0ZHL c0zhlB07 = B0();
            if (c0zhlB07 != null) {
                pageConfig3 = c0zhlB07.LJ;
            }
            if ((pageConfig3 instanceof C0Z2H) && (c0z2h2 = (C0Z2H) pageConfig3) != null && (str4 = c0z2h2.LIZLLL) != null) {
                str5 = str4;
            }
            C884210Yfg.LIZ(fragmentActivity, fragment, enterSearchFrom, str3, str5, this.f2623m, this.n, interfaceC884220Yfh, K0(), false, new InterfaceC884440Yg3() { // from class: X.0gru
                @Override // X.InterfaceC884440Yg3
                public final void LIZ(int i, String errorMsg) {
                    Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
                }

                @Override // X.InterfaceC884440Yg3
                public final void LIZIZ() {
                }

                @Override // X.InterfaceC884440Yg3
                public final void LIZJ() {
                }

                @Override // X.InterfaceC884440Yg3
                public final void onPermissionGranted() {
                    SearchResultParam searchResultParamLJIIIZ;
                    SearchEnterParam searchEnterParam2;
                    this.LIZ.getClass();
                    C0ZHL c0zhlB08 = this.LIZ.B0();
                    if (c0zhlB08 != null && (searchResultParamLJIIIZ = C897930Z4i.LJIIIZ(c0zhlB08)) != null && (searchEnterParam2 = searchResultParamLJIIIZ.getSearchEnterParam()) != null && searchEnterParam2.isLife7Page() == 1) {
                        EventBus.getDefault().post(new C994460bsP(false, null, NearbyPageType.TAB_GROUP_BUY, 47));
                    }
                }
            }, null, 2560);
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next == null || (next instanceof C0Z4H)) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (next instanceof C0Z4H) {
            obj = next;
        }
        C0Z4H<C898510Z6o> c0z4h = (C0Z4H) obj;
        this.j = c0z4h;
        if (c0z4h != null) {
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 276));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        InterfaceC884460Yg5 interfaceC884460Yg5;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        if (z) {
            if (!((Boolean) SearchGroupBuyWithoutLoggingLocationOptExp.LIZ.getValue()).booleanValue()) {
                M0();
            }
        } else {
            boolean z2 = SearchLifeLocationRequest.LIZ;
            WeakReference<InterfaceC884460Yg5> weakReference = SearchLifeLocationRequest.LIZLLL;
            if (weakReference == null || (interfaceC884460Yg5 = weakReference.get()) == null) {
                return;
            }
            interfaceC884460Yg5.hide();
        }
    }
}
