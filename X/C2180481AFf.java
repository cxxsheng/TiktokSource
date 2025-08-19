package X;

import Y.AFunctionS238S0000000_38;
import Y.AFunctionS477S0100000_46;
import Y.ARunnableS169S0200000_38;
import androidx.lifecycle.LiveData;
import androidx.paging.PagedList;
import com.bytedance.ies.fluent.lifecycle.FluentType;
import com.bytedance.ies.fluent.net.RequestType;
import com.bytedance.ies.fluent.net.RetryType;
import com.bytedance.ies.fluent.status.RefreshStatus;
import io.reactivex.Observable;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS571S0200000_46;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2180481AFf<Item, Response, RequestParam> extends C2180431AFa<Item> {
    public static final /* synthetic */ int LJIILL = 0;
    public final C2180631AFu<Item, Response, RequestParam> LIZJ;
    public final C1ADK<RequestParam> LIZLLL;
    public final FluentType LJ;
    public LiveData<PagedList<Item>> LJFF;
    public final CompositeDisposable LJI;
    public List<Runnable> LJII;
    public final List<Runnable> LJIIIIZZ;
    public boolean LJIIIZ;
    public final C10KZ LJIIJ;
    public final PublishSubject<Boolean> LJIIJJI;
    public final Lazy LJIIL;
    public final Lazy LJIILIIL;
    public final Map<Item, C2180431AFa<Item>> LJIILJJIL;

    public final Observable<C10FP> LIZ() {
        Observable<C10FP> observableDelay = this.LIZLLL.LIZ.filter(new Predicate() { // from class: X.10FJ
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                C1ADL it = (C1ADL) obj;
                Intrinsics.checkNotNullParameter(it, "it");
                if (it.LIZ.LIZ() != RequestType.INIT && it.LIZ.LIZ() != RequestType.REFRESH) {
                    return false;
                }
                return true;
            }
        }).map(new AFunctionS238S0000000_38(1)).delay(new AFunctionS477S0100000_46(this, 0));
        Intrinsics.checkNotNullExpressionValue(observableDelay, "eventDispatcher.provideS…          }\n            }");
        return observableDelay;
    }

    public final void LIZJ(RetryType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        C1ADK<RequestParam> c1adk = this.LIZLLL;
        c1adk.getClass();
        if (!c1adk.LJ.isRefreshing()) {
            c1adk.LJFF = false;
            c1adk.LIZIZ.onNext(type);
        }
    }

    public final void LIZIZ(boolean z, boolean z2) {
        C1ADK<RequestParam> c1adk = this.LIZLLL;
        if (c1adk.LJ.isRefreshing()) {
            if (!z2) {
                return;
            }
        } else {
            if (z2) {
            }
            c1adk.LJFF = z;
            c1adk.LIZJ.onNext(Boolean.valueOf(z));
        }
        c1adk.LJ = RefreshStatus.FAILED;
        c1adk.LJFF = z;
        c1adk.LIZJ.onNext(Boolean.valueOf(z));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.10KZ] */
    public C2180481AFf(C2180631AFu component, C1ADK eventDispatcher, InterfaceC2180461AFd cache, FluentType fluentType) {
        super(cache);
        Intrinsics.checkNotNullParameter(component, "component");
        Intrinsics.checkNotNullParameter(eventDispatcher, "eventDispatcher");
        Intrinsics.checkNotNullParameter(cache, "cache");
        Intrinsics.checkNotNullParameter(fluentType, "fluentType");
        this.LIZJ = component;
        this.LIZLLL = eventDispatcher;
        this.LJ = fluentType;
        this.LJI = new CompositeDisposable();
        this.LJII = new ArrayList();
        this.LJIIIIZZ = new ArrayList();
        this.LJIIJ = new Executor() { // from class: X.10KZ
            @Override // java.util.concurrent.Executor
            public final void execute(Runnable runnable) {
                C2180481AFf this$0 = this.a;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                AndroidSchedulers.mainThread().scheduleDirect(new ARunnableS169S0200000_38(this$0, runnable, 0));
            }
        };
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create<Boolean>()");
        this.LJIIJJI = publishSubjectCreate;
        this.LJIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(cache, (InterfaceC2180461AFd<Object>) this, (C2180481AFf<Object, Object, Object>) 16));
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS571S0200000_46(this, (C2180481AFf<Object, Object, Object>) cache, (InterfaceC2180461AFd<Object>) 15));
        this.LJIILJJIL = new LinkedHashMap();
    }
}
