package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409920FvX {
    public final Integer LIZ;
    public final float LIZIZ;
    public final float LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409920FvX)) {
            return false;
        }
        C409920FvX c409920FvX = (C409920FvX) obj;
        return Intrinsics.areEqual(this.LIZ, c409920FvX.LIZ) && Float.compare(this.LIZIZ, c409920FvX.LIZIZ) == 0 && Float.compare(this.LIZJ, c409920FvX.LIZJ) == 0;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        return ((((num == null ? 0 : num.hashCode()) * 31) + Float.floatToIntBits(this.LIZIZ)) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TouchData(viewWidth=");
        sb.append(this.LIZ);
        sb.append(", touchX=");
        sb.append(this.LIZIZ);
        sb.append(", touchY=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C409920FvX(Integer num, float f, float f2) {
        this.LIZ = num;
        this.LIZIZ = f;
        this.LIZJ = f2;
    }
}
