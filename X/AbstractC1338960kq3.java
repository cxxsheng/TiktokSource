package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KProperty;

/* renamed from: X.0kq3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public abstract class AbstractC1338960kq3<V, T extends V> {
    public final String LIZ;
    public final KClass<T> LIZIZ;

    public abstract T LIZ(InterfaceC1338980kq5<V> interfaceC1338980kq5);

    public abstract void LIZIZ(InterfaceC1338980kq5<V> interfaceC1338980kq5, T t2);

    public AbstractC1338960kq3(String k, KClass<T> type) {
        Intrinsics.checkNotNullParameter(k, "k");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = k;
        this.LIZIZ = type;
    }

    public final void LIZJ(InterfaceC1338980kq5<V> owner, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(owner, "owner");
        Intrinsics.checkNotNullParameter(property, "property");
        LIZIZ(owner, t2);
    }
}
