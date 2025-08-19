package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GsL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C433420GsL {
    public int LIZ;
    public C0XF7 LIZIZ;

    public C433420GsL() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C433420GsL)) {
            return false;
        }
        C433420GsL c433420GsL = (C433420GsL) obj;
        return this.LIZ == c433420GsL.LIZ && Intrinsics.areEqual(this.LIZIZ, c433420GsL.LIZIZ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        C0XF7 c0xf7 = this.LIZIZ;
        return i + (c0xf7 == null ? 0 : c0xf7.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DraftItemBean(draftCount=");
        sb.append(this.LIZ);
        sb.append(", draftCellData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C433420GsL(int i) {
        this.LIZ = 0;
        this.LIZIZ = null;
    }
}
