package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1IQR, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1IQR {
    public String LIZ;
    public String LIZIZ;

    public C1IQR() {
        this(0);
    }

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1IQR) {
            return CheckNpe.checkEqual(((C1IQR) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FontInfoItem:%s,%s", LIZ());
    }

    public final void LIZIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.LIZIZ = str;
    }

    public C1IQR(int i) {
        this.LIZ = "NULL";
        this.LIZIZ = "NULL";
    }
}
