package X;

import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MCD, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MCD {
    public final List<? extends Conversation> LIZ;
    public final long LIZIZ;
    public final boolean LIZJ;
    public final IMError LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MCD)) {
            return false;
        }
        C0MCD c0mcd = (C0MCD) obj;
        return Intrinsics.areEqual(this.LIZ, c0mcd.LIZ) && this.LIZIZ == c0mcd.LIZIZ && this.LIZJ == c0mcd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0mcd.LIZLLL);
    }

    public final int hashCode() {
        List<? extends Conversation> list = this.LIZ;
        int iHashCode = list == null ? 0 : list.hashCode();
        long j = this.LIZIZ;
        int i = ((((iHashCode * 31) + ((int) (j ^ (j >>> 32)))) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        IMError iMError = this.LIZLLL;
        return i + (iMError != null ? iMError.hashCode() : 0);
    }

    public C0MCD() {
        this(null, 0L, false, null);
    }

    public final String toString() {
        Integer numValueOf;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("listSize:");
        List<? extends Conversation> list = this.LIZ;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
        }
        sb.append(numValueOf);
        sb.append(", nextCursor:");
        sb.append(this.LIZIZ);
        sb.append(", hasMore:");
        sb.append(this.LIZJ);
        sb.append(", imError:");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    public C0MCD(List<? extends Conversation> list, long j, boolean z, IMError iMError) {
        this.LIZ = list;
        this.LIZIZ = j;
        this.LIZJ = z;
        this.LIZLLL = iMError;
    }
}
