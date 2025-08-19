package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.reflect.KMutableProperty1;

/* renamed from: X.1F4b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304981F4b<Object, Field> implements InterfaceC2304971F4a<Object, Field> {
    public final KMutableProperty1<Object, Field> LIZ;

    @Override // X.C11I8
    public final String getName() {
        return this.LIZ.getName();
    }

    @Override // X.InterfaceC2304971F4a
    public final Field LIZ(Object object) {
        return this.LIZ.get(object);
    }

    public C2304981F4b(MutablePropertyReference1Impl property) {
        Intrinsics.checkNotNullParameter(property, "property");
        this.LIZ = property;
    }

    @Override // X.InterfaceC2304971F4a
    public final Field LIZIZ(Object object) {
        Field fieldLIZ = LIZ(object);
        if (fieldLIZ != null) {
            return fieldLIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Field ");
        sb.append(getName());
        sb.append(" is not set");
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    @Override // X.C11I8
    public final Field LIZJ(Object object, Field field) {
        Field field2 = this.LIZ.get(object);
        if (field2 == null) {
            this.LIZ.set(object, field);
            return null;
        }
        if (Intrinsics.areEqual(field2, field)) {
            return null;
        }
        return field2;
    }
}
