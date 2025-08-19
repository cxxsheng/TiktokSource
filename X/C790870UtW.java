package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UtW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790870UtW {
    public final String LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C790870UtW) {
            return CheckNpe.checkEqual(((C790870UtW) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FamiliarLandingPage:%s,%s", LIZ());
    }

    public C790870UtW() {
        this("", false);
    }

    public C790870UtW(String pageName, boolean z) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = pageName;
        this.LIZIZ = z;
    }
}
