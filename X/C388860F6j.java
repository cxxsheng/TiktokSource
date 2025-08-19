package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0F6j, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388860F6j implements C0F8Y {
    public final float LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C388860F6j) && C386750EzG.LIZIZ(this.LIZ, ((C388860F6j) obj).LIZ);
    }

    public final int hashCode() {
        return Float.floatToIntBits(this.LIZ);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CornerSize(size = ");
        sb.append(this.LIZ);
        sb.append(".dp)");
        return StringBuilderCache.release(sb);
    }

    public C388860F6j(float f) {
        this.LIZ = f;
    }

    @Override // X.C0F8Y
    public final float LIZ(InterfaceC371120Ea3 interfaceC371120Ea3, long j) {
        return interfaceC371120Ea3.LJJLIIIJJIZ(this.LIZ);
    }
}
