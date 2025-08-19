package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public final class EndingPageCardInfo {

    @SerializedName("common_background")
    public final IImageModel LIZ;

    @SerializedName("card_cover")
    public final IImageModel LIZIZ;

    @SerializedName("card_title")
    public final String LIZJ;

    @SerializedName("card_button_icon")
    public final IImageModel LIZLLL;

    @SerializedName("card_button_text")
    public final String LJ;

    @SerializedName("card_url")
    public final String LJFF;

    @SerializedName("jump_type")
    public final String LJI;

    @SerializedName("card_type")
    public final int LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof EndingPageCardInfo)) {
            return false;
        }
        EndingPageCardInfo endingPageCardInfo = (EndingPageCardInfo) obj;
        return Intrinsics.areEqual(this.LIZ, endingPageCardInfo.LIZ) && Intrinsics.areEqual(this.LIZIZ, endingPageCardInfo.LIZIZ) && Intrinsics.areEqual(this.LIZJ, endingPageCardInfo.LIZJ) && Intrinsics.areEqual(this.LIZLLL, endingPageCardInfo.LIZLLL) && Intrinsics.areEqual(this.LJ, endingPageCardInfo.LJ) && Intrinsics.areEqual(this.LJFF, endingPageCardInfo.LJFF) && Intrinsics.areEqual(this.LJI, endingPageCardInfo.LJI) && this.LJII == endingPageCardInfo.LJII;
    }

    public final int hashCode() {
        IImageModel iImageModel = this.LIZ;
        int iHashCode = (iImageModel == null ? 0 : iImageModel.hashCode()) * 31;
        IImageModel iImageModel2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (iImageModel2 == null ? 0 : iImageModel2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        IImageModel iImageModel3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (iImageModel3 == null ? 0 : iImageModel3.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJI;
        return ((iHashCode6 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.LJII;
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EndingPageCardInfo(background=");
        sb.append(this.LIZ);
        sb.append(", cardCover=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", buttonImg=");
        sb.append(this.LIZLLL);
        sb.append(", buttonText=");
        sb.append(this.LJ);
        sb.append(", url=");
        sb.append(this.LJFF);
        sb.append(", jumpType=");
        sb.append(this.LJI);
        sb.append(", cardType=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public EndingPageCardInfo() {
        this(null, null, "", null, "", null, null, 0);
    }

    public EndingPageCardInfo(IImageModel iImageModel, IImageModel iImageModel2, String str, IImageModel iImageModel3, String str2, String str3, String str4, int i) {
        this.LIZ = iImageModel;
        this.LIZIZ = iImageModel2;
        this.LIZJ = str;
        this.LIZLLL = iImageModel3;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = str4;
        this.LJII = i;
    }
}
