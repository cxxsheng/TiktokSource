package X;

import com.ss.android.ugc.aweme.comment.model.Comment;
import io.reactivex.Observable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d9s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1043730d9s implements InterfaceC1043720d9r<Object> {
    public static final C1043730d9s LIZ = new C1043730d9s();

    @Override // X.InterfaceC1043720d9r
    public final void LIZIZ(Comment t2) {
        Intrinsics.checkNotNullParameter(t2, "t");
    }

    @Override // X.InterfaceC1043720d9r
    public final int LIZJ() {
        return 0;
    }

    @Override // X.InterfaceC1043720d9r
    public final Observable<Object> LIZ() {
        Observable<Object> observableEmpty = Observable.empty();
        Intrinsics.checkNotNullExpressionValue(observableEmpty, "empty(...)");
        return observableEmpty;
    }
}
