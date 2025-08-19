package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07Rr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public class C1905607Rr extends C1904207Rd {
    public int r;

    @Override // X.C1904207Rd
    public void LIZLLL(C07RT holder, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.n = z;
        if (z) {
            i = 1;
        } else {
            i = 2;
        }
        this.r = i;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1905607Rr(String title, int i, String str, int i2) {
        boolean z;
        boolean z2;
        String description = str;
        description = (i2 & 4) != 0 ? "" : description;
        if ((i2 & 16) != 0) {
            z = true;
        } else {
            z = false;
        }
        String disableToast = (i2 & 32) == 0 ? null : "";
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(disableToast, "disableToast");
        if (i == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        super(z2, false, z, title, description, disableToast, 64);
        this.r = i;
    }
}
