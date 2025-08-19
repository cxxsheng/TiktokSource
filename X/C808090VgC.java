package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.0VgC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808090VgC {
    public static InterfaceC808080VgB LIZ;

    public static InterfaceC744602oj LIZ(KClass clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        InterfaceC808080VgB interfaceC808080VgB = LIZ;
        if (interfaceC808080VgB == null) {
            Intrinsics.throwUninitializedPropertyAccessException("host");
            interfaceC808080VgB = null;
        }
        return interfaceC808080VgB.get(clazz);
    }
}
