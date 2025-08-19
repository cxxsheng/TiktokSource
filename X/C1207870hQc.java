package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hQc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1207870hQc {
    public final String LIZ;
    public final Boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1207870hQc)) {
            return false;
        }
        C1207870hQc c1207870hQc = (C1207870hQc) obj;
        return Intrinsics.areEqual(this.LIZ, c1207870hQc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1207870hQc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1207870hQc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1207870hQc.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReAnswerOperationHandleExtra(source=");
        sb.append(this.LIZ);
        sb.append(", forceDeepMode=");
        sb.append(this.LIZIZ);
        sb.append(", reAnswerSchema=");
        sb.append(this.LIZJ);
        sb.append(", deepModeReAnswerSchema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1207870hQc(Boolean bool, String str, String str2, int i) {
        bool = (i & 2) != 0 ? null : bool;
        str = (i & 4) != 0 ? null : str;
        str2 = (i & 8) != 0 ? null : str2;
        this.LIZ = "click_repeat_answer";
        this.LIZIZ = bool;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
