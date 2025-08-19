package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.model.IMUrlModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vRR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1746540vRR {
    public final UrlModel LIZ;
    public final String LIZIZ;
    public final Long LIZJ;
    public final String LIZLLL;
    public final int LJ;
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1746540vRR)) {
            return false;
        }
        C1746540vRR c1746540vRR = (C1746540vRR) obj;
        return Intrinsics.areEqual(this.LIZ, c1746540vRR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1746540vRR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1746540vRR.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1746540vRR.LIZLLL) && this.LJ == c1746540vRR.LJ && Intrinsics.areEqual(this.LJFF, c1746540vRR.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Long l = this.LIZJ;
        return ((((((iHashCode2 + (l != null ? l.hashCode() : 0)) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AudioEmojiPlaySource(resUrl=");
        sb.append(this.LIZ);
        sb.append(", md5=");
        sb.append(this.LIZIZ);
        sb.append(", duration=");
        sb.append(this.LIZJ);
        sb.append(", uuid=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(", from=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1746540vRR(int i, String str, String uuid, String from, Long l, IMUrlModel resUrl) {
        Intrinsics.checkNotNullParameter(resUrl, "resUrl");
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(from, "from");
        this.LIZ = resUrl;
        this.LIZIZ = str;
        this.LIZJ = l;
        this.LIZLLL = uuid;
        this.LJ = i;
        this.LJFF = from;
    }
}
