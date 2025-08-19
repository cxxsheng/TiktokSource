package X;

import com.bytedance.android.shopping.anchorv4.dto.base.VideoModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.NitaOptAB;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cgh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324280Cgh {
    public final List<String> LIZ;
    public final int LIZIZ;
    public final String LIZJ;
    public final VideoModel LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;

    public C324280Cgh() {
        this(null, 0, null, null, null, null, NitaOptAB.OPEN_ALL);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C324280Cgh)) {
            return false;
        }
        C324280Cgh c324280Cgh = (C324280Cgh) obj;
        return Intrinsics.areEqual(this.LIZ, c324280Cgh.LIZ) && this.LIZIZ == c324280Cgh.LIZIZ && Intrinsics.areEqual(this.LIZJ, c324280Cgh.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c324280Cgh.LIZLLL) && Intrinsics.areEqual(this.LJ, c324280Cgh.LJ) && Intrinsics.areEqual(this.LJFF, c324280Cgh.LJFF) && Intrinsics.areEqual(this.LJI, c324280Cgh.LJI);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        VideoModel videoModel = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (videoModel == null ? 0 : videoModel.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode4 = (iHashCode3 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (l2 == null ? 0 : l2.hashCode())) * 31;
        Long l3 = this.LJI;
        return iHashCode5 + (l3 != null ? l3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PDPOpenCommentItemPreviewParam(imageUrlArray=");
        sb.append(this.LIZ);
        sb.append(", imageIndex=");
        sb.append(this.LIZIZ);
        sb.append(", mediaType=");
        sb.append(this.LIZJ);
        sb.append(", video=");
        sb.append(this.LIZLLL);
        sb.append(", commentRank=");
        sb.append(this.LJ);
        sb.append(", buyerShowCount=");
        sb.append(this.LJFF);
        sb.append(", commentId=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C324280Cgh(List imageUrlArray, int i, String str, VideoModel videoModel, Long l, Long l2, int i2) {
        imageUrlArray = (i2 & 1) != 0 ? CollectionsKt__CollectionsKt.emptyList() : imageUrlArray;
        i = (i2 & 2) != 0 ? 0 : i;
        str = (i2 & 4) != 0 ? null : str;
        videoModel = (i2 & 8) != 0 ? null : videoModel;
        l = (i2 & 16) != 0 ? null : l;
        l2 = (i2 & 64) != 0 ? 0L : l2;
        Intrinsics.checkNotNullParameter(imageUrlArray, "imageUrlArray");
        this.LIZ = imageUrlArray;
        this.LIZIZ = i;
        this.LIZJ = str;
        this.LIZLLL = videoModel;
        this.LJ = l;
        this.LJFF = null;
        this.LJI = l2;
    }
}
