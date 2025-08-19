package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0gnx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1183900gnx<T> implements ReadWriteProperty<Object, T> {
    public final String a;
    public final /* synthetic */ C1183750gni b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        T t2 = (T) this.b.LIZ.get(this.a);
        Intrinsics.checkNotNull(t2, "null cannot be cast to non-null type T of com.ss.android.ugc.aweme.search.utils.BackingFieldDelegate.NonNullFieldDelegate");
        return t2;
    }

    public C1183900gnx(C1183750gni c1183750gni, String serializedName, T defaultValue) {
        Intrinsics.checkNotNullParameter(serializedName, "serializedName");
        Intrinsics.checkNotNullParameter(defaultValue, "defaultValue");
        this.b = c1183750gni;
        this.a = serializedName;
        c1183750gni.LIZ.put(serializedName, defaultValue);
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty<?> property, T value) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        this.b.LIZ.put(this.a, value);
    }
}
