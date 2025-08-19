package X;

import com.bytedance.gkfs.storage.GkFSChunkStorageInfo;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.1BqM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2221511BqM {
    public final C2221271Bpy LIZ;
    public final C2221531BqO LIZIZ;
    public final GkFSChunkStorageInfo LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2221511BqM) {
            return CheckNpe.checkEqual(((C2221511BqM) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("GkFSChunk:%s,%s", LIZ());
    }

    public C2221511BqM(C2221531BqO c2221531BqO, GkFSChunkStorageInfo gkFSChunkStorageInfo) {
        this.LIZIZ = c2221531BqO;
        this.LIZJ = gkFSChunkStorageInfo;
        this.LIZ = c2221531BqO.LIZ;
    }
}
