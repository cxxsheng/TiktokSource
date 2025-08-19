package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Msd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586480Msd {
    public final int LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C586480Msd)) {
            return false;
        }
        C586480Msd c586480Msd = (C586480Msd) obj;
        return this.LIZ == c586480Msd.LIZ && Intrinsics.areEqual(this.LIZIZ, c586480Msd.LIZIZ) && this.LIZJ == c586480Msd.LIZJ && Intrinsics.areEqual(this.LIZLLL, c586480Msd.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (((i + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        Integer num = this.LIZLLL;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryTabItem(tabId=");
        sb.append(this.LIZ);
        sb.append(", tabName=");
        sb.append(this.LIZIZ);
        sb.append(", order=");
        sb.append(this.LIZJ);
        sb.append(", tabType=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C586480Msd(int i, int i2, Integer num, String str) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = i2;
        this.LIZLLL = num;
    }
}
