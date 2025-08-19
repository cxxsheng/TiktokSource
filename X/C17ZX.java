package X;

import Y.AObjectS46S0000000_43;
import android.content.Context;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.KotlinUtilsKt;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.functional.Optional;
import com.bytedance.android.live.revenue.platform.hybrid.impl.shareview.RevShareViewUI;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.lynx.tasm.behavior.Behavior;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import io.reactivex.subjects.BehaviorSubject;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17ZX, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17ZX implements InterfaceC21068717Qc, C07VH {
    public final C17AI a;
    public final Map<String, BehaviorSubject<Optional<View>>> b;
    public final WeakHashMap<Context, AbstractC21092117Zc> c;
    public final List<Behavior> d;
    public final List<C17ZU> e;
    public final Lazy f;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.InterfaceC21068717Qc
    public final List<C17ZU> Rm() {
        return this.e;
    }

    @Override // X.InterfaceC21068717Qc
    public final List<Behavior> getLynxBehaviors() {
        return this.d;
    }

    public static void LIZ() {
        Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
    }

    @Override // X.C07VH
    public final void onStop() {
        Iterator it = ((LinkedHashMap) this.b).values().iterator();
        while (it.hasNext()) {
            ((BehaviorSubject) it.next()).onError(new Throwable("ShareViewService released"));
        }
        ((LinkedHashMap) this.b).clear();
        Collection<AbstractC21092117Zc> collectionValues = this.c.values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionValues) {
            if (obj instanceof C21091917Za) {
                arrayList.add(obj);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            ((C21091917Za) it2.next()).LIZ.release();
        }
    }

    @Override // X.InterfaceC21068717Qc
    public final void EP(C21184317oU behavior) {
        Intrinsics.checkNotNullParameter(behavior, "behavior");
        this.d.add(behavior);
    }

    @Override // X.InterfaceC21068717Qc
    public final C17RU XH(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        AbstractC21092117Zc abstractC21092117Zc = this.c.get(context);
        if (abstractC21092117Zc instanceof C21091917Za) {
            return ((C21091917Za) abstractC21092117Zc).LIZ;
        }
        return null;
    }

    public C17ZX(C17AI hybridService) {
        Intrinsics.checkNotNullParameter(hybridService, "hybridService");
        this.a = hybridService;
        this.b = new LinkedHashMap();
        this.c = new WeakHashMap<>();
        this.d = CollectionsKt__CollectionsKt.mutableListOf(new Behavior() { // from class: X.17op
            @Override // com.lynx.tasm.behavior.Behavior
            public final LynxUI createUI(LynxContext context) {
                Intrinsics.checkNotNullParameter(context, "context");
                return new RevShareViewUI(context);
            }
        });
        this.e = new ArrayList();
        this.f = LazyKt__LazyJVMKt.lazy(new AObjectS46S0000000_43(342));
    }

    @Override // X.InterfaceC21068717Qc
    public final void registerMethod(String str, BaseStatefulMethod.Provider provider) {
        C1419150mvO methodProvider = C1419150mvO.a;
        Intrinsics.checkNotNullParameter(methodProvider, "methodProvider");
        ((ArrayList) this.e).add(new C17ZV());
    }

    @Override // X.InterfaceC21068717Qc
    public final void qH0(View view, String id) {
        Optional optional;
        Object objLIZJ;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(view, "view");
        LIZ();
        BehaviorSubject behaviorSubject = (BehaviorSubject) ((LinkedHashMap) this.b).get(id);
        if (behaviorSubject == null || (optional = (Optional) behaviorSubject.getValue()) == null || (objLIZJ = KotlinUtilsKt.LIZJ(optional)) == null || objLIZJ != view) {
            return;
        }
        UtilityKotlinExtentionsKt.removeFromParent(view);
        behaviorSubject.onNext(Optional.LIZIZ);
    }

    @Override // X.InterfaceC21068717Qc
    public final void Kq0(Object obj, String id) {
        View view;
        Intrinsics.checkNotNullParameter(id, "id");
        LIZ();
        BehaviorSubject behaviorSubject = (BehaviorSubject) ((LinkedHashMap) this.b).get(id);
        if (behaviorSubject == null) {
            return;
        }
        Optional optional = (Optional) behaviorSubject.getValue();
        if (optional != null && (view = (View) KotlinUtilsKt.LIZJ(optional)) != null) {
            if (!Result.m1872isFailureimpl(obj) && obj == view) {
                return;
            } else {
                qH0(view, id);
            }
        }
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(obj);
        if (thM1869exceptionOrNullimpl != null) {
            behaviorSubject.onError(thM1869exceptionOrNullimpl);
        }
        if (Result.m1873isSuccessimpl(obj)) {
            behaviorSubject.onNext(Optional.of(obj));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0193  */
    @Override // X.InterfaceC21068717Qc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final io.reactivex.Observable<kotlin.Pair<java.lang.String, android.view.View>> z50(android.content.Context r9, X.C17NM r10) {
        /*
            Method dump skipped, instructions count: 446
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C17ZX.z50(android.content.Context, X.17NM):io.reactivex.Observable");
    }
}
