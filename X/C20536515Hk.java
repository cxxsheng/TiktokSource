package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.awemepushapi.BannerStruct;
import com.ss.android.ugc.awemepushapi.PushGuideSelection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15Hk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20536515Hk {
    public final String LIZ;
    public final PushGuideSelection LIZIZ;
    public final double LIZJ;
    public final String LIZLLL;
    public final BannerStruct LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20536515Hk)) {
            return false;
        }
        C20536515Hk c20536515Hk = (C20536515Hk) obj;
        return Intrinsics.areEqual(this.LIZ, c20536515Hk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c20536515Hk.LIZIZ) && Double.compare(this.LIZJ, c20536515Hk.LIZJ) == 0 && Intrinsics.areEqual(this.LIZLLL, c20536515Hk.LIZLLL) && Intrinsics.areEqual(this.LJ, c20536515Hk.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        long jDoubleToLongBits = Double.doubleToLongBits(this.LIZJ);
        int i = (iHashCode + ((int) (jDoubleToLongBits ^ (jDoubleToLongBits >>> 32)))) * 31;
        String str = this.LIZLLL;
        int iHashCode2 = (i + (str == null ? 0 : str.hashCode())) * 31;
        BannerStruct bannerStruct = this.LJ;
        return iHashCode2 + (bannerStruct != null ? bannerStruct.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PushGuideBannerData(pushNotice=");
        sb.append(this.LIZ);
        sb.append(", pushSelection=");
        sb.append(this.LIZIZ);
        sb.append(", groupId=");
        sb.append(this.LIZJ);
        sb.append(", extraStr=");
        sb.append(this.LIZLLL);
        sb.append(", bannerStruct=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C20536515Hk(String str, PushGuideSelection pushGuideSelection, double d, String str2) {
        this(str, pushGuideSelection, d, str2, null);
    }

    public C20536515Hk(String pushNotice, PushGuideSelection pushSelection, double d, String str, BannerStruct bannerStruct) {
        Intrinsics.checkNotNullParameter(pushNotice, "pushNotice");
        Intrinsics.checkNotNullParameter(pushSelection, "pushSelection");
        this.LIZ = pushNotice;
        this.LIZIZ = pushSelection;
        this.LIZJ = d;
        this.LIZLLL = str;
        this.LJ = bannerStruct;
    }
}
