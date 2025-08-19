package X;

import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

/* renamed from: X.0WKG, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WKG extends AbstractC825440WJn {
    public final String LJIILJJIL;
    public final String LJIILL;
    public final String LJIILLIIL;
    public final String LJIIZILJ;
    public final String LJIJ;
    public final boolean LJIJI;
    public final String LJIJJ;

    @Override // X.AbstractC825440WJn
    public final int LIZLLL() {
        return 6000;
    }

    @Override // X.AbstractC825440WJn
    public final String LJFF() {
        return "verify_identity";
    }

    @Override // X.AbstractC825440WJn
    public final int LJI() {
        return 14;
    }

    @Override // X.AbstractC825440WJn
    public final String LJIIIIZZ() {
        return "identity_two_elements_face";
    }

    @Override // X.AbstractC825440WJn
    public final void LIZ(StringBuilder queryBuilder) {
        Intrinsics.checkNotNullParameter(queryBuilder, "queryBuilder");
        StringsKt.clear(queryBuilder);
        C825650WKi c825650WKi = C825650WKi.LIZ;
        queryBuilder.append(C825650WKi.LIZJ("verify_identity", "report_url"));
    }

    public C0WKG(String scene, String flow, String source, String detail, String ticket, String subType, boolean z) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(flow, "flow");
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(detail, "detail");
        Intrinsics.checkNotNullParameter(ticket, "ticket");
        Intrinsics.checkNotNullParameter(subType, "subType");
        this.LJIILJJIL = scene;
        this.LJIILL = flow;
        this.LJIILLIIL = source;
        this.LJIIZILJ = detail;
        this.LJIJ = ticket;
        this.LJIJI = z;
        this.LJIJJ = subType;
    }
}
