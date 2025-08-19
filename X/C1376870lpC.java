package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lpC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1376870lpC {
    public final String LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1376870lpC) {
            return CheckNpe.checkEqual(((C1376870lpC) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleRequestStatisticsData:%s,%s,%s", LIZ());
    }

    public C1376870lpC(String urlType) {
        Intrinsics.checkNotNullParameter(urlType, "urlType");
        this.LIZ = urlType;
        this.LIZIZ = 0;
        this.LIZJ = 0;
    }
}
