package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zDH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1891520zDH {
    public final String LIZ;
    public C1891520zDH LIZIZ;
    public C1891520zDH LIZJ;

    public final C1891520zDH LIZ() {
        C1891520zDH c1891520zDHLIZ;
        C1891520zDH c1891520zDH = this.LIZJ;
        if (c1891520zDH == null || (c1891520zDHLIZ = c1891520zDH.LIZ()) == null) {
            return this;
        }
        return c1891520zDHLIZ;
    }

    public C1891520zDH(String domain) {
        Intrinsics.checkNotNullParameter(domain, "domain");
        this.LIZ = domain;
        this.LIZIZ = null;
        this.LIZJ = null;
    }
}
