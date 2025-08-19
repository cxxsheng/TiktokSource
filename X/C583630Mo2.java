package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mo2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public class C583630Mo2 {
    public final Object LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C583630Mo2(Object inner) {
        Intrinsics.checkNotNullParameter(inner, "inner");
        this.LIZ = inner;
    }

    public final boolean equals(Object obj) {
        C583630Mo2 c583630Mo2;
        Object obj2 = this.LIZ;
        Object obj3 = null;
        if ((obj instanceof C583630Mo2) && (c583630Mo2 = (C583630Mo2) obj) != null) {
            obj3 = c583630Mo2.LIZ;
        }
        return Intrinsics.areEqual(obj2, obj3);
    }
}
