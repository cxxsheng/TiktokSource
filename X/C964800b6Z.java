package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b6Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964800b6Z {
    public final String LIZ;
    public final Long LIZIZ;
    public final List<C1022270cbG> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964800b6Z)) {
            return false;
        }
        C964800b6Z c964800b6Z = (C964800b6Z) obj;
        return Intrinsics.areEqual(this.LIZ, c964800b6Z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c964800b6Z.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c964800b6Z.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List<C1022270cbG> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public C964800b6Z() {
        this(null, null, null);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("source = ");
        sb.append(this.LIZ);
        sb.append(", sendTime = ");
        sb.append(this.LIZIZ);
        sb.append(", unreadList = ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public C964800b6Z(String str, Long l, List<C1022270cbG> list) {
        this.LIZ = str;
        this.LIZIZ = l;
        this.LIZJ = list;
    }
}
