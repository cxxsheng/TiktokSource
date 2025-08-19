package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Arrays;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0svH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1649720svH {
    public final int[] LIZ;
    public final int[] LIZIZ;

    public C1649720svH() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1649720svH)) {
            return false;
        }
        C1649720svH c1649720svH = (C1649720svH) obj;
        return Intrinsics.areEqual(this.LIZ, c1649720svH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1649720svH.LIZIZ);
    }

    public final int hashCode() {
        return (Arrays.hashCode(this.LIZ) * 31) + Arrays.hashCode(this.LIZIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CounterBgColor(sectionBgStartColor=");
        sb.append(Arrays.toString(this.LIZ));
        sb.append(", sectionBgEndColor=");
        sb.append(Arrays.toString(this.LIZIZ));
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C1649720svH(int i) {
        this(new int[0], new int[0]);
    }

    public C1649720svH(int[] sectionBgStartColor, int[] sectionBgEndColor) {
        Intrinsics.checkNotNullParameter(sectionBgStartColor, "sectionBgStartColor");
        Intrinsics.checkNotNullParameter(sectionBgEndColor, "sectionBgEndColor");
        this.LIZ = sectionBgStartColor;
        this.LIZIZ = sectionBgEndColor;
    }
}
