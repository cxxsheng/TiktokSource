package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.143W, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C143W {
    public final int LIZ;
    public final int LIZIZ;
    public final boolean LIZJ = true;
    public final long LIZLLL = ImSdkSlowDbOpCostLimitSettings.DEFAULT;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C143W) {
            return CheckNpe.checkEqual(((C143W) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ViewHolderPreloadHelper$PreLoadConfig:%s,%s,%s,%s", LIZ());
    }

    public C143W(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
