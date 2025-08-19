package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sk5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C734060Sk5 {
    public final Integer LIZ;
    public final Integer LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Float LJFF;
    public final Float LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C734060Sk5)) {
            return false;
        }
        C734060Sk5 c734060Sk5 = (C734060Sk5) obj;
        return Intrinsics.areEqual(this.LIZ, c734060Sk5.LIZ) && Intrinsics.areEqual(this.LIZIZ, c734060Sk5.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c734060Sk5.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c734060Sk5.LIZLLL) && Intrinsics.areEqual(this.LJ, c734060Sk5.LJ) && Intrinsics.areEqual((Object) this.LJFF, (Object) c734060Sk5.LJFF) && Intrinsics.areEqual((Object) this.LJI, (Object) c734060Sk5.LJI);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Float f = this.LJFF;
        int iHashCode6 = (iHashCode5 + (f == null ? 0 : f.hashCode())) * 31;
        Float f2 = this.LJI;
        return iHashCode6 + (f2 != null ? f2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SubtitlesStyleInfo(color=");
        sb.append(this.LIZ);
        sb.append(", model=");
        sb.append(this.LIZIZ);
        sb.append(", font=");
        sb.append(this.LIZJ);
        sb.append(", subtitleId=");
        sb.append(this.LIZLLL);
        sb.append(", subtitleTemplateId=");
        sb.append(this.LJ);
        sb.append(", x=");
        sb.append(this.LJFF);
        sb.append(", y=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C734060Sk5(Integer num, Integer num2, String str, String str2, String str3, Float f, Float f2) {
        this.LIZ = num;
        this.LIZIZ = num2;
        this.LIZJ = str;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = f;
        this.LJI = f2;
    }
}
