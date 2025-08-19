package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uRh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1708260uRh {
    public final long LIZ;
    public final long LIZIZ;
    public final List<String> LIZJ;
    public final boolean LIZLLL;
    public final Map<String, String> LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1708260uRh)) {
            return false;
        }
        C1708260uRh c1708260uRh = (C1708260uRh) obj;
        return this.LIZ == c1708260uRh.LIZ && this.LIZIZ == c1708260uRh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c1708260uRh.LIZJ) && this.LIZLLL == c1708260uRh.LIZLLL && Intrinsics.areEqual(this.LJ, c1708260uRh.LJ) && Intrinsics.areEqual(this.LJFF, c1708260uRh.LJFF);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        long j2 = this.LIZIZ;
        int iHashCode = (((((i + ((int) ((j2 >>> 32) ^ j2))) * 31) + this.LIZJ.hashCode()) * 31) + (this.LIZLLL ? 1231 : 1237)) * 31;
        Map<String, String> map = this.LJ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str = this.LJFF;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AwemeReplyConfig(msgId=");
        sb.append(this.LIZ);
        sb.append(", orderIndex=");
        sb.append(this.LIZIZ);
        sb.append(", emojiList=");
        sb.append(this.LIZJ);
        sb.append(", needAnimate=");
        sb.append(this.LIZLLL);
        sb.append(", emojiShowMap=");
        sb.append(this.LJ);
        sb.append(", emojiLogId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1708260uRh(long j, long j2, List<String> emojiList, boolean z, Map<String, String> map, String str) {
        Intrinsics.checkNotNullParameter(emojiList, "emojiList");
        this.LIZ = j;
        this.LIZIZ = j2;
        this.LIZJ = emojiList;
        this.LIZLLL = z;
        this.LJ = map;
        this.LJFF = str;
    }
}
