package com.bytedance.android.ec.model.share;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ttm.player.MediaPlayer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class ShareInfoRequestParam {
    public final Long LIZ;
    public final Long LIZIZ;
    public final String LIZJ;
    public final Long LIZLLL;
    public final Long LJ;
    public final Long LJFF;
    public final Long LJI;
    public final Long LJII;
    public final String LJIIIIZZ;

    public ShareInfoRequestParam() {
        this(null, null, null, null, null, null, null, null, null, MediaPlayer.MEDIA_PLAYER_OPTION_LICENSE_FILENAME, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ShareInfoRequestParam)) {
            return false;
        }
        ShareInfoRequestParam shareInfoRequestParam = (ShareInfoRequestParam) obj;
        return Intrinsics.areEqual(this.LIZ, shareInfoRequestParam.LIZ) && Intrinsics.areEqual(this.LIZIZ, shareInfoRequestParam.LIZIZ) && Intrinsics.areEqual(this.LIZJ, shareInfoRequestParam.LIZJ) && Intrinsics.areEqual(this.LIZLLL, shareInfoRequestParam.LIZLLL) && Intrinsics.areEqual(this.LJ, shareInfoRequestParam.LJ) && Intrinsics.areEqual(this.LJFF, shareInfoRequestParam.LJFF) && Intrinsics.areEqual(this.LJI, shareInfoRequestParam.LJI) && Intrinsics.areEqual(this.LJII, shareInfoRequestParam.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, shareInfoRequestParam.LJIIIIZZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        int iHashCode = (l == null ? 0 : l.hashCode()) * 31;
        Long l2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l2 == null ? 0 : l2.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        Long l3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (l3 == null ? 0 : l3.hashCode())) * 31;
        Long l4 = this.LJ;
        int iHashCode5 = (iHashCode4 + (l4 == null ? 0 : l4.hashCode())) * 31;
        Long l5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (l5 == null ? 0 : l5.hashCode())) * 31;
        Long l6 = this.LJI;
        int iHashCode7 = (iHashCode6 + (l6 == null ? 0 : l6.hashCode())) * 31;
        Long l7 = this.LJII;
        int iHashCode8 = (iHashCode7 + (l7 == null ? 0 : l7.hashCode())) * 31;
        String str2 = this.LJIIIIZZ;
        return iHashCode8 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareInfoRequestParam(orderId=");
        sb.append(this.LIZ);
        sb.append(", productId=");
        sb.append(this.LIZIZ);
        sb.append(", content=");
        sb.append(this.LIZJ);
        sb.append(", rankShop=");
        sb.append(this.LIZLLL);
        sb.append(", rankLogistic=");
        sb.append(this.LJ);
        sb.append(", rankGood=");
        sb.append(this.LJFF);
        sb.append(", price=");
        sb.append(this.LJI);
        sb.append(", sales=");
        sb.append(this.LJII);
        sb.append(", imageUrl=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getContent() {
        return this.LIZJ;
    }

    public final Long getOrderId() {
        return this.LIZ;
    }

    public final Long getProductId() {
        return this.LIZIZ;
    }

    public final Long getRankGood() {
        return this.LJFF;
    }

    public final Long getRankLogistic() {
        return this.LJ;
    }

    public final Long getRankShop() {
        return this.LIZLLL;
    }

    public ShareInfoRequestParam(Long l, Long l2, String str, Long l3, Long l4, Long l5, Long l6, Long l7, String str2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        l = (i & 1) != 0 ? null : l;
        l2 = (i & 2) != 0 ? null : l2;
        str = (i & 4) != 0 ? null : str;
        l3 = (i & 8) != 0 ? null : l3;
        l4 = (i & 16) != 0 ? null : l4;
        l5 = (i & 32) != 0 ? null : l5;
        l6 = (i & 64) != 0 ? null : l6;
        l7 = (i & 128) != 0 ? null : l7;
        str2 = (i & 256) != 0 ? null : str2;
        this.LIZ = l;
        this.LIZIZ = l2;
        this.LIZJ = str;
        this.LIZLLL = l3;
        this.LJ = l4;
        this.LJFF = l5;
        this.LJI = l6;
        this.LJII = l7;
        this.LJIIIIZZ = str2;
    }
}
