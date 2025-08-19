package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide.GuideActionType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide.GuideContentType;
import com.ss.android.ugc.aweme.lvideo.theater.api.model.lvt_entry_guide.GuideNotifyType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vsk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C815870Vsk {

    @SerializedName("ContentID")
    public final String LIZ;

    @SerializedName("ContentName")
    public final String LIZIZ;

    @SerializedName("CoverUrl")
    public final C408970Fu0 LIZJ;

    @SerializedName("Period")
    public final Integer LIZLLL;

    @SerializedName("SuffixDesc")
    public final String LJ;

    @SerializedName("AlbumID")
    public final String LJFF;

    @SerializedName("NotifyType")
    public final GuideNotifyType LJI;

    @SerializedName("ContentType")
    public final GuideContentType LJII;

    @SerializedName("ActionType")
    public final GuideActionType LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C815870Vsk)) {
            return false;
        }
        C815870Vsk c815870Vsk = (C815870Vsk) obj;
        return Intrinsics.areEqual(this.LIZ, c815870Vsk.LIZ) && Intrinsics.areEqual(this.LIZIZ, c815870Vsk.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c815870Vsk.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c815870Vsk.LIZLLL) && Intrinsics.areEqual(this.LJ, c815870Vsk.LJ) && Intrinsics.areEqual(this.LJFF, c815870Vsk.LJFF) && this.LJI == c815870Vsk.LJI && this.LJII == c815870Vsk.LJII && this.LJIIIIZZ == c815870Vsk.LJIIIIZZ;
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        C408970Fu0 c408970Fu0 = this.LIZJ;
        int iHashCode2 = (iHashCode + (c408970Fu0 == null ? 0 : c408970Fu0.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LJ;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJFF;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        GuideNotifyType guideNotifyType = this.LJI;
        int iHashCode6 = (iHashCode5 + (guideNotifyType == null ? 0 : guideNotifyType.hashCode())) * 31;
        GuideContentType guideContentType = this.LJII;
        int iHashCode7 = (iHashCode6 + (guideContentType == null ? 0 : guideContentType.hashCode())) * 31;
        GuideActionType guideActionType = this.LJIIIIZZ;
        return iHashCode7 + (guideActionType != null ? guideActionType.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LVTEntryGuideInfo(contentId=");
        sb.append(this.LIZ);
        sb.append(", contentName=");
        sb.append(this.LIZIZ);
        sb.append(", cover=");
        sb.append(this.LIZJ);
        sb.append(", period=");
        sb.append(this.LIZLLL);
        sb.append(", suffixDesc=");
        sb.append(this.LJ);
        sb.append(", albumId=");
        sb.append(this.LJFF);
        sb.append(", notifyType=");
        sb.append(this.LJI);
        sb.append(", contentType=");
        sb.append(this.LJII);
        sb.append(", actionType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final GuideActionType LIZ() {
        return this.LJIIIIZZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final GuideContentType LJ() {
        return this.LJII;
    }

    public final C408970Fu0 LJFF() {
        return this.LIZJ;
    }

    public final GuideNotifyType LJI() {
        return this.LJI;
    }

    public final Integer LJII() {
        return this.LIZLLL;
    }

    public final String LJIIIIZZ() {
        return this.LJ;
    }

    public C815870Vsk(String contentId, String contentName, C408970Fu0 c408970Fu0, Integer num, String str, String str2, GuideNotifyType guideNotifyType, GuideContentType guideContentType, GuideActionType guideActionType) {
        Intrinsics.checkNotNullParameter(contentId, "contentId");
        Intrinsics.checkNotNullParameter(contentName, "contentName");
        this.LIZ = contentId;
        this.LIZIZ = contentName;
        this.LIZJ = c408970Fu0;
        this.LIZLLL = num;
        this.LJ = str;
        this.LJFF = str2;
        this.LJI = guideNotifyType;
        this.LJII = guideContentType;
        this.LJIIIIZZ = guideActionType;
    }
}
