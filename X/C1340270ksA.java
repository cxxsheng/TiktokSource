package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ksA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1340270ksA {

    @SerializedName("action_button_title")
    public final String LIZ;

    @SerializedName("background_image_url")
    public final String LIZIZ;

    @SerializedName("play_url_array")
    public final ArrayList<String> LIZJ;

    @SerializedName("max_negative_action_times")
    public final Integer LIZLLL;

    @SerializedName("interval_after_negative_action")
    public final Integer LJ;

    @SerializedName("interval_after_request_data_empty")
    public final Integer LJFF;

    @SerializedName("insert_fetch")
    public final Integer LJI;

    @SerializedName("insert_index")
    public final Integer LJII;

    @SerializedName("request_small_card_count")
    public final Integer LJIIIIZZ;

    @SerializedName("request_big_card_count")
    public final Integer LJIIIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1340270ksA)) {
            return false;
        }
        C1340270ksA c1340270ksA = (C1340270ksA) obj;
        return Intrinsics.areEqual(this.LIZ, c1340270ksA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1340270ksA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1340270ksA.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1340270ksA.LIZLLL) && Intrinsics.areEqual(this.LJ, c1340270ksA.LJ) && Intrinsics.areEqual(this.LJFF, c1340270ksA.LJFF) && Intrinsics.areEqual(this.LJI, c1340270ksA.LJI) && Intrinsics.areEqual(this.LJII, c1340270ksA.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c1340270ksA.LJIIIIZZ) && Intrinsics.areEqual(this.LJIIIZ, c1340270ksA.LJIIIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        ArrayList<String> arrayList = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Integer num = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Integer num5 = this.LJII;
        int iHashCode8 = (iHashCode7 + (num5 == null ? 0 : num5.hashCode())) * 31;
        Integer num6 = this.LJIIIIZZ;
        int iHashCode9 = (iHashCode8 + (num6 == null ? 0 : num6.hashCode())) * 31;
        Integer num7 = this.LJIIIZ;
        return iHashCode9 + (num7 != null ? num7.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FamiliarFeedMultiStickerCardSettings(actionButtonTitle=");
        sb.append(this.LIZ);
        sb.append(", backgroundImageUrl=");
        sb.append(this.LIZIZ);
        sb.append(", playUrl=");
        sb.append(this.LIZJ);
        sb.append(", maxNegativeActionTimes=");
        sb.append(this.LIZLLL);
        sb.append(", intervalAfterNegativeAction=");
        sb.append(this.LJ);
        sb.append(", intervalAfterRequestDataEmpty=");
        sb.append(this.LJFF);
        sb.append(", insertFetch=");
        sb.append(this.LJI);
        sb.append(", insertPosition=");
        sb.append(this.LJII);
        sb.append(", requestSmallCardCount=");
        sb.append(this.LJIIIIZZ);
        sb.append(", requestBigCardCount=");
        sb.append(this.LJIIIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final Integer LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LJFF;
    }

    public final Integer LJ() {
        return this.LIZLLL;
    }

    public final ArrayList<String> LJFF() {
        return this.LIZJ;
    }

    public final Integer LJI() {
        return this.LJIIIIZZ;
    }

    public C1340270ksA() {
        this("试用特效", "https://p3.douyinpic.com/aweme-client-static-resource/feed-multi-sticker-card-bg.webp~tplv-obj.image", C1340250ks8.LIZ, 2, 10, 1, 2, 3, 30, 15);
    }

    public C1340270ksA(String str, String str2, ArrayList<String> arrayList, Integer num, Integer num2, Integer num3, Integer num4, Integer num5, Integer num6, Integer num7) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = arrayList;
        this.LIZLLL = num;
        this.LJ = num2;
        this.LJFF = num3;
        this.LJI = num4;
        this.LJII = num5;
        this.LJIIIIZZ = num6;
        this.LJIIIZ = num7;
    }
}
