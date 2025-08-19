package X;

/* renamed from: X.0feN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1139520feN {
    public static final C1139520feN LIZIZ = new C1139520feN("default");
    public final String LIZ;

    public final String toString() {
        return this.LIZ;
    }

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public C1139520feN(String str) {
        this.LIZ = str.toLowerCase();
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1139520feN)) {
            return false;
        }
        return this.LIZ.equals(((C1139520feN) obj).LIZ);
    }
}
