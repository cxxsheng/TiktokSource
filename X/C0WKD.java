package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WKD, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WKD extends AbstractC825440WJn {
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
        return 18;
    }

    @Override // X.AbstractC825440WJn
    public final String LJIIIIZZ() {
        return this.LJIILJJIL;
    }

    public C0WKD(String type, String detail) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(detail, "detail");
        this.LJIILJJIL = type;
        this.LJIILL = detail;
    }
}
