package X;

/* renamed from: X.0IGj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C467900IGj implements Cloneable {
    public final int a;

    public final int hashCode() {
        return this.a;
    }

    public C467900IGj() {
        this.a = 38651;
    }

    public C467900IGj(byte[] bArr) {
        int i = (bArr[1] << 8) & 65280;
        this.a = i;
        this.a = i + (bArr[0] & 255);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C467900IGj) || this.a != ((C467900IGj) obj).a) {
            return false;
        }
        return true;
    }
}
