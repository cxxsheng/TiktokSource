package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0P2W, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0P2W {
    public final C642530P2a LIZ;
    public final C642530P2a LIZIZ;
    public final C642530P2a LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RTCSpatialAudioHumanOrientation(forward=");
        sb.append(this.LIZ);
        sb.append(", right=");
        sb.append(this.LIZIZ);
        sb.append(", up=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0P2W(C642530P2a forward, C642530P2a right, C642530P2a up) {
        Intrinsics.checkNotNullParameter(forward, "forward");
        Intrinsics.checkNotNullParameter(right, "right");
        Intrinsics.checkNotNullParameter(up, "up");
        this.LIZ = forward;
        this.LIZIZ = right;
        this.LIZJ = up;
    }
}
