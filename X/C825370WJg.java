package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WJg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825370WJg extends AbstractC825440WJn {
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
        return 16;
    }

    @Override // X.AbstractC825440WJn
    public final String LJIIIIZZ() {
        return this.LJIILL;
    }

    @Override // X.AbstractC825440WJn
    public final boolean LIZIZ() {
        return C0WL7.LJ();
    }

    public C825370WJg(String detail, String type) {
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LJIILJJIL = detail;
        this.LJIILL = type;
    }
}
