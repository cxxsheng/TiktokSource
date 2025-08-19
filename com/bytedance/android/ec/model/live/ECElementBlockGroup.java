package com.bytedance.android.ec.model.live;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECElementBlockGroup {

    @SerializedName("background_color")
    public final String LIZ;

    @SerializedName("corner_radius")
    public final int LIZIZ;

    @SerializedName("height")
    public final int LIZJ;

    @SerializedName(MiPushMessage.KEY_CONTENT)
    public final List<ECCustomizedElement> LIZLLL;

    @SerializedName("jump")
    public final ECJump LJ;

    @SerializedName("show_track_info")
    public TrackInfo LJFF;

    @SerializedName("click_track_info")
    public TrackInfo LJI;

    @SerializedName("background_image")
    public ECUrlModel LJII;

    @SerializedName("btm")
    public String LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECElementBlockGroup)) {
            return false;
        }
        ECElementBlockGroup eCElementBlockGroup = (ECElementBlockGroup) obj;
        return Intrinsics.areEqual(this.LIZ, eCElementBlockGroup.LIZ) && this.LIZIZ == eCElementBlockGroup.LIZIZ && this.LIZJ == eCElementBlockGroup.LIZJ && Intrinsics.areEqual(this.LIZLLL, eCElementBlockGroup.LIZLLL) && Intrinsics.areEqual(this.LJ, eCElementBlockGroup.LJ) && Intrinsics.areEqual(this.LJFF, eCElementBlockGroup.LJFF) && Intrinsics.areEqual(this.LJI, eCElementBlockGroup.LJI) && Intrinsics.areEqual(this.LJII, eCElementBlockGroup.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, eCElementBlockGroup.LJIIIIZZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31) + this.LIZJ) * 31;
        List<ECCustomizedElement> list = this.LIZLLL;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        ECJump eCJump = this.LJ;
        int iHashCode3 = (iHashCode2 + (eCJump == null ? 0 : eCJump.hashCode())) * 31;
        TrackInfo trackInfo = this.LJFF;
        int iHashCode4 = (iHashCode3 + (trackInfo == null ? 0 : trackInfo.hashCode())) * 31;
        TrackInfo trackInfo2 = this.LJI;
        int iHashCode5 = (iHashCode4 + (trackInfo2 == null ? 0 : trackInfo2.hashCode())) * 31;
        ECUrlModel eCUrlModel = this.LJII;
        int iHashCode6 = (iHashCode5 + (eCUrlModel == null ? 0 : eCUrlModel.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode6 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECElementBlockGroup(backgroundColor=");
        sb.append(this.LIZ);
        sb.append(", radius=");
        sb.append(this.LIZIZ);
        sb.append(", height=");
        sb.append(this.LIZJ);
        sb.append(", content=");
        sb.append(this.LIZLLL);
        sb.append(", jump=");
        sb.append(this.LJ);
        sb.append(", showTrackInfo=");
        sb.append(this.LJFF);
        sb.append(", clickTrackInfo=");
        sb.append(this.LJI);
        sb.append(", backgroundImage=");
        sb.append(this.LJII);
        sb.append(", btm=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBackgroundColor() {
        return this.LIZ;
    }

    public final ECUrlModel getBackgroundImage() {
        return this.LJII;
    }

    public final String getBtm() {
        return this.LJIIIIZZ;
    }

    public final TrackInfo getClickTrackInfo() {
        return this.LJI;
    }

    public final List<ECCustomizedElement> getContent() {
        return this.LIZLLL;
    }

    public final int getHeight() {
        return this.LIZJ;
    }

    public final ECJump getJump() {
        return this.LJ;
    }

    public final int getRadius() {
        return this.LIZIZ;
    }

    public final TrackInfo getShowTrackInfo() {
        return this.LJFF;
    }

    public ECElementBlockGroup() {
        this(null, 0, -1, null, null, null, null, null, null);
    }

    public ECElementBlockGroup(String str, int i, int i2, List<ECCustomizedElement> list, ECJump eCJump, TrackInfo trackInfo, TrackInfo trackInfo2, ECUrlModel eCUrlModel, String str2) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = list;
        this.LJ = eCJump;
        this.LJFF = trackInfo;
        this.LJI = trackInfo2;
        this.LJII = eCUrlModel;
        this.LJIIIIZZ = str2;
    }
}
