package X;

import com.bytedance.android.livesdkapi.depend.model.StickerType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431880nFv {
    public final long LIZ;
    public final int LIZIZ;
    public final StickerType LIZJ;

    public final Object[] LIZ() {
        return new Object[]{Long.valueOf(this.LIZ), Integer.valueOf(this.LIZIZ), this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1431880nFv) {
            return CheckNpe.checkEqual(((C1431880nFv) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("StickerShowParamsV2:%s,%s,%s", LIZ());
    }

    public C1431880nFv(long j, int i, StickerType stickerType) {
        Intrinsics.checkNotNullParameter(stickerType, "stickerType");
        this.LIZ = j;
        this.LIZIZ = i;
        this.LIZJ = stickerType;
    }
}
