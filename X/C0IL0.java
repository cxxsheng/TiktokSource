package X;

import java.util.Arrays;

/* renamed from: X.0IL0, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IL0 extends C0IKU {
    public final String[] LJ;
    public String LJFF;

    @Override // X.C0IKU, X.InterfaceC469260ILp
    public final boolean LIZJ() {
        return true;
    }

    @Override // X.C0IKU, X.InterfaceC469260ILp
    public final String getUrl() {
        return this.LJFF;
    }

    @Override // X.C0IKU, X.InterfaceC469260ILp
    public final void setUrl(String str) {
        this.LJFF = str;
    }

    public final boolean equals(Object obj) {
        if (obj instanceof C0IL0) {
            C0IL0 c0il0 = (C0IL0) obj;
            if (c0il0.LJFF.equals(this.LJFF) && Arrays.equals(c0il0.LJ, this.LJ)) {
                return true;
            }
            return false;
        }
        return false;
    }

    public C0IL0(String str, String[] strArr) {
        this.LJ = strArr;
        this.LJFF = str;
    }
}
