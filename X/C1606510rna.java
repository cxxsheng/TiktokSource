package X;

import Y.AConsumerS119S0100000_32;
import com.bytedance.live.datacontext.ConstantMember;
import com.bytedance.live.datacontext.ConstantMemberConfig;
import io.reactivex.Maybe;
import io.reactivex.Scheduler;
import io.reactivex.subjects.MaybeSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606510rna<T> extends ConstantMember<T> implements InterfaceC1702306eo<T> {
    public MaybeSubject<T> LJ;
    public Maybe<T> LJFF;

    @Override // X.InterfaceC1702506eq
    public final Maybe<T> LIZIZ() {
        Maybe<T> maybe = this.LJFF;
        if (maybe == null) {
            C1629670sOw c1629670sOw = C1629670sOw.a;
            Intrinsics.checkNotNullExpressionValue(c1629670sOw, "empty()");
            return c1629670sOw;
        }
        return maybe;
    }

    @Override // com.bytedance.live.datacontext.ConstantMember
    public final void LJ() {
        MaybeSubject<T> maybeSubject = this.LJ;
        if (maybeSubject != null) {
            maybeSubject.onComplete();
        }
        this.LJ = null;
        this.LJFF = null;
    }

    @Override // com.bytedance.live.datacontext.ConstantMember
    public final void LJFF(T next) {
        Intrinsics.checkNotNullParameter(next, "next");
        MaybeSubject<T> maybeSubject = this.LJ;
        if (maybeSubject != null) {
            maybeSubject.onSuccess(next);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1606510rna(ConstantMemberConfig<T> config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Maybe<T> maybeCreate = MaybeSubject.create();
        Intrinsics.checkNotNullExpressionValue(maybeCreate, "create()");
        this.LJ = maybeCreate;
        Scheduler scheduler = config.LIZJ;
        if (scheduler != null) {
            maybeCreate = maybeCreate.observeOn(scheduler);
            Intrinsics.checkNotNullExpressionValue(maybeCreate, "{\n            observeOn(observeOn)\n        }");
        }
        this.LJFF = maybeCreate;
    }

    @Override // X.InterfaceC1702306eo
    public final void LIZ(Function1<? super T, Unit> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        T t2 = this.LIZIZ;
        if (hasValue() && t2 != null) {
            action.invoke(t2);
        } else {
            LIZIZ().subscribe(new AConsumerS119S0100000_32((Function1) action, 434));
        }
    }
}
