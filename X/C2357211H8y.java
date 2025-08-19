package X;

import rx.internal.subscriptions.SequentialSubscription;

/* renamed from: X.1H8y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2357211H8y implements InterfaceC2356081H4p {
    public final SequentialSubscription a = new SequentialSubscription();

    @Override // X.InterfaceC2356081H4p
    public final boolean isUnsubscribed() {
        return this.a.isUnsubscribed();
    }

    @Override // X.InterfaceC2356081H4p
    public final void unsubscribe() {
        this.a.unsubscribe();
    }

    public final void LIZ(InterfaceC2356081H4p interfaceC2356081H4p) {
        if (interfaceC2356081H4p != null) {
            this.a.update(interfaceC2356081H4p);
            return;
        }
        throw new IllegalArgumentException("Subscription can not be null");
    }
}
