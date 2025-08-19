package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C738790Sri {
    public final String LIZ;
    public final long LIZIZ;
    public boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Long.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C738790Sri) {
            return CheckNpe.checkEqual(((C738790Sri) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("FlashMobStickerEditApi$ClickEntranceMobParams:%s,%s,%s", LIZ());
    }

    public C738790Sri(String enterMethod, long j) {
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        this.LIZ = enterMethod;
        this.LIZIZ = j;
        this.LIZJ = false;
    }
}
