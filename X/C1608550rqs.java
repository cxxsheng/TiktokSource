package X;

import com.bytedance.android.livesdk.message.model.DoubleLikeUserDetail;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rqs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1608550rqs {
    public final long LIZ;
    public final C1597420rYv LIZIZ;
    public final List<DoubleLikeUserDetail> LIZJ;
    public final Text LIZLLL;
    public final Text LJ;

    public C1608550rqs() {
        this(0L, null, null, null, 31);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1608550rqs)) {
            return false;
        }
        C1608550rqs c1608550rqs = (C1608550rqs) obj;
        return this.LIZ == c1608550rqs.LIZ && Intrinsics.areEqual(this.LIZIZ, c1608550rqs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1608550rqs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1608550rqs.LIZLLL) && Intrinsics.areEqual(this.LJ, c1608550rqs.LJ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        C1597420rYv c1597420rYv = this.LIZIZ;
        int iHashCode = (i + (c1597420rYv == null ? 0 : c1597420rYv.hashCode())) * 31;
        List<DoubleLikeUserDetail> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Text text = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (text == null ? 0 : text.hashCode())) * 31;
        Text text2 = this.LJ;
        return iHashCode3 + (text2 != null ? text2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleLikeInfo(msgId=");
        sb.append(this.LIZ);
        sb.append(", detail=");
        sb.append(this.LIZIZ);
        sb.append(", rankList=");
        sb.append(this.LIZJ);
        sb.append(", normalSummary=");
        sb.append(this.LIZLLL);
        sb.append(", joinSummary=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1608550rqs(long j, C1597420rYv c1597420rYv, Text text, Text text2, int i) {
        j = (i & 1) != 0 ? 0L : j;
        c1597420rYv = (i & 2) != 0 ? null : c1597420rYv;
        text = (i & 8) != 0 ? null : text;
        text2 = (i & 16) != 0 ? null : text2;
        this.LIZ = j;
        this.LIZIZ = c1597420rYv;
        this.LIZJ = null;
        this.LIZLLL = text;
        this.LJ = text2;
    }
}
