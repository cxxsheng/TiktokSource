package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pfj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524760pfj {
    public final C2323708wq LIZ;
    public final boolean LIZIZ;
    public final boolean LIZJ;

    public C1524760pfj() {
        this(null, false, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1524760pfj)) {
            return false;
        }
        C1524760pfj c1524760pfj = (C1524760pfj) obj;
        return Intrinsics.areEqual(this.LIZ, c1524760pfj.LIZ) && this.LIZIZ == c1524760pfj.LIZIZ && this.LIZJ == c1524760pfj.LIZJ;
    }

    public final int hashCode() {
        C2323708wq c2323708wq = this.LIZ;
        return ((((c2323708wq == null ? 0 : c2323708wq.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HostInitConfig(settings=");
        sb.append(this.LIZ);
        sb.append(", closeLynxVerify=");
        sb.append(this.LIZIZ);
        sb.append(", enableTTM=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1524760pfj(C2323708wq c2323708wq, boolean z, int i) {
        c2323708wq = (i & 1) != 0 ? null : c2323708wq;
        z = (i & 4) != 0 ? false : z;
        this.LIZ = c2323708wq;
        this.LIZIZ = false;
        this.LIZJ = z;
    }
}
