package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855430XaM {
    public final boolean LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final long LJFF;
    public final long LJI;
    public final List<String> LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C855430XaM)) {
            return false;
        }
        C855430XaM c855430XaM = (C855430XaM) obj;
        return this.LIZ == c855430XaM.LIZ && Intrinsics.areEqual(this.LIZIZ, c855430XaM.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c855430XaM.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c855430XaM.LIZLLL) && Intrinsics.areEqual(this.LJ, c855430XaM.LJ) && this.LJFF == c855430XaM.LJFF && this.LJI == c855430XaM.LJI && Intrinsics.areEqual(this.LJII, c855430XaM.LJII);
    }

    public final int hashCode() {
        int iHashCode = (((((((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31) + this.LIZLLL.hashCode()) * 31) + this.LJ.hashCode()) * 31;
        long j = this.LJFF;
        int i = (iHashCode + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJI;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        List<String> list = this.LJII;
        return i2 + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SupportReverseConfig(supportReverseUiMode=");
        sb.append(this.LIZ);
        sb.append(", reverseBgLightColor=");
        sb.append(this.LIZIZ);
        sb.append(", reverseBgDarkColor=");
        sb.append(this.LIZJ);
        sb.append(", reverseFontLightColor=");
        sb.append(this.LIZLLL);
        sb.append(", reverseFontDarkColor=");
        sb.append(this.LJ);
        sb.append(", reverseRecoverDelay=");
        sb.append(this.LJFF);
        sb.append(", reverseRecoverDuration=");
        sb.append(this.LJI);
        sb.append(", enableTabIdList=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C855430XaM() {
        this(false, "", "", "", "", 0L, 0L, null);
    }

    public C855430XaM(boolean z, String reverseBgLightColor, String reverseBgDarkColor, String reverseFontLightColor, String reverseFontDarkColor, long j, long j2, List<String> list) {
        Intrinsics.checkNotNullParameter(reverseBgLightColor, "reverseBgLightColor");
        Intrinsics.checkNotNullParameter(reverseBgDarkColor, "reverseBgDarkColor");
        Intrinsics.checkNotNullParameter(reverseFontLightColor, "reverseFontLightColor");
        Intrinsics.checkNotNullParameter(reverseFontDarkColor, "reverseFontDarkColor");
        this.LIZ = z;
        this.LIZIZ = reverseBgLightColor;
        this.LIZJ = reverseBgDarkColor;
        this.LIZLLL = reverseFontLightColor;
        this.LJ = reverseFontDarkColor;
        this.LJFF = j;
        this.LJI = j2;
        this.LJII = list;
    }
}
