package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10EB, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10EB {
    public final C10EA LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C10EB)) {
            return false;
        }
        C10EB c10eb = (C10EB) obj;
        return Intrinsics.areEqual(this.LIZ, c10eb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c10eb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c10eb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c10eb.LIZLLL);
    }

    public final int hashCode() {
        C10EA c10ea = this.LIZ;
        int iHashCode = (c10ea == null ? 0 : c10ea.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FakeBookComment(config=");
        sb.append(this.LIZ);
        sb.append(", rating=");
        sb.append(this.LIZIZ);
        sb.append(", replyContent=");
        sb.append(this.LIZJ);
        sb.append(", publishTime=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C10EB() {
        this(null, null, null, null);
    }

    public C10EB(C10EA c10ea, Integer num, String str, String str2) {
        this.LIZ = c10ea;
        this.LIZIZ = num;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
