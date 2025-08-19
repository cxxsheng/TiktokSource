package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zT9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1901360zT9<T> {
    public final Class<T> LIZ;

    public C1901360zT9(Class<T> clazz) {
        Intrinsics.checkNotNullParameter(clazz, "clazz");
        this.LIZ = clazz;
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0zT8] */
    public final C1901340zT7<T> LIZ(String methodName, Class<?>[] paramTypes) {
        Intrinsics.checkNotNullParameter(methodName, "methodName");
        Intrinsics.checkNotNullParameter(paramTypes, "paramTypes");
        final Class<T> cls = this.LIZ;
        return new Object(cls) { // from class: X.0zT8
            public final Class<T> LIZ;
            public final Object LIZIZ;

            {
                Intrinsics.checkNotNullParameter(cls, "clazz");
                this.LIZ = cls;
                this.LIZIZ = null;
            }

            public final C1901340zT7<T> LIZ(String methodName2, Class<?>[] paramTypes2) {
                Intrinsics.checkNotNullParameter(methodName2, "methodName");
                Intrinsics.checkNotNullParameter(paramTypes2, "paramTypes");
                return new C1901340zT7<>(this.LIZIZ, methodName2, paramTypes2, this.LIZ);
            }
        }.LIZ(methodName, paramTypes);
    }
}
