package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BTo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C292970BTo {
    public final int LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final String LJ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), Integer.valueOf(this.LIZJ), Integer.valueOf(this.LIZLLL), this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C292970BTo) {
            return CheckNpe.checkEqual(((C292970BTo) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VoiceSceneSwitchConfirmDialogParam:%s,%s,%s,%s,%s", LIZ());
    }

    public C292970BTo(int i, int i2, int i3, int i4, String reason) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = i3;
        this.LIZLLL = i4;
        this.LJ = reason;
    }
}
