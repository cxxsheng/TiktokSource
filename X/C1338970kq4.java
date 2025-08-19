package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0kq4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1338970kq4<V, T extends V> extends AbstractC1338960kq3<V, T> {
    @Override // X.AbstractC1338960kq3
    public final T LIZ(InterfaceC1338980kq5<V> owner) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        T t2 = (T) owner.LIZJ(this.LIZ, this.LIZIZ);
        if (t2 == null) {
            return null;
        }
        if (!this.LIZIZ.isInstance(t2)) {
            if (!(owner instanceof C02O2)) {
                return null;
            }
            t2 = (T) ((C02O2) owner).LIZIZ(t2, this.LIZ, this.LIZIZ);
            if (!this.LIZIZ.isInstance(t2) || t2 == null) {
                return null;
            }
        }
        return t2;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1338970kq4(String k, KClass<T> type) {
        super(k, type);
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    @Override // X.AbstractC1338960kq3
    public final void LIZIZ(InterfaceC1338980kq5<V> owner, T t2) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        if (t2 == null) {
            owner.LIZ(null, this.LIZ, this.LIZIZ);
        } else {
            if (!this.LIZIZ.isInstance(t2)) {
                return;
            }
            owner.LIZ(t2, this.LIZ, this.LIZIZ);
        }
    }
}
