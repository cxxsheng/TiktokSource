package X;

import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.InitFailType;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vlu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759230vlu extends AbstractC1759200vlr {
    public final int LIZ;
    public final String LIZIZ;
    public final InitFailType LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1759230vlu)) {
            return false;
        }
        C1759230vlu c1759230vlu = (C1759230vlu) obj;
        return this.LIZ == c1759230vlu.LIZ && Intrinsics.areEqual(this.LIZIZ, c1759230vlu.LIZIZ) && this.LIZJ == c1759230vlu.LIZJ;
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        return ((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InitFail(code=");
        sb.append(this.LIZ);
        sb.append(", msg=");
        sb.append(this.LIZIZ);
        sb.append(", type=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1759230vlu(int i, String str, InitFailType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = type;
    }
}
