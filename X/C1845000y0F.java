package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y0F, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1845000y0F {
    public final boolean LIZ;
    public final String LIZIZ;
    public final List<AbstractC1860890yPs> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1845000y0F) {
            return CheckNpe.checkEqual(((C1845000y0F) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MessageExposeHintGenerator$SpanParsedResult:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1845000y0F(boolean z, String replacedStr, List<? extends AbstractC1860890yPs> spans) {
        Intrinsics.checkNotNullParameter(replacedStr, "replacedStr");
        Intrinsics.checkNotNullParameter(spans, "spans");
        this.LIZ = z;
        this.LIZIZ = replacedStr;
        this.LIZJ = spans;
    }
}
