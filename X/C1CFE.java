package X;

import android.content.res.Resources;

/* renamed from: X.1CFE, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1CFE {
    public final Resources LIZ;
    public final Resources.Theme LIZIZ;

    public final int hashCode() {
        return C0HKO.LIZIZ(this.LIZ, this.LIZIZ);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C1CFE.class != obj.getClass()) {
            return false;
        }
        C1CFE c1cfe = (C1CFE) obj;
        if (this.LIZ.equals(c1cfe.LIZ) && C0HKO.LIZ(this.LIZIZ, c1cfe.LIZIZ)) {
            return true;
        }
        return false;
    }

    public C1CFE(Resources resources, Resources.Theme theme) {
        this.LIZ = resources;
        this.LIZIZ = theme;
    }
}
