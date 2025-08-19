package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Map;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0awf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958660awf {
    public final String LIZ;
    public final String LIZIZ;
    public final Map<String, String> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C958660awf) {
            return CheckNpe.checkEqual(((C958660awf) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Error:%s,%s,%s", LIZ());
    }

    public C958660awf(String category, String message, Map<String, String> extra) {
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = category;
        this.LIZIZ = message;
        this.LIZJ = extra;
    }
}
