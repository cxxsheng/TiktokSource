package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17P3, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17P3<T> implements C17P4<T> {
    public final String LIZ;

    @Override // X.C17P4
    public final String getName() {
        return this.LIZ;
    }

    public C17P3(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }
}
