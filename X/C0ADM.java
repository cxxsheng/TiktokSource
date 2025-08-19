package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ADM, reason: invalid class name */
/* loaded from: classes51.dex */
public final class C0ADM {
    public final String LIZ = null;
    public final Integer LIZIZ = null;
    public final Integer LIZJ = null;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0ADM)) {
            return false;
        }
        C0ADM c0adm = (C0ADM) obj;
        return Intrinsics.areEqual(this.LIZ, c0adm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0adm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0adm.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        return iHashCode2 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CustomButtonUiState(text=");
        sb.append(this.LIZ);
        sb.append(", textColor=");
        sb.append(this.LIZIZ);
        sb.append(", background=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }
}
