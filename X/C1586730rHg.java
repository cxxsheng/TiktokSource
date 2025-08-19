package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rHg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1586730rHg {
    public final C1586890rHw LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1586730rHg) {
            return CheckNpe.checkEqual(((C1586730rHg) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PSTextMessageModel$TextInfo:%s,%s,%s", LIZ());
    }

    public /* synthetic */ C1586730rHg(C1586890rHw c1586890rHw, boolean z, int i) {
        this(c1586890rHw, false, (i & 4) != 0 ? false : z);
    }

    public C1586730rHg(C1586890rHw renderText, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(renderText, "renderText");
        this.LIZ = renderText;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
