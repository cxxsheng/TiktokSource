package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0caM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1021710caM {
    public final String LIZ;
    public final String LIZIZ;
    public final boolean LIZJ;
    public final C20199513u2 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1021710caM)) {
            return false;
        }
        C1021710caM c1021710caM = (C1021710caM) obj;
        return Intrinsics.areEqual(this.LIZ, c1021710caM.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1021710caM.LIZIZ) && this.LIZJ == c1021710caM.LIZJ && Intrinsics.areEqual(this.LIZLLL, c1021710caM.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + (this.LIZJ ? 1231 : 1237)) * 31;
        C20199513u2 c20199513u2 = this.LIZLLL;
        return iHashCode2 + (c20199513u2 != null ? c20199513u2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleState(componentId=");
        sb.append(this.LIZ);
        sb.append(", tabId=");
        sb.append(this.LIZIZ);
        sb.append(", isShowing=");
        sb.append(this.LIZJ);
        sb.append(", homeTabLocation=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1021710caM(C20199513u2 c20199513u2, String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
        this.LIZLLL = c20199513u2;
    }
}
