package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0oPh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1476380oPh<T> implements C02OW<T> {
    public final List<T> a = new ArrayList();
    public T b;

    @Override // X.C02OW
    public final List<T> getListeners() {
        return this.a;
    }

    @Override // X.C02OW
    public final void bindDelegate(T t2) {
        this.b = t2;
    }

    @Override // X.C02OW
    public final void registerListener(T t2) {
        if (!((ArrayList) this.a).contains(t2)) {
            ((ArrayList) this.a).add(t2);
        }
    }
}
