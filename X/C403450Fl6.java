package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fl6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C403450Fl6 {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C403450Fl6)) {
            return false;
        }
        C403450Fl6 c403450Fl6 = (C403450Fl6) obj;
        return Intrinsics.areEqual(this.LIZ, c403450Fl6.LIZ) && Intrinsics.areEqual(this.LIZIZ, c403450Fl6.LIZIZ) && this.LIZJ == c403450Fl6.LIZJ;
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        return ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoOperateActionParam(action=");
        sb.append(this.LIZ);
        sb.append(", category=");
        sb.append(this.LIZIZ);
        sb.append(", isManual=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C403450Fl6() {
        this(0, 0, true);
    }

    public C403450Fl6(Integer num, Integer num2, boolean z) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = z;
    }
}
