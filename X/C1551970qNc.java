package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qNc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1551970qNc {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1551970qNc)) {
            return false;
        }
        C1551970qNc c1551970qNc = (C1551970qNc) obj;
        return Intrinsics.areEqual(this.LIZ, c1551970qNc.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1551970qNc.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1551970qNc.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1551970qNc.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ConvertFeedbackData(aid=");
        sb.append(this.LIZ);
        sb.append(", cid=");
        sb.append(this.LIZIZ);
        sb.append(", lynxRawData=");
        sb.append(this.LIZJ);
        sb.append(", logExtra=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1551970qNc(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
