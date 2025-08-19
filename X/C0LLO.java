package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.social.memories.sharememories.LocalData;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LLO, reason: invalid class name */
/* loaded from: classes5.dex */
public final class C0LLO {
    public final List<LocalData> LIZ;
    public final boolean LIZIZ;
    public final long LIZJ;
    public final long LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LLO)) {
            return false;
        }
        C0LLO c0llo = (C0LLO) obj;
        return Intrinsics.areEqual(this.LIZ, c0llo.LIZ) && this.LIZIZ == c0llo.LIZIZ && this.LIZJ == c0llo.LIZJ && this.LIZLLL == c0llo.LIZLLL;
    }

    public final int hashCode() {
        List<LocalData> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        int i = this.LIZIZ ? 1231 : 1237;
        long j = this.LIZJ;
        int i2 = (((iHashCode + i) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LIZLLL;
        return i2 + ((int) (j2 ^ (j2 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LocalDataQueryResult(result=");
        sb.append(this.LIZ);
        sb.append(", hasMore=");
        sb.append(this.LIZIZ);
        sb.append(", offset=");
        sb.append(this.LIZJ);
        sb.append(", total=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public static C0LLO LIZ(C0LLO c0llo) {
        return new C0LLO(c0llo.LIZ, c0llo.LIZJ, c0llo.LIZLLL, true);
    }

    public C0LLO(List list, long j, long j2, boolean z) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = j;
        this.LIZLLL = j2;
    }
}
