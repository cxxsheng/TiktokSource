package X;

import android.net.Uri;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;

/* renamed from: X.0IQT, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IQT {
    public final boolean LIZ;
    public final Uri LIZIZ;
    public final String LIZJ;
    public final Map<String, Object> LIZLLL;
    public final Integer LJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0IQT) {
            return CheckNpe.checkEqual(((C0IQT) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SecHybridState:%s,%s,%s,%s,%s", LIZ());
    }

    public C0IQT(boolean z, Uri uri, String str, Map<String, ? extends Object> map, Integer num) {
        this.LIZ = z;
        this.LIZIZ = uri;
        this.LIZJ = str;
        this.LIZLLL = map;
        this.LJ = num;
    }
}
