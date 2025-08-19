package X;

import Y.AConsumerS137S0100000_50;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.subjects.MaybeSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1G9X, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1G9X<T> extends C1G9W<T> implements InterfaceC390510FCs<T> {
    public MaybeSubject<T> LJ;
    public Maybe<T> LJFF;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1G9X(C971000bGZ<T> config) {
        Maybe<T> maybeObserveOn;
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        MaybeSubject<T> maybeSubjectCreate = MaybeSubject.create();
        Intrinsics.checkNotNullExpressionValue(maybeSubjectCreate, "create()");
        this.LJ = maybeSubjectCreate;
        Scheduler scheduler = config.LIZJ;
        if (scheduler != null && (maybeObserveOn = maybeSubjectCreate.observeOn(scheduler)) != null) {
            maybeSubjectCreate = maybeObserveOn;
        }
        this.LJFF = maybeSubjectCreate;
    }

    @Override // X.InterfaceC390510FCs
    public final void LIZ(Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        T t2 = this.LIZIZ;
        if (this.LIZJ.LIZIZ() && t2 != null) {
            action.invoke(t2);
            return;
        }
        Maybe maybe = this.LJFF;
        if (maybe == null) {
            maybe = C1629670sOw.a;
            Intrinsics.checkNotNullExpressionValue(maybe, "empty()");
        }
        maybe.subscribe(new AConsumerS137S0100000_50((Function1) action, 25));
    }
}
