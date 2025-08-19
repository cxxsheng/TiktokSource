package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class OrderSongTurnOnConfig {

    @SerializedName("gift_id_list_str")
    public String LIZ;

    @SerializedName("order_sing_auto_enlarge")
    public Boolean LIZIZ;

    @SerializedName("auto_play_mv")
    public Boolean LIZJ;

    @SerializedName("audition_gift_id_list_str")
    public String LIZLLL;

    @SerializedName("show_gift_info")
    public Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof OrderSongTurnOnConfig)) {
            return false;
        }
        OrderSongTurnOnConfig orderSongTurnOnConfig = (OrderSongTurnOnConfig) obj;
        return Intrinsics.areEqual(this.LIZ, orderSongTurnOnConfig.LIZ) && Intrinsics.areEqual(this.LIZIZ, orderSongTurnOnConfig.LIZIZ) && Intrinsics.areEqual(this.LIZJ, orderSongTurnOnConfig.LIZJ) && Intrinsics.areEqual(this.LIZLLL, orderSongTurnOnConfig.LIZLLL) && Intrinsics.areEqual(this.LJ, orderSongTurnOnConfig.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool3 = this.LJ;
        return iHashCode4 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("OrderSongTurnOnConfig(giftIdListStr=");
        sb.append(this.LIZ);
        sb.append(", orderSingAutoEnlarge=");
        sb.append(this.LIZIZ);
        sb.append(", autoPlayMv=");
        sb.append(this.LIZJ);
        sb.append(", auditionGiftIdListStr=");
        sb.append(this.LIZLLL);
        sb.append(", showGiftInfo=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getAuditionGiftIdListStr() {
        return this.LIZLLL;
    }

    public final Boolean getAutoPlayMv() {
        return this.LIZJ;
    }

    public final String getGiftIdListStr() {
        return this.LIZ;
    }

    public final Boolean getOrderSingAutoEnlarge() {
        return this.LIZIZ;
    }

    public final Boolean getShowGiftInfo() {
        return this.LJ;
    }

    public OrderSongTurnOnConfig() {
        this("", Boolean.FALSE, Boolean.FALSE, "", Boolean.FALSE);
    }

    public final void setAuditionGiftIdListStr(String str) {
        this.LIZLLL = str;
    }

    public final void setAutoPlayMv(Boolean bool) {
        this.LIZJ = bool;
    }

    public final void setGiftIdListStr(String str) {
        this.LIZ = str;
    }

    public final void setOrderSingAutoEnlarge(Boolean bool) {
        this.LIZIZ = bool;
    }

    public final void setShowGiftInfo(Boolean bool) {
        this.LJ = bool;
    }

    public OrderSongTurnOnConfig(String str, Boolean bool, Boolean bool2, String str2, Boolean bool3) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = bool2;
        this.LIZLLL = str2;
        this.LJ = bool3;
    }
}
