package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vm2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1759310vm2 {
    public final String LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1759310vm2)) {
            return false;
        }
        C1759310vm2 c1759310vm2 = (C1759310vm2) obj;
        return Intrinsics.areEqual(this.LIZ, c1759310vm2.LIZ) && this.LIZIZ == c1759310vm2.LIZIZ && this.LIZJ == c1759310vm2.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        return ((((str == null ? 0 : str.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MentionShakeMsg(keyword=");
        sb.append(this.LIZ);
        sb.append(", forceRefresh=");
        sb.append(this.LIZIZ);
        sb.append(", isLoadMore=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1759310vm2() {
        this("", false, false);
    }

    public C1759310vm2(String str, boolean z, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }
}
