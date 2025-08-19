package X;

import com.bytedance.ies.argus.bean.DigestAlgorithm;
import com.bytedance.ies.argus.bean.EncryptAlgorithm;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0pfa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524670pfa {
    public static final /* synthetic */ int LIZJ = 0;
    public final EncryptAlgorithm LIZ;
    public final DigestAlgorithm LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524670pfa)) {
            return false;
        }
        C1524670pfa c1524670pfa = (C1524670pfa) obj;
        return this.LIZ == c1524670pfa.LIZ && this.LIZIZ == c1524670pfa.LIZIZ;
    }

    public final int hashCode() {
        EncryptAlgorithm encryptAlgorithm = this.LIZ;
        int iHashCode = (encryptAlgorithm == null ? 0 : encryptAlgorithm.hashCode()) * 31;
        DigestAlgorithm digestAlgorithm = this.LIZIZ;
        return iHashCode + (digestAlgorithm != null ? digestAlgorithm.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SignAlgorithm(encryptAlgorithm=");
        sb.append(this.LIZ);
        sb.append(", digestAlgorithm=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1524670pfa(EncryptAlgorithm encryptAlgorithm, DigestAlgorithm digestAlgorithm) {
        this.LIZ = encryptAlgorithm;
        this.LIZIZ = digestAlgorithm;
    }
}
