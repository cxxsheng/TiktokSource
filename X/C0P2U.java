package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2U, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2U {
    public final C642650P2m LIZ;
    public final C0P2W LIZIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCPositionInfo(position=");
        sb.append(this.LIZ);
        sb.append(", orientation=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0P2U(C642650P2m position, C0P2W orientation) {
        Intrinsics.checkNotNullParameter(position, "position");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.LIZ = position;
        this.LIZIZ = orientation;
    }
}
