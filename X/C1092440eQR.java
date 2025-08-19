package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0eQR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1092440eQR {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1092440eQR) {
            return CheckNpe.checkEqual(((C1092440eQR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OptionDescV1:%s,%s,%s", LIZ());
    }

    public C1092440eQR(int i, String text) {
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = i;
        this.LIZIZ = text;
        this.LIZJ = 0;
    }
}
