package X;

import java.nio.charset.StandardCharsets;

/* renamed from: X.19us, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public class C21733519us {
    public int LIZ;
    public int LIZIZ;
    public byte[] LIZJ;

    public final String toString() {
        Object str;
        StringBuilder sb = new StringBuilder("Section{marker=");
        sb.append(this.LIZ);
        sb.append(", length=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        if (this.LIZ == 225) {
            str = new String(this.LIZJ, StandardCharsets.UTF_8);
        } else {
            str = this.LIZJ;
        }
        sb.append(str);
        sb.append('}');
        return sb.toString();
    }
}
