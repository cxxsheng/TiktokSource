package X;

import android.view.ViewGroup;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SN3, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SN3 {
    public final int LIZ;
    public final int LIZIZ;
    public final Integer LIZJ;
    public final ViewGroup LIZLLL;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0SN3() {
        int i = 0;
        this(i, i, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0SN3)) {
            return false;
        }
        C0SN3 c0sn3 = (C0SN3) obj;
        return this.LIZ == c0sn3.LIZ && this.LIZIZ == c0sn3.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0sn3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0sn3.LIZLLL);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        Integer num = this.LIZJ;
        int iHashCode = (i + (num == null ? 0 : num.hashCode())) * 31;
        ViewGroup viewGroup = this.LIZLLL;
        return iHashCode + (viewGroup != null ? viewGroup.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConsoleViewConfig(backgroundDrawableRes=");
        sb.append(this.LIZ);
        sb.append(", maxLimitTimeMills=");
        sb.append(this.LIZIZ);
        sb.append(", rootLayoutRes=");
        sb.append(this.LIZJ);
        sb.append(", cacheView=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0SN3(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2, null, null);
    }

    public C0SN3(int i, int i2, Integer num, ViewGroup viewGroup) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = num;
        this.LIZLLL = viewGroup;
    }
}
