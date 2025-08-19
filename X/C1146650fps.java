package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.feed.model.BubbleInfo;
import com.ss.android.ugc.aweme.feed.model.FeedGuideSceneInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0fps, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1146650fps {

    @SerializedName("lynx_schema")
    public final String LIZ;

    @SerializedName("card_data")
    public final String LIZIZ;

    @SerializedName("show_inspire")
    public final Boolean LIZJ;

    @SerializedName("bubble_info")
    public final BubbleInfo LIZLLL;

    @SerializedName("valid_start_time")
    public final Long LJ;

    @SerializedName("valid_end_time")
    public final Long LJFF;

    @SerializedName("guide_scene_info")
    public final FeedGuideSceneInfo LJI;

    @SerializedName("card_id")
    public String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1146650fps)) {
            return false;
        }
        C1146650fps c1146650fps = (C1146650fps) obj;
        return Intrinsics.areEqual(this.LIZ, c1146650fps.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1146650fps.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1146650fps.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1146650fps.LIZLLL) && Intrinsics.areEqual(this.LJ, c1146650fps.LJ) && Intrinsics.areEqual(this.LJFF, c1146650fps.LJFF) && Intrinsics.areEqual(this.LJI, c1146650fps.LJI) && Intrinsics.areEqual(this.LJII, c1146650fps.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        BubbleInfo bubbleInfo = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (bubbleInfo == null ? 0 : bubbleInfo.hashCode())) * 31;
        Long l = this.LJ;
        int iHashCode5 = (iHashCode4 + (l == null ? 0 : l.hashCode())) * 31;
        Long l2 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l2 == null ? 0 : l2.hashCode())) * 31;
        FeedGuideSceneInfo feedGuideSceneInfo = this.LJI;
        int iHashCode7 = (iHashCode6 + (feedGuideSceneInfo == null ? 0 : feedGuideSceneInfo.hashCode())) * 31;
        String str3 = this.LJII;
        return iHashCode7 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Card(lynxSchema=");
        sb.append(this.LIZ);
        sb.append(", cardData=");
        sb.append(this.LIZIZ);
        sb.append(", showInspire=");
        sb.append(this.LIZJ);
        sb.append(", bubbleInfo=");
        sb.append(this.LIZLLL);
        sb.append(", validStartTime=");
        sb.append(this.LJ);
        sb.append(", validEndTime=");
        sb.append(this.LJFF);
        sb.append(", guideSceneInfo=");
        sb.append(this.LJI);
        sb.append(", cardId=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final BubbleInfo LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJII;
    }

    public final FeedGuideSceneInfo LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZ;
    }

    public final Boolean LJFF() {
        return this.LIZJ;
    }

    public final Long LJI() {
        return this.LJFF;
    }

    public final Long LJII() {
        return this.LJ;
    }

    public C1146650fps() {
        this(null, null, Boolean.FALSE, null, 0L, 0L, null, null);
    }

    public final void LJIIIIZZ(String str) {
        this.LJII = str;
    }

    public C1146650fps(String str, String str2, Boolean bool, BubbleInfo bubbleInfo, Long l, Long l2, FeedGuideSceneInfo feedGuideSceneInfo, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = bubbleInfo;
        this.LJ = l;
        this.LJFF = l2;
        this.LJI = feedGuideSceneInfo;
        this.LJII = str3;
    }
}
