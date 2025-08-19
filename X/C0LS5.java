package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LS5, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LS5 {
    public final String LIZ;
    public final String LIZIZ;

    /* JADX WARN: Illegal instructions before constructor call */
    public C0LS5() {
        String str = null;
        this(str, str, 3);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LS5)) {
            return false;
        }
        C0LS5 c0ls5 = (C0LS5) obj;
        return Intrinsics.areEqual(this.LIZ, c0ls5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ls5.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RecommendFrameStepResultData(resultValue=");
        sb.append(this.LIZ);
        sb.append(", extraMsg=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0LS5(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }

    public /* synthetic */ C0LS5(String str, String str2, int i) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2);
    }
}
