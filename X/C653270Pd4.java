package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pd4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C653270Pd4 {
    public final AbstractC653120Pcp LIZ;
    public final boolean LIZIZ;

    public C653270Pd4() {
        this(null, false, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C653270Pd4)) {
            return false;
        }
        C653270Pd4 c653270Pd4 = (C653270Pd4) obj;
        return Intrinsics.areEqual(this.LIZ, c653270Pd4.LIZ) && this.LIZIZ == c653270Pd4.LIZIZ;
    }

    public final int hashCode() {
        AbstractC653120Pcp abstractC653120Pcp = this.LIZ;
        return ((abstractC653120Pcp == null ? 0 : abstractC653120Pcp.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MidiUIState(action=");
        sb.append(this.LIZ);
        sb.append(", midiReady=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C653270Pd4(AbstractC653120Pcp abstractC653120Pcp, boolean z, int i) {
        abstractC653120Pcp = (i & 1) != 0 ? null : abstractC653120Pcp;
        z = (i & 2) != 0 ? false : z;
        this.LIZ = abstractC653120Pcp;
        this.LIZIZ = z;
    }
}
