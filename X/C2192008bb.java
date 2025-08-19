package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08bb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2192008bb {
    public final String LIZ;
    public final String LIZIZ;
    public int LIZJ;

    public C2192008bb() {
        this(null, 0, 15);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2192008bb)) {
            return false;
        }
        C2192008bb c2192008bb = (C2192008bb) obj;
        return Intrinsics.areEqual(this.LIZ, c2192008bb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2192008bb.LIZIZ) && Intrinsics.areEqual((Object) null, (Object) null) && this.LIZJ == c2192008bb.LIZJ;
    }

    public final int hashCode() {
        return (((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31 * 31) + this.LIZJ;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IndexResult(headId=");
        sb.append(this.LIZ);
        sb.append(", text=");
        sb.append(this.LIZIZ);
        sb.append(", drawable=");
        sb.append((Object) null);
        sb.append(", count=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2192008bb(String text, int i, int i2) {
        String headId;
        if ((i2 & 1) != 0) {
            headId = "";
        } else {
            headId = null;
        }
        text = (i2 & 2) != 0 ? "" : text;
        i = (i2 & 8) != 0 ? 0 : i;
        Intrinsics.checkNotNullParameter(headId, "headId");
        Intrinsics.checkNotNullParameter(text, "text");
        this.LIZ = headId;
        this.LIZIZ = text;
        this.LIZJ = i;
    }
}
