package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Khm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C528790Khm {
    public final int LIZ;
    public final long LIZIZ;
    public String LIZJ;
    public C528780Khl LIZLLL;
    public long LJ;
    public CopyOnWriteArrayList<C528780Khl> LJFF;

    public C528790Khm() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C528790Khm)) {
            return false;
        }
        C528790Khm c528790Khm = (C528790Khm) obj;
        return this.LIZ == c528790Khm.LIZ && this.LIZIZ == c528790Khm.LIZIZ && Intrinsics.areEqual(this.LIZJ, c528790Khm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c528790Khm.LIZLLL) && this.LJ == c528790Khm.LJ && Intrinsics.areEqual(this.LJFF, c528790Khm.LJFF);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        long j = this.LIZIZ;
        int iHashCode = (((i + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode()) * 31;
        C528780Khl c528780Khl = this.LIZLLL;
        int iHashCode2 = c528780Khl == null ? 0 : c528780Khl.hashCode();
        long j2 = this.LJ;
        int i2 = (((iHashCode + iHashCode2) * 31) + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        CopyOnWriteArrayList<C528780Khl> copyOnWriteArrayList = this.LJFF;
        return i2 + (copyOnWriteArrayList != null ? copyOnWriteArrayList.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EcAlbumDetailModel(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", albumId=");
        sb.append(this.LIZIZ);
        sb.append(", albumName=");
        sb.append(this.LIZJ);
        sb.append(", cover=");
        sb.append(this.LIZLLL);
        sb.append(", enterTime=");
        sb.append(this.LJ);
        sb.append(", assetList=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C528790Khm(int i, long j, String albumName, long j2) {
        Intrinsics.checkNotNullParameter(albumName, "albumName");
        this.LIZ = i;
        this.LIZIZ = j;
        this.LIZJ = albumName;
        this.LIZLLL = null;
        this.LJ = j2;
        this.LJFF = null;
    }
}
