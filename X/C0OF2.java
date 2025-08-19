package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OF2, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OF2 implements InterfaceC374030Eek {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final float LIZJ;

    public C0OF2() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OF2)) {
            return false;
        }
        C0OF2 c0of2 = (C0OF2) obj;
        return Intrinsics.areEqual(this.LIZ, c0of2.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0of2.LIZIZ) && Float.compare(this.LIZJ, c0of2.LIZJ) == 0;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Float.floatToIntBits(this.LIZJ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExplainPlaybackVideoState(currentTime=");
        sb.append(this.LIZ);
        sb.append(", maxTime=");
        sb.append(this.LIZIZ);
        sb.append(", speedFloat=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C0OF2(int i) {
        this(1.0f, null, null);
    }

    public C0OF2(float f, Integer num, Integer num2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = f;
    }
}
