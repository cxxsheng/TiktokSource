package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0a4Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C925120a4Z {
    public final boolean LIZ;
    public final C925110a4Y LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C925120a4Z)) {
            return false;
        }
        C925120a4Z c925120a4Z = (C925120a4Z) obj;
        return this.LIZ == c925120a4Z.LIZ && Intrinsics.areEqual(this.LIZIZ, c925120a4Z.LIZIZ) && this.LIZJ == c925120a4Z.LIZJ;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        C925110a4Y c925110a4Y = this.LIZIZ;
        return ((i + (c925110a4Y == null ? 0 : c925110a4Y.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RoomBackCardShowEvent(isShow=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(", onLeave=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C925120a4Z(boolean z, C925110a4Y c925110a4Y, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = c925110a4Y;
        this.LIZJ = z2;
    }
}
