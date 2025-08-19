package X;

import com.ss.android.ugc.aweme.im.service.model.IMContact;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0XaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855420XaL implements ReadWriteProperty<IMContact, Boolean> {
    public boolean a;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object thisRef, KProperty property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        return Boolean.valueOf(this.a);
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(IMContact thisRef, KProperty property, Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        this.a = zBooleanValue;
    }
}
