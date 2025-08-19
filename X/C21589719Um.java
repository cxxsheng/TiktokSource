package X;

import com.ss.android.ugc.aweme.feed.generalvideoscaling.PanelType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Um, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21589719Um {
    public float LIZ;
    public float LIZIZ;
    public final int LIZJ;
    public PanelType LIZLLL;
    public final boolean LJ;

    public final Object[] LIZ() {
        return new Object[]{Float.valueOf(this.LIZ), Float.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), this.LIZLLL, Boolean.valueOf(this.LJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21589719Um) {
            return CheckNpe.checkEqual(((C21589719Um) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PanelTransYAnimParams:%s,%s,%s,%s,%s", LIZ());
    }

    public /* synthetic */ C21589719Um(float f, float f2, PanelType panelType) {
        this(f, f2, 0, panelType, true);
    }

    public C21589719Um(float f, float f2, int i, PanelType panelType, boolean z) {
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        this.LIZ = f;
        this.LIZIZ = f2;
        this.LIZJ = i;
        this.LIZLLL = panelType;
        this.LJ = z;
    }
}
