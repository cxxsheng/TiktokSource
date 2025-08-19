package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8M, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1B8M implements InterfaceC534800KrT {
    public final boolean LIZ;
    public final String LIZIZ;
    public final HashMap<String, Object> LIZJ;
    public final boolean LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RefreshEvent, isTriggeredByNav:");
        sb.append(this.LIZ);
        sb.append(", reason:");
        sb.append(this.LIZIZ);
        return StringBuilderCache.release(sb);
    }

    public C1B8M(boolean z, String reason, int i) {
        boolean z2;
        if ((i & 8) != 0) {
            z2 = true;
        } else {
            z2 = false;
        }
        Intrinsics.checkNotNullParameter(reason, "reason");
        this.LIZ = z;
        this.LIZIZ = reason;
        this.LIZJ = null;
        this.LIZLLL = z2;
    }
}
