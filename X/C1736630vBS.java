package X;

import com.bytedance.im.core.model.Message;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0vBS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1736630vBS implements ReadWriteProperty<Message, Boolean> {
    public boolean a;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        return Boolean.valueOf(this.a);
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Message thisRef, KProperty property, Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        this.a = zBooleanValue;
    }
}
