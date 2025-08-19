package X;

import com.bytedance.ies.sdk.widgets.DataCenter;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17zZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21253017zZ<Env, T> implements ReadWriteProperty<Env, T> {
    public final DataCenter a;
    public final String b;
    public final T c;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final T getValue(Env env, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.b.length() > 0) {
            return (T) this.a.get(this.b, (String) this.c);
        }
        return this.c;
    }

    public C21253017zZ(DataCenter dataCenter, String key, T t2) {
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        Intrinsics.checkNotNullParameter(key, "key");
        this.a = dataCenter;
        this.b = key;
        this.c = t2;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Env env, KProperty<?> property, T t2) {
        Intrinsics.checkNotNullParameter(property, "property");
        if (this.b.length() == 0) {
            return;
        }
        if (t2 instanceof InterfaceC21248217yn) {
            this.a.lambda$put$1(this.b, ((InterfaceC21248217yn) t2).getFlexInstance());
        } else {
            this.a.lambda$put$1(this.b, t2);
        }
    }
}
