package X;

import com.bytedance.gkfs.storage.ChunkIndexingInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1Bpt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221221Bpt {
    public final ChunkIndexingInfo LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221221Bpt) {
            return CheckNpe.checkEqual(((C2221221Bpt) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChunkIndexingTidyUpInfo:%s,%s,%s", LIZ());
    }

    public C2221221Bpt(ChunkIndexingInfo chunkIndexingInfo, boolean z, boolean z2) {
        this.LIZ = chunkIndexingInfo;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
