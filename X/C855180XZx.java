package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XZx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855180XZx extends AbstractC855230Xa2 {
    public final C855190XZy LIZ;
    public final int LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C855180XZx)) {
            return false;
        }
        C855180XZx c855180XZx = (C855180XZx) obj;
        return Intrinsics.areEqual(this.LIZ, c855180XZx.LIZ) && this.LIZIZ == c855180XZx.LIZIZ;
    }

    public final int hashCode() {
        C855190XZy c855190XZy = this.LIZ;
        return ((c855190XZy == null ? 0 : c855190XZy.hashCode()) * 31) + this.LIZIZ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DoubleColumnPreviewItem(cover=");
        sb.append(this.LIZ);
        sb.append(", parentWidth=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C855180XZx(C855190XZy c855190XZy, int i) {
        this.LIZ = c855190XZy;
        this.LIZIZ = i;
    }
}
