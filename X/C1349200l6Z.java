package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l6Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1349200l6Z {
    public final String LIZ;
    public final C1349210l6a LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1349200l6Z)) {
            return false;
        }
        C1349200l6Z c1349200l6Z = (C1349200l6Z) obj;
        return Intrinsics.areEqual(this.LIZ, c1349200l6Z.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1349200l6Z.LIZIZ);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        C1349210l6a c1349210l6a = this.LIZIZ;
        return iHashCode + (c1349210l6a == null ? 0 : c1349210l6a.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LynxData(lynxUrl=");
        sb.append(this.LIZ);
        sb.append(", lynxContent=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1349200l6Z(String lynxUrl, C1349210l6a c1349210l6a) {
        Intrinsics.checkNotNullParameter(lynxUrl, "lynxUrl");
        this.LIZ = lynxUrl;
        this.LIZIZ = c1349210l6a;
    }
}
