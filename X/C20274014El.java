package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.14El, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20274014El {
    public final InterfaceC1790950wb4 LIZ;
    public final C20274114Em LIZIZ;
    public String LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C20274014El) {
            return CheckNpe.checkEqual(((C20274014El) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TabGuideLabelCandidate:%s,%s,%s", LIZ());
    }

    public C20274014El(InterfaceC1790950wb4 pizzaComponent, C20274114Em labelCandidate) {
        Intrinsics.checkNotNullParameter(pizzaComponent, "pizzaComponent");
        Intrinsics.checkNotNullParameter(labelCandidate, "labelCandidate");
        this.LIZ = pizzaComponent;
        this.LIZIZ = labelCandidate;
        this.LIZJ = "4";
    }
}
