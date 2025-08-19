package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WK0, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WK0 extends AbstractC825440WJn {
    public final String LJIILJJIL;
    public final String LJIILL;

    @Override // X.AbstractC825440WJn
    public final void LIZ(StringBuilder queryBuilder) {
        Intrinsics.checkNotNullParameter(queryBuilder, "queryBuilder");
    }

    @Override // X.AbstractC825440WJn
    public final int LIZLLL() {
        return 6000;
    }

    @Override // X.AbstractC825440WJn
    public final String LJFF() {
        return "";
    }

    @Override // X.AbstractC825440WJn
    public final int LJI() {
        return 17;
    }

    @Override // X.AbstractC825440WJn
    public final String LJIIIIZZ() {
        return this.LJIILL;
    }

    public C0WK0(String decision, String subtype) {
        Intrinsics.checkNotNullParameter(decision, "decision");
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        this.LJIILJJIL = decision;
        this.LJIILL = subtype;
    }
}
