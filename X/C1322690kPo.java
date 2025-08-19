package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kPo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1322690kPo {
    public final String LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final int LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), this.LIZJ, Integer.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1322690kPo) {
            return CheckNpe.checkEqual(((C1322690kPo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TitleModel:%s,%s,%s,%s", LIZ());
    }

    public C1322690kPo(String primaryTitle, int i, String secondTitle, int i2) {
        Intrinsics.checkNotNullParameter(primaryTitle, "primaryTitle");
        Intrinsics.checkNotNullParameter(secondTitle, "secondTitle");
        this.LIZ = primaryTitle;
        this.LIZIZ = i;
        this.LIZJ = secondTitle;
        this.LIZLLL = i2;
    }
}
