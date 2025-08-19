package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Pz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21068417Pz {
    public static final void LIZ(AbstractC1649920svb abstractC1649920svb, final boolean z) {
        Intrinsics.checkNotNullParameter(abstractC1649920svb, "<this>");
        abstractC1649920svb.LIZ(new AbstractC21067417Pp(z) { // from class: X.17Py
            public final boolean a;

            @Override // X.AbstractC21067417Pp
            public final Boolean LJIIJ() {
                return Boolean.valueOf(this.a);
            }

            {
                this.a = z;
            }
        });
    }
}
