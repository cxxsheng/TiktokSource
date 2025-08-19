package X;

import Y.AContinuationS307S0200000_21;
import Y.AObjectS159S0100000_21;
import android.view.View;
import bolts.Task;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.paramsprovider.SearchParamsRefactorHelper;
import com.ss.android.ugc.aweme.search.op.standard.SearchNiceRequestTools;
import com.ss.ugc.android.cachalot.common.container.core.FeedRecyclerView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z4o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C897990Z4o extends BaseModule implements InterfaceC898000Z4p {
    public final C1172120gUx<C1172020gUn> d;
    public final List<C412101cC> e;
    public final ConcurrentHashMap<C412101cC, Object> f;
    public final ConcurrentHashMap<C412101cC, Task<?>> g;
    public final boolean h;

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        SearchParamsRefactorHelper.LIZIZ(this.d);
        this.d.LIZIZ();
    }

    public C897990Z4o(C810102zI config) {
        Intrinsics.checkNotNullParameter(config, "config");
        this.d = new C1172120gUx<>();
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(config.LIZ);
        this.e = arrayList;
        this.f = new ConcurrentHashMap<>();
        this.g = new ConcurrentHashMap<>();
        this.h = true;
    }

    @Override // X.InterfaceC898000Z4p
    public final Object getData(String str) {
        for (Map.Entry<C412101cC, Object> entry : this.f.entrySet()) {
            C412101cC key = entry.getKey();
            Object value = entry.getValue();
            key.getClass();
            if (Intrinsics.areEqual((Object) null, "/aweme/v2/search/general/single/")) {
                return value;
            }
        }
        return null;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void LLLLLLLZIL(C0ZHL moduleContext) {
        Object obj;
        Object next;
        View viewLJJIJL;
        Object next2;
        final FeedRecyclerView feedRecyclerView;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.LLLLLLLZIL(moduleContext);
        Iterator<T> it = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            obj = null;
            if (it.hasNext()) {
                next = it.next();
                if (next instanceof InterfaceC891850Ys0) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        if (!(next instanceof InterfaceC891850Ys0)) {
            next = null;
        }
        InterfaceC891850Ys0 interfaceC891850Ys0 = (InterfaceC891850Ys0) next;
        if (interfaceC891850Ys0 != null) {
            viewLJJIJL = interfaceC891850Ys0.LJJIJL();
        } else {
            viewLJJIJL = null;
        }
        if ((viewLJJIJL instanceof FeedRecyclerView) && (feedRecyclerView = (FeedRecyclerView) viewLJJIJL) != null) {
            feedRecyclerView.h.add(new C0Z7K() { // from class: X.0Z4n
                @Override // X.C0Z7K
                public final void LIZIZ() {
                }

                @Override // X.C0Z7K
                public final void LIZ() {
                    if (feedRecyclerView.getChildCount() > 0) {
                        C897990Z4o c897990Z4o = this;
                        Iterator it2 = ((ArrayList) c897990Z4o.e).iterator();
                        while (it2.hasNext()) {
                            C412101cC c412101cC = (C412101cC) it2.next();
                            if (!c897990Z4o.f.containsKey(c412101cC) && !c897990Z4o.g.containsKey(c412101cC)) {
                                C1172030gUo c1172030gUo = new C1172030gUo(SearchRequestTrigger.PREFETCH);
                                c1172030gUo.LJJ = Boolean.valueOf(c897990Z4o.h);
                                SearchParamsRefactorHelper.LIZ(c1172030gUo, RequestType.LOAD_MORE, c897990Z4o.B0());
                                C1172020gUn c1172020gUnLIZIZ = c1172030gUo.LIZIZ();
                                C0Z0P c0z0p = new C0Z0P(c1172020gUnLIZIZ, c897990Z4o.d.LIZ(c1172020gUnLIZIZ));
                                LinkedHashMap linkedHashMap = new LinkedHashMap();
                                linkedHashMap.putAll(c0z0p.LIZIZ);
                                c412101cC.getClass();
                                Task<?> taskLJI = SearchNiceRequestTools.LJI(null, linkedHashMap, false, null, 24);
                                c897990Z4o.g.put(c412101cC, taskLJI);
                                taskLJI.onSuccess(new AContinuationS307S0200000_21(c897990Z4o, c412101cC, 6)).continueWith(new AContinuationS307S0200000_21(c897990Z4o, c412101cC, 7));
                            }
                        }
                    }
                }
            });
        }
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 instanceof C0Z12) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (next2 instanceof C0Z12) {
            obj = next2;
        }
        C0Z12 c0z12 = (C0Z12) obj;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 379));
        }
    }
}
