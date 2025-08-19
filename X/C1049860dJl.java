package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0dJl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1049860dJl {
    public long LIZ;
    public float LIZIZ;
    public long LIZJ;
    public float LIZLLL;

    public C1049860dJl() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Long.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1049860dJl) {
            return CheckNpe.checkEqual(((C1049860dJl) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DanmakuMarkHelper$Mark:%s,%s,%s,%s", LIZ());
    }

    public C1049860dJl(int i) {
        this.LIZ = 0L;
        this.LIZIZ = 0.0f;
        this.LIZJ = 0L;
        this.LIZLLL = 0.0f;
    }
}
