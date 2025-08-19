package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0N0V, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0N0V {
    public final String LIZ;
    public final String LIZIZ;
    public final long LIZJ;
    public final C0JY7 LIZLLL;

    public final int hashCode() {
        return this.LIZIZ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sceneId = ");
        sb.append(this.LIZ);
        sb.append(", containerId = ");
        sb.append(this.LIZIZ);
        sb.append(", timestamp = ");
        sb.append(this.LIZJ);
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (obj == null || !(obj instanceof C0N0V)) {
            return false;
        }
        C0N0V c0n0v = (C0N0V) obj;
        if (!Intrinsics.areEqual(this.LIZ, c0n0v.LIZ) || !Intrinsics.areEqual(this.LIZIZ, c0n0v.LIZIZ) || this.LIZIZ.length() <= 0) {
            return false;
        }
        return true;
    }

    public C0N0V(String sceneID, String containerID, long j, C0JY7 c0jy7) {
        Intrinsics.checkNotNullParameter(sceneID, "sceneID");
        Intrinsics.checkNotNullParameter(containerID, "containerID");
        this.LIZ = sceneID;
        this.LIZIZ = containerID;
        this.LIZJ = j;
        this.LIZLLL = c0jy7;
    }
}
