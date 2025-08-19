package X;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import io.reactivex.Observable;
import io.reactivex.ObservableSource;
import io.reactivex.ObservableTransformer;
import io.reactivex.functions.Predicate;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wCm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1775890wCm extends AbstractC1778210wGW {
    public final BehaviorSubject<Lifecycle.Event> j;

    @Override // X.AbstractC1778210wGW
    public final void _$_clearFindViewByIdCache() {
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public /* synthetic */ void onDestroyView() {
        super.onDestroyView();
    }

    public AbstractC1775890wCm() {
        BehaviorSubject<Lifecycle.Event> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkExpressionValueIsNotNull(behaviorSubjectCreate, "BehaviorSubject.create<Lifecycle.Event>()");
        this.j = behaviorSubjectCreate;
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.j.onNext(Lifecycle.Event.ON_DESTROY);
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onPause() {
        super.onPause();
        this.j.onNext(Lifecycle.Event.ON_PAUSE);
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.j.onNext(Lifecycle.Event.ON_RESUME);
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onStart() {
        super.onStart();
        this.j.onNext(Lifecycle.Event.ON_START);
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onStop() {
        super.onStop();
        this.j.onNext(Lifecycle.Event.ON_STOP);
    }

    @Override // X.AbstractC1778210wGW, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.j.onNext(Lifecycle.Event.ON_CREATE);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0sVB] */
    public final C1633540sVB vV(final Lifecycle.Event event) {
        Observable<Lifecycle.Event> observableFilter = this.j.filter(new Predicate<Object>() { // from class: X.0jIh
            @Override // io.reactivex.functions.Predicate
            public final boolean test(Object obj) {
                return Intrinsics.areEqual(obj, event);
            }
        });
        Intrinsics.checkExpressionValueIsNotNull(observableFilter, "lifecycle.filter { lifec…lifecycleEvent == event }");
        return new ObservableTransformer<T, T>(observableFilter) { // from class: X.0sVB
            public final Observable<?> a;

            {
                this.a = observableFilter;
            }

            @Override // io.reactivex.ObservableTransformer
            public final ObservableSource<T> apply(Observable<T> observable) {
                Observable<T> observableTakeUntil = observable.takeUntil(this.a);
                Intrinsics.checkExpressionValueIsNotNull(observableTakeUntil, "upstream.takeUntil(observable)");
                return observableTakeUntil;
            }
        };
    }
}
