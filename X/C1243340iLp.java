package X;

import com.bytedance.timon.network.body.decrypt.decoder.BodyStructType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0iLp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243340iLp {
    public final BodyStructType LIZ;
    public final String LIZIZ;
    public C1243340iLp LIZJ;

    public C1243340iLp() {
        this(null, null, 7);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1243340iLp) {
            return CheckNpe.checkEqual(((C1243340iLp) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BodyStructDescribeConfig:%s,%s,%s", LIZ());
    }

    public C1243340iLp(BodyStructType bodyStructType, String str, int i) {
        bodyStructType = (i & 1) != 0 ? BodyStructType.OBJECT : bodyStructType;
        str = (i & 2) != 0 ? "" : str;
        this.LIZ = bodyStructType;
        this.LIZIZ = str;
        this.LIZJ = null;
    }
}
