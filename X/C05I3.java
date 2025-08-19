package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05I3, reason: invalid class name */
/* loaded from: classes23.dex */
public final class C05I3 {
    public final List<String> LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final int LIZLLL;
    public final int LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C05I3)) {
            return false;
        }
        C05I3 c05i3 = (C05I3) obj;
        return Intrinsics.areEqual(this.LIZ, c05i3.LIZ) && this.LIZIZ == c05i3.LIZIZ && this.LIZJ == c05i3.LIZJ && this.LIZLLL == c05i3.LIZLLL && this.LJ == c05i3.LJ;
    }

    public final int hashCode() {
        List<String> list = this.LIZ;
        return ((((((((list == null ? 0 : list.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31) + this.LJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("B2cQuickReplyTipsData(tipsList=");
        sb.append(this.LIZ);
        sb.append(", bgColor=");
        sb.append(this.LIZIZ);
        sb.append(", btnColor=");
        sb.append(this.LIZJ);
        sb.append(", borderWidth=");
        sb.append(this.LIZLLL);
        sb.append(", borderColor=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C05I3(int i, int i2, int i3, int i4, List list) {
        this.LIZ = list;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = i3;
        this.LJ = i4;
    }
}
