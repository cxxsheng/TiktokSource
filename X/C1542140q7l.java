package X;

import com.bytedance.android.sif.initializer.SifBuilder;
import com.bytedance.android.sif.utils.SifLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0q7l, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1542140q7l implements ReadWriteProperty<Object, SifBuilder> {
    public SifBuilder a;
    public volatile boolean b;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final SifBuilder getValue(Object thisRef, KProperty<?> property) {
        SifBuilder sifBuilder;
        SifBuilder sifBuilder2;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.b && (sifBuilder2 = this.a) != null) {
            return sifBuilder2;
        }
        synchronized (this) {
            if (this.b && (sifBuilder = this.a) != null) {
                return sifBuilder;
            }
            SifLogger.e("Sif-", "sifBuilder is null", new Throwable());
            SifBuilder sifBuilder3 = this.a;
            if (sifBuilder3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("builder");
                return null;
            }
            return sifBuilder3;
        }
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty property, SifBuilder sifBuilder) {
        SifBuilder value = sifBuilder;
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Intrinsics.checkNotNullParameter(value, "value");
        synchronized (this) {
            this.a = value;
            this.b = true;
        }
    }
}
