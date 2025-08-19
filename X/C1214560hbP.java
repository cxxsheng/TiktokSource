package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.search.monitor.JankBlameSegment;
import com.ss.android.ugc.aweme.search.monitor.JankReason;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hbP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1214560hbP {
    public JankReason LIZ;
    public final Long LIZIZ;
    public JankBlameSegment LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJFF;
    public String LJI;
    public int LJII;
    public Long LJIIIIZZ;
    public Map<String, ? extends Object> LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1214560hbP)) {
            return false;
        }
        C1214560hbP c1214560hbP = (C1214560hbP) obj;
        return this.LIZ == c1214560hbP.LIZ && Intrinsics.areEqual(this.LIZIZ, c1214560hbP.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Long l = this.LIZIZ;
        return iHashCode + (l == null ? 0 : l.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JankInfo(reason=");
        sb.append(this.LIZ);
        sb.append(", cost=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1214560hbP(JankReason reason, Long l) {
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = reason;
        this.LIZIZ = l;
        this.LJIIIIZZ = l;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C1214560hbP(JankReason reason, String str) {
        this(reason, (Long) null);
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZLLL = str;
    }
}
