package X;

import java.util.Objects;

/* renamed from: X.02lf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C725602lf extends C1GIA {
    public final Object LIZJ;

    public C725602lf() {
    }

    public final int hashCode() {
        Object obj = this.LIZJ;
        if (obj == null) {
            return 0;
        }
        return obj.hashCode();
    }

    @Override // X.C1GIA
    public final Object LIZLLL(C1GI8 c1gi8) {
        return this.LIZJ;
    }

    public C725602lf(Object obj) {
        this.LIZJ = obj;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C725602lf.class == obj.getClass()) {
            return Objects.equals(this.LIZJ, ((C725602lf) obj).LIZJ);
        }
        return false;
    }
}
