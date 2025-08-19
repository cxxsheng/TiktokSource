package X;

import androidx.lifecycle.ViewModel;
import io.reactivex.subjects.BehaviorSubject;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lLE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1358290lLE extends ViewModel {
    public final BehaviorSubject<Pair<Boolean, Boolean>> a;
    public final BehaviorSubject<Pair<Boolean, Boolean>> b;

    @Override // androidx.lifecycle.ViewModel
    public final void onCleared() {
        this.a.onComplete();
        this.b.onComplete();
    }

    public C1358290lLE() {
        BehaviorSubject<Pair<Boolean, Boolean>> behaviorSubjectCreate = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate, "create(...)");
        this.a = behaviorSubjectCreate;
        BehaviorSubject<Pair<Boolean, Boolean>> behaviorSubjectCreate2 = BehaviorSubject.create();
        Intrinsics.checkNotNullExpressionValue(behaviorSubjectCreate2, "create(...)");
        this.b = behaviorSubjectCreate2;
    }
}
