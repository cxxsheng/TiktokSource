package X;

import com.bytedance.android.livesdk.message.linker.MultiAnchorExtra;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16kk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20906316kk {
    public final int LIZ;
    public final int LIZIZ;
    public final MultiAnchorExtra LIZJ;

    public C20906316kk() {
        this(0, 7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20906316kk)) {
            return false;
        }
        C20906316kk c20906316kk = (C20906316kk) obj;
        return this.LIZ == c20906316kk.LIZ && this.LIZIZ == c20906316kk.LIZIZ && Intrinsics.areEqual(this.LIZJ, c20906316kk.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        MultiAnchorExtra multiAnchorExtra = this.LIZJ;
        return i + (multiAnchorExtra == null ? 0 : multiAnchorExtra.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Extra(multiPkMode=");
        sb.append(this.LIZ);
        sb.append(", inviterFromScene=");
        sb.append(this.LIZIZ);
        sb.append(", multiAnchorExtra=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C20906316kk(int i, int i2) {
        this.LIZ = (i2 & 1) != 0 ? 0 : i;
        this.LIZIZ = 0;
        this.LIZJ = null;
    }
}
