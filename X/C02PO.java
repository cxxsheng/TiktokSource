package X;

/* renamed from: X.02PO, reason: invalid class name */
/* loaded from: classes.dex */
public class C02PO {
    public final String LIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C02PO(String str) {
        this.LIZ = str;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && C02PO.class == obj.getClass()) {
            return this.LIZ.equals(((C02PO) obj).LIZ);
        }
        return false;
    }
}
