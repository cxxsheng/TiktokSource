package X;

import X.AbstractC1172400gVP;
import Y.AContinuationS674S0100000_26;
import Y.AContinuationS72S0400000_26;
import androidx.lifecycle.LifecycleOwner;
import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import com.ss.ugc.android.cachalot.core.util.CachalotALog;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gp4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public abstract class AbstractC1184590gp4<T> implements InterfaceC1184600gp5<T> {
    public final InterfaceC896750Yzu LIZ;
    public final ResponseType LIZIZ;
    public C1894850zIe LIZJ;
    public final C1196770h8i<C0Z16> LIZLLL;
    public final String LJ;

    @Override // X.InterfaceC1184600gp5
    public void cancel() {
        LIZLLL();
    }

    public final void LIZLLL() {
        C1894850zIe c1894850zIe = this.LIZJ;
        if (c1894850zIe != null && !c1894850zIe.LIZIZ()) {
            CachalotALog.LJII(this.LJ, "reset previous request", null);
            C1196770h8i.LJ(this.LIZLLL, new C0Z16(RequestType.REFRESH, LoadState.CANCEL, ResponseType.COMMON, null, null, false, null, null, 128));
            c1894850zIe.cancel();
            this.LIZJ = null;
        }
    }

    public void LJ(C0Z16 networkState) {
        Intrinsics.checkNotNullParameter(networkState, "networkState");
        this.LIZLLL.LJIIIIZZ(networkState);
    }

    public final void LIZJ(LifecycleOwner lifecycleOwner, Observer<C0Z16> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.LIZLLL.LIZ(lifecycleOwner, observer);
    }

    public AbstractC1184590gp4(InterfaceC896750Yzu api, ResponseType responseType) {
        Intrinsics.checkNotNullParameter(api, "api");
        Intrinsics.checkNotNullParameter(responseType, "responseType");
        this.LIZ = api;
        this.LIZIZ = responseType;
        this.LIZLLL = new C1196770h8i<>();
        this.LJ = "BaseNetworkCore";
    }

    public final void LIZIZ(RequestType requestType, Map<String, Object> params, Set<? extends C0Z4L> paramInterceptors) {
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(paramInterceptors, "paramInterceptors");
        for (C0Z4L c0z4l : paramInterceptors) {
            String str = this.LJ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("interceptParams by ");
            sb.append(c0z4l.getClass().getName());
            CachalotALog.LJ(str, StringBuilderCache.release(sb));
            c0z4l.LLLLLZL(requestType, this.LIZIZ, params);
        }
    }

    @Override // X.InterfaceC1184600gp5
    public Pair<Task<?>, C1184690gpE> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p, Set<? extends C0Z4L> paramInterceptors, Map<Executor, ? extends Set<InterfaceC1184650gpA>> responseHandlers, Set<? extends InterfaceC1183870gnu> requestTaskPrefetchers, SearchResultShowEvent searchResultShowEvent) {
        Task taskCall;
        Task<Object> first;
        boolean z;
        Task<ResponseType> task;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(paramInterceptors, "paramInterceptors");
        Intrinsics.checkNotNullParameter(responseHandlers, "responseHandlers");
        Intrinsics.checkNotNullParameter(requestTaskPrefetchers, "requestTaskPrefetchers");
        C1183890gnw c1183890gnw = new C1183890gnw();
        AbstractC1172400gVP<?> abstractC1172400gVPLLLJ = null;
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            taskCall = Task.call(new Callable() { // from class: X.0gp6
                @Override // java.util.concurrent.Callable
                public final Object call() throws NetworkNotAvailabeException {
                    throw new NetworkNotAvailabeException("from search self check");
                }
            });
        } else {
            taskCall = null;
        }
        c1183890gnw.LJ = System.currentTimeMillis();
        LIZIZ(requestType, params, paramInterceptors);
        c1183890gnw.LJFF = System.currentTimeMillis();
        c1183890gnw.LIZJ = System.currentTimeMillis();
        if (taskCall != null) {
            return new Pair<>(taskCall, new C1184690gpE(params, c0z0p, false, c1183890gnw, null));
        }
        cancel();
        C1894850zIe c1894850zIe = new C1894850zIe();
        this.LIZJ = c1894850zIe;
        for (InterfaceC1183870gnu interfaceC1183870gnu : requestTaskPrefetchers) {
            if (abstractC1172400gVPLLLJ == null) {
                abstractC1172400gVPLLLJ = interfaceC1183870gnu.LLLJ(requestType, params, c0z0p);
            }
        }
        if (abstractC1172400gVPLLLJ != null && (task = abstractC1172400gVPLLLJ.LJI) != 0) {
            Task taskContinueWithTask = task.continueWithTask(new AContinuationS674S0100000_26(abstractC1172400gVPLLLJ, 5));
            AbstractC1172400gVP.b bVar = new AbstractC1172400gVP.b(abstractC1172400gVPLLLJ.LJIIIZ, abstractC1172400gVPLLLJ.LJIIJ, abstractC1172400gVPLLLJ.LJIIJJI);
            Intrinsics.checkNotNull(taskContinueWithTask);
            C1172430gVS c1172430gVS = new C1172430gVS(taskContinueWithTask, bVar);
            CachalotALog.LJ(this.LJ, "BaseNetworkCore.doRequest use preload");
            if (searchResultShowEvent != null) {
                String prefetchType = abstractC1172400gVPLLLJ.LJ;
                Intrinsics.checkNotNullParameter(prefetchType, "prefetchType");
                if (!Intrinsics.areEqual(searchResultShowEvent, C1178380gf3.LIZIZ)) {
                    searchResultShowEvent.LJJLJLI = 1;
                    searchResultShowEvent.LJJZ = prefetchType;
                }
            }
            first = c1172430gVS.LIZ;
            Intrinsics.checkNotNull(first, "null cannot be cast to non-null type bolts.Task<kotlin.Any>");
            AbstractC1172400gVP<ResponseType>.b bVar2 = c1172430gVS.LIZIZ;
            c1183890gnw.LIZLLL = bVar2.LIZ;
            c1183890gnw.LIZ = bVar2.LIZIZ;
            c1183890gnw.LIZIZ = bVar2.LIZJ;
            z = true;
        } else {
            CachalotALog.LJ(this.LJ, "BaseNetworkCore.doRequest prefetch task not found, call api");
            if (searchResultShowEvent != null && !Intrinsics.areEqual(searchResultShowEvent, C1178380gf3.LIZIZ)) {
                searchResultShowEvent.LJJLJLI = 0;
            }
            Pair<Task<Object>, C1183890gnw> pairLIZ = this.LIZ.LIZ(requestType, params, c0z0p);
            first = pairLIZ.getFirst();
            C1183890gnw second = pairLIZ.getSecond();
            c1183890gnw.LIZ = second.LIZ;
            c1183890gnw.LIZIZ = second.LIZIZ;
            c1183890gnw.LIZJ = second.LIZ;
            z = false;
        }
        LJ(new C0Z16(requestType, LoadState.START, this.LIZIZ, params, c0z0p, z, null, null, 192));
        Set<InterfaceC1184650gpA> set = responseHandlers.get(Task.BACKGROUND_EXECUTOR);
        if (set != null) {
            z = z;
            first.continueWith(new AContinuationS72S0400000_26(this, set, requestType, params, z, 2), c1894850zIe.LIZ());
        }
        Executor executor = Task.UI_THREAD_EXECUTOR;
        Set<InterfaceC1184650gpA> set2 = responseHandlers.get(executor);
        if (set2 != null) {
            z = z;
            first.continueWith(new AContinuationS72S0400000_26(this, set2, requestType, params, z, 3), executor, c1894850zIe.LIZ());
        }
        return new Pair<>(first, new C1184690gpE(params, c0z0p, z, c1183890gnw, c1894850zIe));
    }
}
