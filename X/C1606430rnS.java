package X;

import com.bytedance.live.datacontext.MutableMemberConfig;
import io.reactivex.Observable;
import io.reactivex.Scheduler;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rnS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606430rnS<T> extends AbstractC1606480rnX<T> implements InterfaceC1162704Zy<T> {
    public final PublishSubject LIZLLL;
    public final Observable<AbstractC1443570nYm<T>> LJ;

    @Override // X.InterfaceC1162304Zu
    public final Observable<AbstractC1443570nYm<T>> onValueChanged() {
        return this.LJ;
    }

    @Override // X.AbstractC1606480rnX
    public final void LIZ() {
        this.LIZLLL.onComplete();
    }

    @Override // X.AbstractC1606480rnX
    public final void LIZIZ(T t2) {
        this.LIZLLL.onNext(C1579790r6U.LIZ(t2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1606430rnS(MutableMemberConfig<T> config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        this.LIZLLL = publishSubjectCreate;
        Scheduler scheduler = config.LIZJ;
        if (scheduler != null) {
            publishSubjectCreate = (Observable<AbstractC1443570nYm<T>>) publishSubjectCreate.observeOn(scheduler);
            Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "{\n            observeOn(observeOn)\n        }");
        }
        this.LJ = publishSubjectCreate;
    }
}
