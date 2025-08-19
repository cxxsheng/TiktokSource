package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0R9E, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R9E {
    public C0R8G LIZ;
    public C0R8G LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0R9E)) {
            return false;
        }
        C0R9E c0r9e = (C0R9E) obj;
        return Intrinsics.areEqual(this.LIZ, c0r9e.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0r9e.LIZIZ);
    }

    public final int hashCode() {
        C0R8G c0r8g = this.LIZ;
        int iHashCode = (c0r8g == null ? 0 : c0r8g.hashCode()) * 31;
        C0R8G c0r8g2 = this.LIZIZ;
        return iHashCode + (c0r8g2 != null ? c0r8g2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TakePhotoResult(effectResult=");
        sb.append(this.LIZ);
        sb.append(", originResult=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0R9E(C0R8G c0r8g, C0R8G c0r8g2) {
        this.LIZ = c0r8g;
        this.LIZIZ = c0r8g2;
    }
}
