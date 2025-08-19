package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0USF, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0USF {
    public final long LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0USF) {
            return CheckNpe.checkEqual(((C0USF) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AnchorStickerWrapperWidget$StickerInfo:%s,%s", LIZ());
    }

    public C0USF(long j, int i) {
        this.LIZ = j;
        this.LIZIZ = i;
    }
}
