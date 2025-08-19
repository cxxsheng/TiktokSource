package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xt9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1840600xt9 {
    public final AbstractC1840860xtZ LIZ;
    public String LIZIZ;
    public final Integer LIZJ;

    public C1840600xt9() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1840600xt9)) {
            return false;
        }
        C1840600xt9 c1840600xt9 = (C1840600xt9) obj;
        return Intrinsics.areEqual(this.LIZ, c1840600xt9.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1840600xt9.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1840600xt9.LIZJ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ContactSectionClickTitleInfo(clickTitleType=");
        sb.append(this.LIZ);
        sb.append(", clickTitle=");
        sb.append(this.LIZIZ);
        sb.append(", clickDrawableId=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1840600xt9(int i) {
        this(new AbstractC1840860xtZ() { // from class: X.0xta
        }, null, null);
    }

    public C1840600xt9(AbstractC1840860xtZ clickTitleType, String str, Integer num) {
        Intrinsics.checkNotNullParameter(clickTitleType, "clickTitleType");
        this.LIZ = clickTitleType;
        this.LIZIZ = str;
        this.LIZJ = num;
    }
}
