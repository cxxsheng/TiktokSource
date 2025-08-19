package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VJh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C799900VJh implements C0V3H {
    public final String LIZ;
    public final Float LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;
    public final Integer LJ;
    public final String LJFF;

    public C799900VJh() {
        this(null, 63);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C799900VJh)) {
            return false;
        }
        C799900VJh c799900VJh = (C799900VJh) obj;
        return Intrinsics.areEqual(this.LIZ, c799900VJh.LIZ) && Intrinsics.areEqual((Object) this.LIZIZ, (Object) c799900VJh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c799900VJh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c799900VJh.LIZLLL) && Intrinsics.areEqual(this.LJ, c799900VJh.LJ) && Intrinsics.areEqual(this.LJFF, c799900VJh.LJFF);
    }

    public final int hashCode() {
        int iHashCode = this.LIZ.hashCode() * 31;
        Float f = this.LIZIZ;
        int iHashCode2 = (iHashCode + (f == null ? 0 : f.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJ;
        return ((iHashCode4 + (num3 != null ? num3.hashCode() : 0)) * 31) + this.LJFF.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AccountRootUIState(contentDescription=");
        sb.append(this.LIZ);
        sb.append(", contentViewGuidelinePercent=");
        sb.append(this.LIZIZ);
        sb.append(", contentViewGuidelineBegin=");
        sb.append(this.LIZJ);
        sb.append(", offsetWhenThemeShow=");
        sb.append(this.LIZLLL);
        sb.append(", otherLoginSectionGuidelineDpEnd=");
        sb.append(this.LJ);
        sb.append(", contentViewGuidelineMode=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C799900VJh(String str, int i) {
        String str2;
        String str3 = (i & 1) != 0 ? "" : str;
        if ((i & 32) != 0) {
            str2 = "percent";
        } else {
            str2 = null;
        }
        this(str3, null, null, null, null, str2);
    }

    public C799900VJh(String contentDescription, Float f, Integer num, Integer num2, Integer num3, String contentViewGuidelineMode) {
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(contentViewGuidelineMode, "contentViewGuidelineMode");
        this.LIZ = contentDescription;
        this.LIZIZ = f;
        this.LIZJ = num;
        this.LIZLLL = num2;
        this.LJ = num3;
        this.LJFF = contentViewGuidelineMode;
    }

    public static C799900VJh LIZ(C799900VJh c799900VJh, Float f, Integer num, Integer num2, Integer num3, String str, int i) {
        String contentDescription;
        String contentViewGuidelineMode = str;
        Integer num4 = num3;
        Integer num5 = num2;
        Integer num6 = num;
        Float f2 = f;
        if ((i & 1) != 0) {
            contentDescription = c799900VJh.LIZ;
        } else {
            contentDescription = null;
        }
        if ((i & 2) != 0) {
            f2 = c799900VJh.LIZIZ;
        }
        if ((i & 4) != 0) {
            num6 = c799900VJh.LIZJ;
        }
        if ((i & 8) != 0) {
            num5 = c799900VJh.LIZLLL;
        }
        if ((i & 16) != 0) {
            num4 = c799900VJh.LJ;
        }
        if ((i & 32) != 0) {
            contentViewGuidelineMode = c799900VJh.LJFF;
        }
        c799900VJh.getClass();
        Intrinsics.checkNotNullParameter(contentDescription, "contentDescription");
        Intrinsics.checkNotNullParameter(contentViewGuidelineMode, "contentViewGuidelineMode");
        return new C799900VJh(contentDescription, f2, num6, num5, num4, contentViewGuidelineMode);
    }
}
