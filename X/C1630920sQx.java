package X;

import io.reactivex.Flowable;
import io.reactivex.Single;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.operators.flowable.FlowableRetryWhen;
import io.reactivex.internal.operators.single.SingleToFlowable;

/* renamed from: X.0sQx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630920sQx<T> {
    public final Single<T> LIZ;

    public C1630920sQx(Single<T> single) {
        this.LIZ = single;
    }

    public final C1630860sQr LIZ(Function function) {
        Flowable<T> singleToFlowable;
        if (this instanceof InterfaceC1630900sQv) {
            singleToFlowable = ((InterfaceC1630900sQv) this.LIZ).LIZ();
        } else {
            singleToFlowable = new SingleToFlowable<>(this.LIZ);
        }
        ObjectHelper.requireNonNull(function, "handler is null");
        return new C1630860sQr(new FlowableRetryWhen(singleToFlowable, function));
    }
}
