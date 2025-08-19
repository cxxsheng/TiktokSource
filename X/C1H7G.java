package X;

import rx.Observable;

/* renamed from: X.1H7G, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1H7G implements InterfaceC2214731BfQ<Object, Observable<Object>> {
    public final /* synthetic */ InterfaceC2214731BfQ a;

    public C1H7G(InterfaceC2214731BfQ interfaceC2214731BfQ) {
        this.a = interfaceC2214731BfQ;
    }

    @Override // X.InterfaceC2214731BfQ
    public final Observable<Object> call(Object obj) {
        return Observable.from((Iterable) this.a.call(obj));
    }
}
