package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bFe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970430bFe {
    public final Boolean LIZ;
    public final String LIZIZ;
    public final int LIZJ;
    public final String LIZLLL;
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970430bFe)) {
            return false;
        }
        C970430bFe c970430bFe = (C970430bFe) obj;
        return Intrinsics.areEqual(this.LIZ, c970430bFe.LIZ) && Intrinsics.areEqual(this.LIZIZ, c970430bFe.LIZIZ) && this.LIZJ == c970430bFe.LIZJ && Intrinsics.areEqual(this.LIZLLL, c970430bFe.LIZLLL) && Intrinsics.areEqual(this.LJ, c970430bFe.LJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.LIZJ) * 31;
        String str2 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool2 = this.LJ;
        return iHashCode3 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("QuestionnaireParam(hasFeelGood=");
        sb.append(this.LIZ);
        sb.append(", taskId=");
        sb.append(this.LIZIZ);
        sb.append(", surveyType=");
        sb.append(this.LIZJ);
        sb.append(", questionnaireUrl=");
        sb.append(this.LIZLLL);
        sb.append(", byteSurvey=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C970430bFe(Boolean bool, String str, int i, String str2, Boolean bool2) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = i;
        this.LIZLLL = str2;
        this.LJ = bool2;
    }
}
