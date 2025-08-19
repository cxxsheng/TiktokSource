package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03WP, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03WP {
    public final String LIZ;
    public final String LIZIZ;
    public final Aweme LIZJ;
    public final C1025120cfr LIZLLL;
    public final boolean LJ;
    public final String LJFF;
    public final Integer LJI;
    public final boolean LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C03WP)) {
            return false;
        }
        C03WP c03wp = (C03WP) obj;
        return Intrinsics.areEqual(this.LIZ, c03wp.LIZ) && Intrinsics.areEqual(this.LIZIZ, c03wp.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c03wp.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c03wp.LIZLLL) && this.LJ == c03wp.LJ && Intrinsics.areEqual(this.LJFF, c03wp.LJFF) && Intrinsics.areEqual(this.LJI, c03wp.LJI) && this.LJII == c03wp.LJII;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Aweme aweme = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (aweme == null ? 0 : aweme.hashCode())) * 31;
        C1025120cfr c1025120cfr = this.LIZLLL;
        int iHashCode4 = (((iHashCode3 + (c1025120cfr == null ? 0 : c1025120cfr.hashCode())) * 31) + (this.LJ ? 1231 : 1237)) * 31;
        String str3 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJI;
        return ((iHashCode5 + (num != null ? num.hashCode() : 0)) * 31) + (this.LJII ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PinchViewDurationMobParams(from=");
        sb.append(this.LIZ);
        sb.append(", enterFrom=");
        sb.append(this.LIZIZ);
        sb.append(", aweme=");
        sb.append(this.LIZJ);
        sb.append(", feedItemFragment=");
        sb.append(this.LIZLLL);
        sb.append(", isFromSingle=");
        sb.append(this.LJ);
        sb.append(", enterMethod=");
        sb.append(this.LJFF);
        sb.append(", slidesPhotoPosition=");
        sb.append(this.LJI);
        sb.append(", isSlidesPhotosFinish=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C03WP() {
        this(null, null, null, null, false, null, null, false);
    }

    public C03WP(String str, String str2, Aweme aweme, C1025120cfr c1025120cfr, boolean z, String str3, Integer num, boolean z2) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = aweme;
        this.LIZLLL = c1025120cfr;
        this.LJ = z;
        this.LJFF = str3;
        this.LJI = num;
        this.LJII = z2;
    }
}
