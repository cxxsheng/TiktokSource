package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SHE, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SHE {
    public final List<C715470RvC> LIZ;
    public final long LIZIZ;
    public final long LIZJ;
    public final C709520Rlb LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final ArrayList<String> LJI;
    public final String LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C0SHE() {
        this(null, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 0 == true ? 1 : 0, 255);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SHE)) {
            return false;
        }
        C0SHE c0she = (C0SHE) obj;
        return Intrinsics.areEqual(this.LIZ, c0she.LIZ) && this.LIZIZ == c0she.LIZIZ && this.LIZJ == c0she.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0she.LIZLLL) && Intrinsics.areEqual(this.LJ, c0she.LJ) && Intrinsics.areEqual(this.LJFF, c0she.LJFF) && Intrinsics.areEqual(this.LJI, c0she.LJI) && Intrinsics.areEqual(this.LJII, c0she.LJII);
    }

    public final int hashCode() {
        List<C715470RvC> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        int i = ((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZJ;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        C709520Rlb c709520Rlb = this.LIZLLL;
        int iHashCode2 = (i2 + (c709520Rlb == null ? 0 : c709520Rlb.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode3 = (((((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.LJFF.hashCode()) * 31) + this.LJI.hashCode()) * 31;
        String str2 = this.LJII;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendFrameUploadParams(mediaSourceList=");
        sb.append(this.LIZ);
        sb.append(", startTime=");
        sb.append(this.LIZIZ);
        sb.append(", endTime=");
        sb.append(this.LIZJ);
        sb.append(", enterFromConfig=");
        sb.append(this.LIZLLL);
        sb.append(", creationId=");
        sb.append(this.LJ);
        sb.append(", materialSource=");
        sb.append(this.LJFF);
        sb.append(", recordFrames=");
        sb.append(this.LJI);
        sb.append(", contentUnderstandingKey=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0SHE(List list, C709520Rlb c709520Rlb, String str, String str2, int i) {
        this((i & 1) != 0 ? null : list, 0L, 0L, (i & 8) != 0 ? null : c709520Rlb, (i & 16) != 0 ? null : str, (i & 32) != 0 ? "" : str2, (i & 64) != 0 ? new ArrayList() : null, null);
    }

    public C0SHE(List<C715470RvC> list, long j, long j2, C709520Rlb c709520Rlb, String str, String materialSource, ArrayList<String> recordFrames, String str2) {
        Intrinsics.checkNotNullParameter(materialSource, "materialSource");
        Intrinsics.checkNotNullParameter(recordFrames, "recordFrames");
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = c709520Rlb;
        this.LJ = str;
        this.LJFF = materialSource;
        this.LJI = recordFrames;
        this.LJII = str2;
    }
}
