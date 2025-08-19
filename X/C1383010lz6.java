package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lz6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1383010lz6 {
    public final String LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public volatile boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1383010lz6) {
            return CheckNpe.checkEqual(((C1383010lz6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ErrorData:%s,%s,%s,%s", LIZ());
    }

    public C1383010lz6(String originText, String correctText, int i, int i2) {
        Intrinsics.checkNotNullParameter(originText, "originText");
        Intrinsics.checkNotNullParameter(correctText, "correctText");
        this.LIZ = originText;
        this.LIZIZ = correctText;
        this.LIZJ = i;
        this.LIZLLL = i2;
    }
}
