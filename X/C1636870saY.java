package X;

import io.reactivex.functions.BiConsumer;

/* renamed from: X.0saY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1636870saY<T1, T2> implements BiConsumer {
    public final /* synthetic */ C21078917Ua a;

    public C1636870saY(C21078917Ua c21078917Ua) {
        this.a = c21078917Ua;
    }

    @Override // io.reactivex.functions.BiConsumer
    public final void accept(Object obj, Object obj2) {
        Throwable th = (Throwable) obj2;
        if (th != null) {
            this.a.LIZJ(th);
        } else {
            if (obj == null) {
                return;
            }
            this.a.LIZ(obj.toString());
        }
    }
}
