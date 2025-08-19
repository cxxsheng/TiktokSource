package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WR5, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WR5 {
    public final String LIZ;
    public final String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0WR5)) {
            return false;
        }
        C0WR5 c0wr5 = (C0WR5) obj;
        return Intrinsics.areEqual(this.LIZ, c0wr5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0wr5.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DanmakuListPanelAction(aid=");
        sb.append(this.LIZ);
        sb.append(", enterMethod=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0WR5(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
