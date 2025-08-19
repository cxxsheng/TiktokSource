package X;

import Y.AActionS587S0100000_24;
import com.ss.android.ugc.aweme.comment.model.Comment;
import io.reactivex.Observable;
import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dZT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1059600dZT<T> implements InterfaceC1043720d9r<T> {
    public final PublishSubject<T> LIZ;
    public int LIZIZ;

    @Override // X.InterfaceC1043720d9r
    public final int LIZJ() {
        return this.LIZIZ;
    }

    public C1059600dZT() {
        PublishSubject<T> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZ = publishSubjectCreate;
    }

    @Override // X.InterfaceC1043720d9r
    public final Observable<T> LIZ() {
        this.LIZIZ++;
        Observable<T> observableDoOnDispose = this.LIZ.hide().doOnDispose(new AActionS587S0100000_24(this, 0));
        Intrinsics.checkNotNullExpressionValue(observableDoOnDispose, "doOnDispose(...)");
        return observableDoOnDispose;
    }

    @Override // X.InterfaceC1043720d9r
    public final void LIZIZ(Comment t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
        this.LIZ.onNext(t2);
    }
}
