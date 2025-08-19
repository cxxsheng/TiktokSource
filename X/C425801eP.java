package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01eP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C425801eP {
    public final List<C319400CXf> LIZ;
    public final String LIZIZ;
    public final long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C425801eP)) {
            return false;
        }
        C425801eP c425801eP = (C425801eP) obj;
        return Intrinsics.areEqual(this.LIZ, c425801eP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c425801eP.LIZIZ) && this.LIZJ == c425801eP.LIZJ;
    }

    public final int hashCode() {
        List<C319400CXf> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str != null ? str.hashCode() : 0)) * 31;
        long j = this.LIZJ;
        return iHashCode2 + ((int) (j ^ (j >>> 32)));
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LogisticLineVO(logisticItems=");
        sb.append(this.LIZ);
        sb.append(", jumpUrl=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C425801eP() {
        this(null, null, 0L);
    }

    public C425801eP(List<C319400CXf> list, String str, long j) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = j;
    }
}
