package X;

import com.bytedance.objectcontainer.ObjectContainer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QfM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C680170QfM {
    public static final C680150QfK LIZ(ObjectContainer objectContainer, Class cls) {
        AbstractC680330Qfc abstractC680330QfcLJIIIZ = objectContainer.LJIIIZ(cls);
        Intrinsics.checkExpressionValueIsNotNull(abstractC680330QfcLJIIIZ, "this.getLazy<T>(clazz, name)");
        return new C680150QfK(abstractC680330QfcLJIIIZ);
    }

    public static final C680160QfL LIZIZ(ObjectContainer objectContainer, Class cls) {
        return new C680160QfL(objectContainer.LJIILJJIL(cls));
    }
}
