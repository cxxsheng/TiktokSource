package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0r6U, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1579790r6U {
    public static final <T> AbstractC1443570nYm<T> LIZ(T t2) {
        if (t2 != null) {
            return new C1579780r6T(t2);
        }
        return C1443580nYn.LIZ;
    }

    public static final <T> T LIZIZ(AbstractC1443570nYm<? extends T> abstractC1443570nYm) {
        Intrinsics.checkNotNullParameter(abstractC1443570nYm, "<this>");
        if (abstractC1443570nYm instanceof C1579780r6T) {
            return ((C1579780r6T) abstractC1443570nYm).LIZ;
        }
        return null;
    }
}
