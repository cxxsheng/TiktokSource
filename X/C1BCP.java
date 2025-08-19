package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BCP, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BCP {
    public final String LIZ;
    public String LIZIZ;
    public final String LIZJ;
    public final Aweme LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C1BCP() {
        String str = null;
        this(str, str, str, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1BCP)) {
            return false;
        }
        C1BCP c1bcp = (C1BCP) obj;
        return Intrinsics.areEqual(this.LIZ, c1bcp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1bcp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1bcp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1bcp.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Aweme aweme = this.LIZLLL;
        return iHashCode3 + (aweme != null ? aweme.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("C2PageEnterParams(previousPage=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(", processId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1BCP(Aweme aweme, String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = aweme;
    }

    public /* synthetic */ C1BCP(String str, String str2, String str3, int i) {
        this((Aweme) null, (i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3);
    }
}
