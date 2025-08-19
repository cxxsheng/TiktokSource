package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0gny, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183910gny<T> implements ReadWriteProperty<Object, T> {
    public final String a;
    public final /* synthetic */ C1183750gni b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        T t2 = (T) this.b.LIZ.get(this.a);
        if (t2 == null) {
            return null;
        }
        return t2;
    }

    public C1183910gny(C1183750gni c1183750gni, String serializedName, T t2) {
        Intrinsics.checkNotNullParameter(serializedName, "serializedName");
        this.b = c1183750gni;
        this.a = serializedName;
        if (t2 != null) {
            c1183750gni.LIZ.put(serializedName, t2);
        }
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        this.b.LIZ.put(this.a, t2);
    }
}
