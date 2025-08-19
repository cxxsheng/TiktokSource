package X;

import Y.AObjectS159S0100000_21;
import android.view.View;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.base.utils.ThreadUtils;
import com.ss.android.ugc.aweme.discover.absettings.SearchPreloadLynxAndroidView;
import com.ss.android.ugc.aweme.discover.lynx.PreloadViewPool;
import com.ss.android.ugc.aweme.discover.lynx.SearchLynxAndroidViewPreload;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.preload.PreloadInterruptOptExp;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z8t, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C899080Z8t extends BaseModule implements C0Z8M {
    public final C0ZH0 d;
    public C0Z12 e;
    public InterfaceC891850Ys0<?> f;
    public InterfaceC900500ZEf g;
    public final Map<String, Integer> h = new LinkedHashMap();

    @Override // X.C0Z8M
    public final String Wb() {
        return "ALL_SCENE";
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public final void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        if (SearchPreloadLynxAndroidView.LIZ()) {
            PreloadViewPool<View> preloadViewPool = SearchLynxAndroidViewPreload.LIZ;
            PreloadViewPool<View> preloadViewPool2 = SearchLynxAndroidViewPreload.LIZ;
            if (preloadViewPool2 != null) {
                synchronized (preloadViewPool2) {
                    ((Map) preloadViewPool2.LIZ.getValue()).clear();
                }
            }
            SearchLynxAndroidViewPreload.LJ = false;
            ThreadUtils.LIZ(new RunnableC899090Z8u(SearchLynxAndroidViewPreload.LIZLLL));
        }
        C1193130h2q.a.getClass();
        C1193130h2q.LJIIJ();
        C1211390hWI.LIZJ("PreloadViewModule.onDestroy");
        C0Z8G c0z8g = C0Z8G.LIZ;
        C0Z8G.LIZIZ.remove(this);
    }

    @Override // X.C0Z8M
    public final void XF(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
    }

    @Override // X.C0Z8M
    public final void ZQ(C0Z8H data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    @Override // X.C0Z8M
    public final void t5(C0Z8H data) {
        Intrinsics.checkNotNullParameter(data, "data");
    }

    public C899080Z8t(C0ZH0 c0zh0) {
        this.d = c0zh0;
    }

    @Override // X.C0Z8M
    public final void uU(C0Z8F record) {
        Intrinsics.checkNotNullParameter(record, "record");
        for (Map.Entry entry : ((LinkedHashMap) this.h).entrySet()) {
            Map<String, String> map = record.LJFF;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("preload_count");
            sb.append('_');
            sb.append((String) entry.getKey());
            map.put(StringBuilderCache.release(sb), String.valueOf(((Number) entry.getValue()).intValue()));
        }
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.IModule
    public final void u(C0ZHL moduleContext) {
        Object obj;
        Object next;
        Object next2;
        Object next3;
        Object next4;
        InterfaceC896970Z0q interfaceC896970Z0qA0;
        Intrinsics.checkNotNullParameter(moduleContext, "moduleContext");
        super.u(moduleContext);
        CachalotALog.LJ("PreloadViewModule", "onAttach");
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
        this.f = (InterfaceC891850Ys0) next;
        Iterator<T> it2 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it2.hasNext()) {
                next2 = it2.next();
                if (next2 == null || (next2 instanceof C0Z12)) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        if (!(next2 instanceof C0Z12)) {
            next2 = null;
        }
        this.e = (C0Z12) next2;
        Iterator<T> it3 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it3.hasNext()) {
                next3 = it3.next();
                if (next3 instanceof InterfaceC900500ZEf) {
                    break;
                }
            } else {
                next3 = null;
                break;
            }
        }
        if (!(next3 instanceof InterfaceC900500ZEf)) {
            next3 = null;
        }
        this.g = (InterfaceC900500ZEf) next3;
        C0Z12 c0z12 = this.e;
        if (c0z12 != null) {
            c0z12.LJLLILLLL(moduleContext.LIZIZ, new AObjectS159S0100000_21(this, 296));
        }
        InterfaceC891850Ys0<?> interfaceC891850Ys0 = this.f;
        if (interfaceC891850Ys0 != null && (interfaceC896970Z0qA0 = interfaceC891850Ys0.a0()) != null) {
            interfaceC896970Z0qA0.LJIILJJIL();
        }
        Iterator<T> it4 = moduleContext.LIZLLL.LIZIZ().iterator();
        while (true) {
            if (it4.hasNext()) {
                next4 = it4.next();
                if (next4 instanceof C0Z4H) {
                    break;
                }
            } else {
                next4 = null;
                break;
            }
        }
        if (next4 instanceof C0Z4H) {
            obj = next4;
        }
        C0Z4H c0z4h = (C0Z4H) obj;
        if (((Boolean) PreloadInterruptOptExp.LIZ.getValue()).booleanValue()) {
            if (c0z4h != null) {
                c0z4h.LJJJJJ(moduleContext.LIZIZ, new C085R<C1184720gpH<C898510Z6o>>() { // from class: X.0Yy0
                    /* JADX WARN: Multi-variable type inference failed */
                    @Override // androidx.lifecycle.Observer
                    public final void onChanged(Object obj2) {
                        C898510Z6o c898510Z6o;
                        Integer numValueOf;
                        C1184720gpH response = (C1184720gpH) obj2;
                        Intrinsics.checkNotNullParameter(response, "response");
                        int i = C882530Ycy.LIZ[response.LIZLLL.ordinal()];
                        if (i != 1) {
                            if (i == 2 && (c898510Z6o = (C898510Z6o) response.LIZIZ) != null && (numValueOf = Integer.valueOf(c898510Z6o.LJIIIZ())) != null) {
                                if (numValueOf.intValue() == 2 || numValueOf.intValue() == 4) {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("chunk stream response received, rs: ");
                                    sb.append(numValueOf);
                                    C1211390hWI.LIZJ(StringBuilderCache.release(sb));
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        C1211390hWI.LIZJ("common response received");
                    }
                });
            }
        } else if (c0z4h != null) {
            c0z4h.E(new InterfaceC1184650gpA() { // from class: X.0Yzh
                @Override // X.InterfaceC1184650gpA
                public final Executor LIZ() {
                    ExecutorService BACKGROUND_EXECUTOR = Task.BACKGROUND_EXECUTOR;
                    Intrinsics.checkNotNullExpressionValue(BACKGROUND_EXECUTOR, "BACKGROUND_EXECUTOR");
                    return BACKGROUND_EXECUTOR;
                }

                @Override // X.InterfaceC1184650gpA
                public final void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
                    Intrinsics.checkNotNullParameter(requestType, "requestType");
                    Intrinsics.checkNotNullParameter(responseType, "responseType");
                    Intrinsics.checkNotNullParameter(result, "result");
                    Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                    C1211390hWI.LIZJ("Response received");
                }
            });
        }
        C0Z8G c0z8g = C0Z8G.LIZ;
        C0Z8G.LJIIIIZZ(this);
    }
}
