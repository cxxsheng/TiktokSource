package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bCF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C968320bCF {
    public final String LIZ;
    public final String[] LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final int LJFF;
    public final long LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C968320bCF)) {
            return false;
        }
        C968320bCF c968320bCF = (C968320bCF) obj;
        return Intrinsics.areEqual(this.LIZ, c968320bCF.LIZ) && Intrinsics.areEqual(this.LIZIZ, c968320bCF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c968320bCF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c968320bCF.LIZLLL) && Intrinsics.areEqual(this.LJ, c968320bCF.LJ) && this.LJFF == c968320bCF.LJFF && this.LJI == c968320bCF.LJI;
    }

    public final int hashCode() {
        int iHashCode = ((((((((((this.LIZ.hashCode() * 31) + Arrays.hashCode(this.LIZIZ)) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31) + this.LJFF) * 31;
        long j = this.LJI;
        return iHashCode + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SnapshotEntity(uri='");
        sb.append(this.LIZ);
        sb.append("', queryKeys='");
        sb.append(this.LIZIZ);
        sb.append("', content='");
        sb.append(this.LIZJ);
        sb.append("', head='");
        sb.append(this.LIZLLL);
        sb.append("', version=");
        sb.append(this.LJ);
        sb.append(", sdk=");
        sb.append(this.LJFF);
        sb.append(", expireTime=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C968320bCF(String urlWithQuery, String[] queryKeys, String content, String head, String version, int i, long j) {
        Intrinsics.checkNotNullParameter(urlWithQuery, "urlWithQuery");
        Intrinsics.checkNotNullParameter(queryKeys, "queryKeys");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(head, "head");
        Intrinsics.checkNotNullParameter(version, "version");
        this.LIZ = urlWithQuery;
        this.LIZIZ = queryKeys;
        this.LIZJ = content;
        this.LIZLLL = head;
        this.LJ = version;
        this.LJFF = i;
        this.LJI = j;
    }
}
