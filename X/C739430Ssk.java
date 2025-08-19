package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0Ssk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C739430Ssk {
    public final int LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C739430Ssk) {
            return CheckNpe.checkEqual(((C739430Ssk) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HashtagStickerParams:%s,%s", LIZ());
    }

    public C739430Ssk(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }
}
