package X;

import com.ss.android.ugc.aweme.longvideoplus.ad.common.AdHintType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vv4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C817310Vv4 {
    public final AdHintType LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final float LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Float.valueOf(this.LIZLLL), Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C817310Vv4) {
            return CheckNpe.checkEqual(((C817310Vv4) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AdCountDownParam:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C817310Vv4(AdHintType adHintType) {
        this(adHintType, -1, -1, -1.0f, false);
    }

    public C817310Vv4(AdHintType hintType, int i, int i2, float f, boolean z) {
        Intrinsics.checkNotNullParameter(hintType, "hintType");
        this.LIZ = hintType;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = f;
        this.LJ = z;
    }
}
