package X;

import com.bytedance.android.live.core.arch.mvvm.Property;
import io.reactivex.Observer;
import io.reactivex.disposables.Disposable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Ah, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1860407Ah<UpType, DownType> extends Property<DownType> implements Observer<UpType> {
    public final Property<UpType> a;
    public final Function1<UpType, DownType> b;
    public final PublishSubject<DownType> c;

    @Override // io.reactivex.Observer
    public final void onComplete() {
        this.c.onComplete();
    }

    @Override // com.bytedance.android.live.core.arch.mvvm.Property
    public final DownType getValue() {
        return (DownType) this.b.invoke(this.a.getValue());
    }

    @Override // io.reactivex.Observer
    public final void onError(Throwable e) {
        Intrinsics.checkNotNullParameter(e, "e");
        this.c.onError(e);
    }

    @Override // io.reactivex.Observer
    public final void onSubscribe(Disposable d) {
        Intrinsics.checkNotNullParameter(d, "d");
        this.c.onSubscribe(d);
    }

    @Override // io.reactivex.Observable
    public final void subscribeActual(Observer<? super DownType> observer) {
        Intrinsics.checkNotNullParameter(observer, "observer");
        this.c.subscribe(observer);
    }

    @Override // io.reactivex.Observer
    public final void onNext(UpType t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.c.onNext(this.b.invoke(t2));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1860407Ah(Property<UpType> upProperty, Function1<? super UpType, ? extends DownType> mapAction) {
        Intrinsics.checkNotNullParameter(upProperty, "upProperty");
        Intrinsics.checkNotNullParameter(mapAction, "mapAction");
        PublishSubject<DownType> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.a = upProperty;
        this.b = mapAction;
        this.c = publishSubjectCreate;
        upProperty.subscribe(this);
    }
}
