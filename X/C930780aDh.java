package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aDh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C930780aDh {
    public final ImageModel LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final Integer LJ;
    public final int LJFF;
    public final String LJI;

    public C930780aDh() {
        this(null, null, null, null, null, 0, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C930780aDh)) {
            return false;
        }
        C930780aDh c930780aDh = (C930780aDh) obj;
        return Intrinsics.areEqual(this.LIZ, c930780aDh.LIZ) && Intrinsics.areEqual(this.LIZIZ, c930780aDh.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c930780aDh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c930780aDh.LIZLLL) && Intrinsics.areEqual(this.LJ, c930780aDh.LJ) && this.LJFF == c930780aDh.LJFF && Intrinsics.areEqual(this.LJI, c930780aDh.LJI);
    }

    public final int hashCode() {
        ImageModel imageModel = this.LIZ;
        int iHashCode = (imageModel == null ? 0 : imageModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJ;
        return ((((iHashCode4 + (num != null ? num.hashCode() : 0)) * 31) + this.LJFF) * 31) + this.LJI.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IMFeedViewBottomCardInfo(icon=");
        sb.append(this.LIZ);
        sb.append(", mainTitle=");
        sb.append(this.LIZIZ);
        sb.append(", subTitle=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(", iconId=");
        sb.append(this.LJ);
        sb.append(", isShowingWishListOrPk=");
        sb.append(this.LJFF);
        sb.append(", bannerType=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C930780aDh(ImageModel imageModel, String str, String str2, String str3, Integer num, int i, String bannerType, int i2) {
        imageModel = (i2 & 1) != 0 ? null : imageModel;
        str = (i2 & 2) != 0 ? "" : str;
        str2 = (i2 & 4) != 0 ? "" : str2;
        str3 = (i2 & 8) != 0 ? "" : str3;
        num = (i2 & 16) != 0 ? 0 : num;
        i = (i2 & 32) != 0 ? -1 : i;
        bannerType = (i2 & 64) != 0 ? "" : bannerType;
        Intrinsics.checkNotNullParameter(bannerType, "bannerType");
        this.LIZ = imageModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = num;
        this.LJFF = i;
        this.LJI = bannerType;
    }
}
