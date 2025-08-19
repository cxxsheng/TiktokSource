package X;

import Y.AContinuationS189S0300000_26;
import Y.AContinuationS674S0100000_26;
import Y.AContinuationS72S0400000_26;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import bolts.Task;
import com.bytedance.common.utility.NetworkUtils;
import com.bytedance.frameworks.baselib.network.http.exception.NetworkNotAvailabeException;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.android.ugc.aweme.discover.metrics.SearchResultShowEvent;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.LoadState;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.RequestType;
import com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.ResponseType;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0gpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1184670gpC<T> extends AbstractC1184590gp4<T> {
    public final boolean LJFF;
    public final C1196770h8i<C1184720gpH<T>> LJI;
    public final Set<C085R<C1184720gpH<T>>> LJII;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1184670gpC(InterfaceC896750Yzu api, boolean z) {
        super(api, ResponseType.COMMON);
        Intrinsics.checkNotNullParameter(api, "api");
        this.LJFF = z;
        this.LJI = new C1196770h8i<>();
        this.LJII = new LinkedHashSet();
    }

    @Override // X.InterfaceC1184600gp5
    public final void LJJJJJ(LifecycleOwner lifecycleOwner, final Observer<C1184720gpH<T>> observer) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (observer instanceof C085R) {
            lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver(this) { // from class: X.0gpD
                public final /* synthetic */ C1184670gpC<T> a;

                @Override // androidx.lifecycle.LifecycleEventObserver
                public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                    if (event == Lifecycle.Event.ON_DESTROY) {
                        onDestroy();
                    }
                }

                @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                public final void onDestroy() {
                    this.a.LJII.remove(observer);
                }

                {
                    this.a = this;
                }
            });
            this.LJII.add(observer);
        } else {
            this.LJI.LIZ(lifecycleOwner, observer);
        }
    }

    public final void LJI(RequestType requestType, LoadState loadState, C1184690gpE c1184690gpE, C1184720gpH<T> c1184720gpH, Throwable th) {
        C1196770h8i.LJ(this.LIZLLL, new C0Z16(requestType, loadState, ResponseType.COMMON, c1184690gpE.LIZ, c1184690gpE.LIZIZ, c1184690gpE.LIZJ, c1184720gpH, th));
    }

    public final Pair<Task<?>, C1894850zIe> LJFF(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p, Set<? extends C0Z4L> paramInterceptors, Map<Executor, ? extends Set<InterfaceC1184650gpA>> responseHandlers, Set<? extends InterfaceC1183870gnu> requestTaskPrefetchers) {
        C1894860zIf c1894860zIfLIZ;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(paramInterceptors, "paramInterceptors");
        Intrinsics.checkNotNullParameter(responseHandlers, "responseHandlers");
        Intrinsics.checkNotNullParameter(requestTaskPrefetchers, "requestTaskPrefetchers");
        if (!NetworkUtils.isNetworkAvailable(AppContextManager.INSTANCE.getApplicationContext())) {
            Task.call(new Callable() { // from class: X.0gpF
                @Override // java.util.concurrent.Callable
                public final Object call() throws NetworkNotAvailabeException {
                    throw new NetworkNotAvailabeException();
                }
            });
        }
        LIZIZ(requestType, params, paramInterceptors);
        LIZLLL();
        C1894850zIe c1894850zIe = new C1894850zIe();
        this.LIZJ = c1894850zIe;
        Task<Object> first = this.LIZ.LIZ(requestType, params, c0z0p).getFirst();
        LinkedHashMap linkedHashMap = (LinkedHashMap) responseHandlers;
        Set set = (Set) linkedHashMap.get(Task.BACKGROUND_EXECUTOR);
        if (set != null) {
            first.continueWith(new AContinuationS72S0400000_26(set, requestType, this, params, 0), c1894850zIe.LIZ());
        }
        Executor executor = Task.UI_THREAD_EXECUTOR;
        Set set2 = (Set) linkedHashMap.get(executor);
        if (set2 != null) {
            first.continueWith(new AContinuationS72S0400000_26(set2, requestType, this, params, 1), executor, c1894850zIe.LIZ());
        }
        Pair<Task<?>, C1894850zIe> pair = new Pair<>(first, c1894850zIe);
        Task<?> first2 = pair.getFirst();
        Intrinsics.checkNotNull(first2, "null cannot be cast to non-null type bolts.Task<T of com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CommonNetworkCore>");
        AContinuationS674S0100000_26 aContinuationS674S0100000_26 = new AContinuationS674S0100000_26(this, 6);
        C1894850zIe c1894850zIe2 = this.LIZJ;
        if (c1894850zIe2 != null) {
            c1894860zIfLIZ = c1894850zIe2.LIZ();
        } else {
            c1894860zIfLIZ = null;
        }
        first2.continueWith(aContinuationS674S0100000_26, executor, c1894860zIfLIZ);
        return pair;
    }

    @Override // X.AbstractC1184590gp4, X.InterfaceC1184600gp5
    public final Pair<Task<?>, C1184690gpE> LIZ(RequestType requestType, Map<String, Object> params, C0Z0P c0z0p, Set<? extends C0Z4L> paramInterceptors, Map<Executor, ? extends Set<InterfaceC1184650gpA>> responseHandlers, Set<? extends InterfaceC1183870gnu> requestTaskPrefetchers, SearchResultShowEvent searchResultShowEvent) {
        C1894860zIf c1894860zIfLIZ;
        Intrinsics.checkNotNullParameter(requestType, "requestType");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(paramInterceptors, "paramInterceptors");
        Intrinsics.checkNotNullParameter(responseHandlers, "responseHandlers");
        Intrinsics.checkNotNullParameter(requestTaskPrefetchers, "requestTaskPrefetchers");
        Pair<Task<?>, C1184690gpE> pairLIZ = super.LIZ(requestType, params, c0z0p, paramInterceptors, responseHandlers, requestTaskPrefetchers, searchResultShowEvent);
        Task<?> first = pairLIZ.getFirst();
        C1184690gpE second = pairLIZ.getSecond();
        Intrinsics.checkNotNull(first, "null cannot be cast to non-null type bolts.Task<T of com.ss.android.ugc.aweme.discover.ui.feedcontainer.modules.page.module.net.CommonNetworkCore>");
        AContinuationS189S0300000_26 aContinuationS189S0300000_26 = new AContinuationS189S0300000_26(requestType, second, this, 2);
        Executor executor = Task.UI_THREAD_EXECUTOR;
        C1894850zIe c1894850zIe = this.LIZJ;
        if (c1894850zIe != null) {
            c1894860zIfLIZ = c1894850zIe.LIZ();
        } else {
            c1894860zIfLIZ = null;
        }
        first.continueWith(aContinuationS189S0300000_26, executor, c1894860zIfLIZ);
        return new Pair<>(first, second);
    }
}
