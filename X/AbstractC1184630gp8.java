package X;

import Y.ACallableS59S0300000_26;
import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.timon.scenecontext.SceneContextTracker;
import com.ss.android.ugc.aweme.discover.absettings.SearchAsyncLoadMoreExperiment;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.PageConfig;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.NetworkStatusFix;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.SearchRequestTrigger;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gp8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1184630gp8<T> extends BaseModule implements C0Z4H<T>, C0Z10 {
    public boolean d = true;
    public boolean e;
    public boolean f;
    public boolean g;
    public final Map<Executor, Set<InterfaceC1184650gpA>> h;
    public final HashSet<InterfaceC1183870gnu> i;
    public final HashSet<C0Z4L> j;
    public final C1172120gUx<C1172020gUn> k;

    public void I0(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
    }

    public abstract Task<?> J0(RequestType requestType, Map<String, Object> map, C1172020gUn c1172020gUn, SearchResultShowEvent searchResultShowEvent);

    @Override // X.C0Z10
    public void LLJJJIL() {
    }

    @Override // X.C0Z10
    public String LLLLIIIILLL() {
        return null;
    }

    @Override // X.C0Z4H
    public Pair<Task<?>, C1894850zIe> LLLZLZ(RequestType requestType, Map<String, Object> params, C1172020gUn requestEnv) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        return null;
    }

    @Override // X.C0Z10
    public String m0() {
        return null;
    }

    @Override // X.C0Z4H
    public final boolean LLJJIJIL() {
        return this.f;
    }

    @Override // X.C0Z4H
    public final boolean isRefreshing() {
        return this.e;
    }

    @Override // com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.BaseModule, X.C0ZHJ
    public void onDestroy() {
        boolean zPush = SceneContextTracker.push(this, "onDestroy", "business");
        super.onDestroy();
        SceneContextTracker.pop(zPush);
        cancelAll();
    }

    public AbstractC1184630gp8() {
        new HashSet();
        this.h = new LinkedHashMap();
        this.i = new HashSet<>();
        this.j = new HashSet<>();
        this.k = new C1172120gUx<>();
        E(new InterfaceC1184650gpA(this) { // from class: X.0gp9
            public final /* synthetic */ AbstractC1184630gp8<T> LIZ;

            @Override // X.InterfaceC1184650gpA
            public final Executor LIZ() {
                Executor UI_THREAD_EXECUTOR = Task.UI_THREAD_EXECUTOR;
                Intrinsics.checkNotNullExpressionValue(UI_THREAD_EXECUTOR, "UI_THREAD_EXECUTOR");
                return UI_THREAD_EXECUTOR;
            }

            {
                this.LIZ = this;
            }

            @Override // X.InterfaceC1184650gpA
            public final void LIZIZ(RequestType requestType, ResponseType responseType, Object result, Map requestParams) {
                Intrinsics.checkNotNullParameter(requestType, "requestType");
                Intrinsics.checkNotNullParameter(responseType, "responseType");
                Intrinsics.checkNotNullParameter(result, "result");
                Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                if (requestType == RequestType.REFRESH) {
                    this.LIZ.e = false;
                } else if (requestType == RequestType.LOAD_MORE) {
                    this.LIZ.f = false;
                } else {
                    if (requestType != RequestType.RAW_REQUEST) {
                        return;
                    }
                    this.LIZ.g = false;
                }
            }
        });
    }

    @Override // X.C0Z4H
    public final void LJLJJL(C0Z4L interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.j.add(interceptor);
    }

    @Override // X.C0Z4H
    public final void E(InterfaceC1184650gpA handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Set<InterfaceC1184650gpA> linkedHashSet = this.h.get(handler.LIZ());
        if (linkedHashSet == null) {
            linkedHashSet = new LinkedHashSet<>();
            this.h.put(handler.LIZ(), linkedHashSet);
        }
        linkedHashSet.add(handler);
    }

    @Override // X.C0Z4H
    public final void LJJLIIIJL(C1172020gUn requestEnv, Map params) {
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        this.e = true;
        if (((Boolean) NetworkStatusFix.LIZ.getValue()).booleanValue() && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            this.e = false;
        }
        C1182980gmT c1182980gmT = C1182980gmT.LIZ;
        J0(RequestType.REFRESH, params, requestEnv, C1182980gmT.LJIIIZ(D0()));
    }

    @Override // X.C0Z4H
    public void LLLLZLLIL(C1172020gUn requestEnv, Map params) {
        PageConfig pageConfig;
        String str;
        C0Z2H c0z2h;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(requestEnv, "requestEnv");
        this.f = true;
        if (((Boolean) NetworkStatusFix.LIZ.getValue()).booleanValue() && !NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            this.f = false;
        }
        C0ZHL c0zhlB0 = B0();
        if (c0zhlB0 != null) {
            pageConfig = c0zhlB0.LJ;
        } else {
            pageConfig = null;
        }
        if ((pageConfig instanceof C0Z2H) && (c0z2h = (C0Z2H) pageConfig) != null) {
            str = c0z2h.LIZLLL;
        } else {
            str = null;
        }
        if (requestEnv.LIZ == SearchRequestTrigger.LOAD_MORE) {
            Lazy lazy = SearchAsyncLoadMoreExperiment.LIZ;
            if (str != null && ((List) SearchAsyncLoadMoreExperiment.LIZ.getValue()).contains(str)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("hit async loadmore, tabType: ");
                sb.append(str);
                CachalotALog.LJ("BaseNetworkModule", StringBuilderCache.release(sb));
                Task.callInBackground(new ACallableS59S0300000_26(requestEnv, this, params, 2));
                return;
            }
        }
        J0(RequestType.LOAD_MORE, params, requestEnv, null);
    }
}
