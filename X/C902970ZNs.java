package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZNs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C902970ZNs {
    public final boolean LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;
    public final HashMap<String, String> LIZLLL;

    public C902970ZNs() {
        this(false, false, false, null, 15);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VrBgLogData(roomEntered=");
        sb.append(this.LIZ);
        sb.append(", firstFrameRendered=");
        sb.append(this.LIZIZ);
        sb.append(", bgRendered=");
        sb.append(this.LIZJ);
        sb.append(", extra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C902970ZNs(boolean z, boolean z2, boolean z3, HashMap extra, int i) {
        z = (i & 1) != 0 ? false : z;
        z2 = (i & 2) != 0 ? false : z2;
        z3 = (i & 4) != 0 ? false : z3;
        extra = (i & 8) != 0 ? new HashMap() : extra;
        Intrinsics.checkNotNullParameter(extra, "extra");
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = z3;
        this.LIZLLL = extra;
    }
}
