package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ycJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868600ycJ {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1868600ycJ)) {
            return false;
        }
        C1868600ycJ c1868600ycJ = (C1868600ycJ) obj;
        return Intrinsics.areEqual(this.LIZ, c1868600ycJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1868600ycJ.LIZIZ);
    }

    public final int hashCode() {
        return (this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("res:");
        sb.append(this.LIZ);
        sb.append(",sdk:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1868600ycJ(String resVersion) {
        Intrinsics.checkNotNullParameter(resVersion, "resVersion");
        this.LIZ = resVersion;
        this.LIZIZ = "2.1.0";
    }
}
