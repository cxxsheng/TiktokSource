package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CLT, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0CLT {
    public final Object LIZ;
    public int LIZIZ;
    public int LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0CLT)) {
            return false;
        }
        C0CLT c0clt = (C0CLT) obj;
        return Intrinsics.areEqual(this.LIZ, c0clt.LIZ) && this.LIZIZ == c0clt.LIZIZ && this.LIZJ == c0clt.LIZJ;
    }

    public final int hashCode() {
        Object obj = this.LIZ;
        return ((((obj == null ? 0 : obj.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RemoteView(view=");
        sb.append(this.LIZ);
        sb.append(", width=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0CLT(int i, int i2, Object obj) {
        this.LIZ = obj;
        this.LIZIZ = i;
        this.LIZJ = i2;
    }
}
