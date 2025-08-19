package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Erm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C382110Erm {
    public final String LIZ;
    public final C383910Eug LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C382110Erm)) {
            return false;
        }
        C382110Erm c382110Erm = (C382110Erm) obj;
        return Intrinsics.areEqual(this.LIZ, c382110Erm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c382110Erm.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        C383910Eug c383910Eug = this.LIZIZ;
        return iHashCode + (c383910Eug != null ? c383910Eug.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CommonCheckParams(table=");
        sb.append(this.LIZ);
        sb.append(", checkData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C382110Erm() {
        this(null, null);
    }

    public C382110Erm(String str, C383910Eug c383910Eug) {
        this.LIZ = str;
        this.LIZIZ = c383910Eug;
    }
}
