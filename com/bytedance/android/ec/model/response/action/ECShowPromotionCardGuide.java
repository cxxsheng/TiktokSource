package com.bytedance.android.ec.model.response.action;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECShowPromotionCardGuide {

    @SerializedName("promotion_id")
    public final String LIZ;

    @SerializedName("biz_name")
    public final String LIZIZ;

    @SerializedName("url")
    public final String LIZJ;

    @SerializedName("showTime")
    public final long LIZLLL;

    @SerializedName("event_params")
    public final Map<String, String> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECShowPromotionCardGuide)) {
            return false;
        }
        ECShowPromotionCardGuide eCShowPromotionCardGuide = (ECShowPromotionCardGuide) obj;
        return Intrinsics.areEqual(this.LIZ, eCShowPromotionCardGuide.LIZ) && Intrinsics.areEqual(this.LIZIZ, eCShowPromotionCardGuide.LIZIZ) && Intrinsics.areEqual(this.LIZJ, eCShowPromotionCardGuide.LIZJ) && this.LIZLLL == eCShowPromotionCardGuide.LIZLLL && Intrinsics.areEqual(this.LJ, eCShowPromotionCardGuide.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = str3 == null ? 0 : str3.hashCode();
        long j = this.LIZLLL;
        int i = (((iHashCode2 + iHashCode3) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        Map<String, String> map = this.LJ;
        return i + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECShowPromotionCardGuide(promotionId=");
        sb.append(this.LIZ);
        sb.append(", bizName=");
        sb.append(this.LIZIZ);
        sb.append(", url=");
        sb.append(this.LIZJ);
        sb.append(", showTime=");
        sb.append(this.LIZLLL);
        sb.append(", eventParams=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String getBizName() {
        return this.LIZIZ;
    }

    public final Map<String, String> getEventParams() {
        return this.LJ;
    }

    public final String getPromotionId() {
        return this.LIZ;
    }

    public final long getShowTime() {
        return this.LIZLLL;
    }

    public final String getUrl() {
        return this.LIZJ;
    }

    public ECShowPromotionCardGuide() {
        this(null, null, null, PageSessionHandleDelay.DEFAULT, null);
    }

    public ECShowPromotionCardGuide(String str, String str2, String str3, long j, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = j;
        this.LJ = map;
    }
}
