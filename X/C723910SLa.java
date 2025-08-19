package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SLa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C723910SLa {
    public final boolean LIZ;
    public final float LIZIZ;
    public final String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C723910SLa) {
            return CheckNpe.checkEqual(((C723910SLa) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PanelBounceEvent:%s,%s,%s", LIZ());
    }

    public C723910SLa(String panelType, float f, boolean z) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        this.LIZ = z;
        this.LIZIZ = f;
        this.LIZJ = panelType;
    }
}
