package X;

import Y.AObjectS159S0100000_21;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.search.location.SearchLifeLocationRequest;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Yf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C883800Yf1 extends RequestLocationModule {
    public C0Z4H<C898510Z6o> j;
    public Map<String, Object> k;
    public C1172020gUn l;

    /* renamed from: m, reason: collision with root package name */
    public final C883820Yf3 f2624m = new C0Z19() { // from class: X.0Yf3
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
    public final C883810Yf2 n = new InterfaceC883870Yf8() { // from class: X.0Yf2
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
                C1172030gUo c1172030gUoLIZIZ = requestEnv.LIZIZ(SearchRequestTrigger.GENERAL_REQUEST_LOCATION_REFETCH);
                c1172030gUoLIZIZ.LIZ(c1172020gUn);
                requestEnv = c1172030gUoLIZIZ.LIZIZ();
            }
            C883800Yf1 c883800Yf1 = this.LIZ;
            C0Z4H<C898510Z6o> c0z4h = c883800Yf1.j;
            if (c0z4h != null) {
                Map map2 = c883800Yf1.k;
                if (map2 == null) {
                    map2 = new HashMap();
                }
                c0z4h.LJJLIIIJL(requestEnv, map2);
            }
        }
    };

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule
    public final boolean L0() {
        return false;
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
            c0z4h.LJJIIZI(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 275));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.location.RequestLocationModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void setUserVisibleHint(boolean z) {
        InterfaceC884460Yg5 interfaceC884460Yg5;
        boolean zPush = SceneContextTracker.push(this, "setUserVisibleHint", "business");
        super.setUserVisibleHint(z);
        SceneContextTracker.pop(zPush);
        if (!z) {
            boolean z2 = SearchLifeLocationRequest.LIZ;
            WeakReference<InterfaceC884460Yg5> weakReference = SearchLifeLocationRequest.LIZLLL;
            if (weakReference != null && (interfaceC884460Yg5 = weakReference.get()) != null) {
                interfaceC884460Yg5.hide();
            }
        }
    }
}
