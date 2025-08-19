package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.musicdsp.MDMediaStruct;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ftq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408870Ftq {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final List<MDMediaStruct> LIZLLL;
    public final Boolean LJ;
    public final long LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C408870Ftq)) {
            return false;
        }
        C408870Ftq c408870Ftq = (C408870Ftq) obj;
        return Intrinsics.areEqual(this.LIZ, c408870Ftq.LIZ) && Intrinsics.areEqual(this.LIZIZ, c408870Ftq.LIZIZ) && this.LIZJ == c408870Ftq.LIZJ && Intrinsics.areEqual(this.LIZLLL, c408870Ftq.LIZLLL) && Intrinsics.areEqual(this.LJ, c408870Ftq.LJ) && this.LJFF == c408870Ftq.LJFF;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = str2 == null ? 0 : str2.hashCode();
        long j = this.LIZJ;
        int i = (((iHashCode + iHashCode2) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        List<MDMediaStruct> list = this.LIZLLL;
        int iHashCode3 = (i + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode4 = bool != null ? bool.hashCode() : 0;
        long j2 = this.LJFF;
        return ((iHashCode3 + iHashCode4) * 31) + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DSPPlaylistBean(id=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", songCount=");
        sb.append(this.LIZJ);
        sb.append(", mediaList=");
        sb.append(this.LIZLLL);
        sb.append(", hasMore=");
        sb.append(this.LJ);
        sb.append(", cursor=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C408870Ftq() {
        this(0L, 0L, null, null, null, null);
    }

    public C408870Ftq(long j, long j2, Boolean bool, String str, String str2, List list) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = j;
        this.LIZLLL = list;
        this.LJ = bool;
        this.LJFF = j2;
    }
}
