package X;

import com.ss.android.ugc.aweme.setting.UserPublishActiveness;
import io.reactivex.Flowable;
import io.reactivex.functions.Function;
import io.reactivex.internal.operators.flowable.FlowableFlatMap;
import org.reactivestreams.Publisher;

/* renamed from: X.0sSX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1631900sSX<T, U> extends Flowable<U> {
    public final Publisher<T> b;
    public final Function<? super T, ? extends Publisher<? extends U>> c;
    public final boolean d;
    public final int e = UserPublishActiveness.INVALID_VALUE;
    public final int f;

    @Override // io.reactivex.Flowable
    public final void LJJIJL(InterfaceC1631510sRu<? super U> interfaceC1631510sRu) {
        if (C1631880sSV.LIZ(this.b, interfaceC1631510sRu, this.c)) {
            return;
        }
        this.b.subscribe(new FlowableFlatMap.MergeSubscriber(interfaceC1631510sRu, this.c, this.d, this.e, this.f));
    }

    public C1631900sSX(Publisher publisher, Function function, boolean z, int i) {
        this.b = publisher;
        this.c = function;
        this.d = z;
        this.f = i;
    }
}
