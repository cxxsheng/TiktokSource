package X;

import android.view.Surface;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C659800Pnb extends AbstractC660220PoH {
    public final Surface LIZ;
    public final int LIZIZ;
    public final int LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C659800Pnb) {
            return CheckNpe.checkEqual(((C659800Pnb) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SoloKtvEditAction$BindSurface:%s,%s,%s", LIZ());
    }

    public C659800Pnb(Surface surface, int i, int i2) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.LIZ = surface;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
