package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F8T, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F8T {
    public C0EV3 LIZ;
    public InterfaceC372460EcD LIZIZ;
    public C389960FAp LIZJ;
    public C0F8Q LIZLLL;

    public C0F8T() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F8T)) {
            return false;
        }
        C0F8T c0f8t = (C0F8T) obj;
        return Intrinsics.areEqual(this.LIZ, c0f8t.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0f8t.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0f8t.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0f8t.LIZLLL);
    }

    public final int hashCode() {
        C0EV3 c0ev3 = this.LIZ;
        int iHashCode = (c0ev3 == null ? 0 : c0ev3.hashCode()) * 31;
        InterfaceC372460EcD interfaceC372460EcD = this.LIZIZ;
        int iHashCode2 = (iHashCode + (interfaceC372460EcD == null ? 0 : interfaceC372460EcD.hashCode())) * 31;
        C389960FAp c389960FAp = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (c389960FAp == null ? 0 : c389960FAp.hashCode())) * 31;
        C0F8Q c0f8q = this.LIZLLL;
        return iHashCode3 + (c0f8q != null ? c0f8q.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BorderCache(imageBitmap=");
        sb.append(this.LIZ);
        sb.append(", canvas=");
        sb.append(this.LIZIZ);
        sb.append(", canvasDrawScope=");
        sb.append(this.LIZJ);
        sb.append(", borderPath=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0F8T(int i) {
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = null;
        this.LIZLLL = null;
    }
}
