package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F72, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F72 {
    public final float LIZ;
    public final long LIZIZ;
    public final InterfaceC386160EyJ<Float> LIZJ;

    public C0F72() {
        throw null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F72)) {
            return false;
        }
        C0F72 c0f72 = (C0F72) obj;
        if (Float.compare(this.LIZ, c0f72.LIZ) != 0) {
            return false;
        }
        long j = this.LIZIZ;
        long j2 = c0f72.LIZIZ;
        int i = C0F73.LIZJ;
        return j == j2 && Intrinsics.areEqual(this.LIZJ, c0f72.LIZJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = Float.floatToIntBits(this.LIZ) * 31;
        long j = this.LIZIZ;
        int i = C0F73.LIZJ;
        return ((iFloatToIntBits + ((int) (j ^ (j >>> 32)))) * 31) + this.LIZJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Scale(scale=");
        sb.append(this.LIZ);
        sb.append(", transformOrigin=");
        sb.append((Object) C0F73.LIZJ(this.LIZIZ));
        sb.append(", animationSpec=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0F72(float f, long j, InterfaceC386160EyJ interfaceC386160EyJ) {
        this.LIZ = f;
        this.LIZIZ = j;
        this.LIZJ = interfaceC386160EyJ;
    }
}
