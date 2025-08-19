package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Gg3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C425800Gg3 {
    public static final /* synthetic */ int LIZJ = 0;
    public final boolean LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C425800Gg3) {
            return CheckNpe.checkEqual(((C425800Gg3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DraftMobUtils$SimpleDraftData:%s,%s", LIZ());
    }

    public C425800Gg3(boolean z, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = z2;
    }
}
