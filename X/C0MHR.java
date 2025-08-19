package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MHR, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MHR {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final boolean LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0MHR)) {
            return false;
        }
        C0MHR c0mhr = (C0MHR) obj;
        return this.LIZ == c0mhr.LIZ && Intrinsics.areEqual(this.LIZIZ, c0mhr.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0mhr.LIZJ) && this.LIZLLL == c0mhr.LIZLLL;
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZLLL ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("STSelectPanelParams(supportOutShare=");
        sb.append(this.LIZ);
        sb.append(", selectBtnText=");
        sb.append(this.LIZIZ);
        sb.append(", createGroupBtnText=");
        sb.append(this.LIZJ);
        sb.append(", needHalfFloatAfterSendMessage=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0MHR(boolean z, String str, String str2, boolean z2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = z2;
    }
}
