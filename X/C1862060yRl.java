package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yRl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862060yRl {
    public final StringBuilder LIZ;
    public final List<AbstractC1860890yPs> LIZIZ;
    public final List<Integer> LIZJ;
    public boolean LIZLLL;
    public String LJ;

    public final C1859540yNh LIZ() {
        String string = this.LIZ.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return new C1859540yNh(string, this.LIZIZ, this.LIZJ);
    }

    public C1862060yRl(StringBuilder stringBuilder, List<AbstractC1860890yPs> spans, List<Integer> types) {
        Intrinsics.checkNotNullParameter(stringBuilder, "stringBuilder");
        Intrinsics.checkNotNullParameter(spans, "spans");
        Intrinsics.checkNotNullParameter(types, "types");
        this.LIZ = stringBuilder;
        this.LIZIZ = spans;
        this.LIZJ = types;
    }
}
