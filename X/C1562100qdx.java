package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0qdx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1562100qdx {
    public String LIZ;
    public String LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1562100qdx) {
            return CheckNpe.checkEqual(((C1562100qdx) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChannelBundleModel:%s,%s,%s", LIZ());
    }

    public final String LIZIZ() {
        if (this.LIZJ) {
            return this.LIZIZ;
        }
        return null;
    }

    public C1562100qdx(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
