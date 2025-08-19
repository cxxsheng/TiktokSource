package X;

import com.bytedance.live.datacontext.MutableMemberConfig;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rnT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606440rnT<T> extends AbstractC1606480rnX<T> implements InterfaceC1162204Zt<T> {
    public final PublishSubject LIZLLL;
    public final Observable<T> LJ;

    @Override // X.InterfaceC1162304Zu
    public final Observable<T> onValueChanged() {
        return this.LJ;
    }

    @Override // X.AbstractC1606480rnX
    public final void LIZ() {
        this.LIZLLL.onComplete();
    }

    @Override // X.AbstractC1606480rnX
    public final void LIZIZ(T next) {
        Intrinsics.checkNotNullParameter(next, "next");
        this.LIZLLL.onNext(next);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1606440rnT(MutableMemberConfig<T> config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        Observable<T> observableCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(observableCreate, "create()");
        this.LIZLLL = observableCreate;
        Scheduler scheduler = config.LIZJ;
        if (scheduler != null) {
            observableCreate = observableCreate.observeOn(scheduler);
            Intrinsics.checkNotNullExpressionValue(observableCreate, "{\n            observeOn(observeOn)\n        }");
        }
        this.LJ = observableCreate;
    }
}
