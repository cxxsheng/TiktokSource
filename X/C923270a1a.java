package X;

import java.lang.reflect.Type;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0a1a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C923270a1a implements InterfaceC923310a1e {
    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Zkp] */
    @Override // X.InterfaceC923310a1e
    public final <T> ReadOnlyProperty<Object, T> LIZ(final String name, final T t2, final Type type, final boolean z, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(property, "property");
        Boolean bool = C912850Zkm.LIZ;
        final ?? r0 = new Function0() { // from class: X.0Zkp
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C912850Zkm.LIZ(name, t2, type, z);
            }
        };
        return new ReadOnlyProperty(r0) { // from class: X.0a1b
            public final Function0<T> a;

            {
                Intrinsics.checkNotNullParameter(r0, "getValue");
                this.a = r0;
            }

            @Override // kotlin.properties.ReadOnlyProperty
            public final T getValue(Object obj, KProperty<?> property2) {
                Intrinsics.checkNotNullParameter(property2, "property");
                return this.a.invoke();
            }
        };
    }
}
