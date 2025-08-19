package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jkE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1296910jkE {
    public String LIZ = "";
    public String LIZIZ = "";
    public String LIZJ = "";
    public long LIZLLL;
    public long LJ;

    public final void LIZIZ() {
        if (!Intrinsics.areEqual(this, C1296900jkD.LIZLLL) && this.LIZLLL == 0) {
            this.LIZLLL = System.currentTimeMillis();
        }
    }

    public final void LIZ(String str) {
        if (str != null && !Intrinsics.areEqual(this, C1296900jkD.LIZLLL) && this.LIZLLL > 0) {
            this.LIZIZ = str;
        }
    }
}
