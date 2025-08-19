package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lG8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355130lG8 {
    public final InterfaceC1355150lGA LIZ;
    public final InterfaceC1355140lG9 LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355130lG8)) {
            return false;
        }
        C1355130lG8 c1355130lG8 = (C1355130lG8) obj;
        return Intrinsics.areEqual(this.LIZ, c1355130lG8.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1355130lG8.LIZIZ) && this.LIZJ == c1355130lG8.LIZJ;
    }

    public final int hashCode() {
        InterfaceC1355150lGA interfaceC1355150lGA = this.LIZ;
        int iHashCode = (interfaceC1355150lGA == null ? 0 : interfaceC1355150lGA.hashCode()) * 31;
        InterfaceC1355140lG9 interfaceC1355140lG9 = this.LIZIZ;
        return ((iHashCode + (interfaceC1355140lG9 != null ? interfaceC1355140lG9.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ImageCallerContext(sceneTag=");
        sb.append(this.LIZ);
        sb.append(", bizTag=");
        sb.append(this.LIZIZ);
        sb.append(", prefetch=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1355130lG8() {
        this(null, null, false);
    }

    public C1355130lG8(InterfaceC1355150lGA interfaceC1355150lGA, InterfaceC1355140lG9 interfaceC1355140lG9, boolean z) {
        this.LIZ = interfaceC1355150lGA;
        this.LIZIZ = interfaceC1355140lG9;
        this.LIZJ = z;
    }
}
