package X;

import io.reactivex.Observable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0M92, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0M92 implements C0M97 {
    public final List<C0M99> LIZ;

    @Override // X.C0M97
    public final Observable<List<C0M99>> request() {
        Observable<List<C0M99>> observableJust = Observable.just(this.LIZ);
        Intrinsics.checkNotNullExpressionValue(observableJust, "just(...)");
        return observableJust;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0M92(List<? extends C0M99> categories) {
        Intrinsics.checkNotNullParameter(categories, "categories");
        this.LIZ = categories;
    }
}
