package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0F6Q, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0F6Q {
    public float LIZ;
    public boolean LIZIZ;
    public C0F7C LIZJ;

    public C0F6Q() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0F6Q)) {
            return false;
        }
        C0F6Q c0f6q = (C0F6Q) obj;
        return Float.compare(this.LIZ, c0f6q.LIZ) == 0 && this.LIZIZ == c0f6q.LIZIZ && Intrinsics.areEqual(this.LIZJ, c0f6q.LIZJ);
    }

    public final int hashCode() {
        int iFloatToIntBits = ((Float.floatToIntBits(this.LIZ) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C0F7C c0f7c = this.LIZJ;
        return iFloatToIntBits + (c0f7c == null ? 0 : c0f7c.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RowColumnParentData(weight=");
        sb.append(this.LIZ);
        sb.append(", fill=");
        sb.append(this.LIZIZ);
        sb.append(", crossAxisAlignment=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0F6Q(int i) {
        this.LIZ = 0.0f;
        this.LIZIZ = true;
        this.LIZJ = null;
    }
}
