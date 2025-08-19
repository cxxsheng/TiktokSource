package X;

import io.reactivex.functions.Consumer;
import org.reactivestreams.Subscription;

/* renamed from: X.0sQe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1630730sQe implements Consumer<Subscription> {
    @Override // io.reactivex.functions.Consumer
    public final void accept(Subscription subscription) {
        subscription.request(Long.MAX_VALUE);
    }
}
