package X;

import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0QfL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680160QfL implements ReadOnlyProperty<Object, Object> {
    public final /* synthetic */ AbstractC680330Qfc a;

    public C680160QfL(AbstractC680330Qfc abstractC680330Qfc) {
        this.a = abstractC680330Qfc;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty<?> kProperty) {
        AbstractC680330Qfc abstractC680330Qfc = this.a;
        if (abstractC680330Qfc != null) {
            return abstractC680330Qfc.LIZIZ();
        }
        return null;
    }
}
