package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01Po, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C371301Po {

    @SerializedName("version")
    public final Integer LIZ;

    @SerializedName("hotspot_xtab_bubble_text")
    public final String LIZIZ;

    @SerializedName("hotspot_xtab_bubble_text_landing_hotspot")
    public final String LIZJ;

    @SerializedName("hotspot_channel_bubble_text")
    public final String LIZLLL;

    @SerializedName("two_bubble_duration")
    public final Long LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C371301Po)) {
            return false;
        }
        C371301Po c371301Po = (C371301Po) obj;
        return Intrinsics.areEqual(this.LIZ, c371301Po.LIZ) && Intrinsics.areEqual(this.LIZIZ, c371301Po.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c371301Po.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c371301Po.LIZLLL) && Intrinsics.areEqual(this.LJ, c371301Po.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l = this.LJ;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BubbleConfig(bubbleVersion=");
        sb.append(this.LIZ);
        sb.append(", xTabBubbleText=");
        sb.append(this.LIZIZ);
        sb.append(", xTabBubbleTextLanding=");
        sb.append(this.LIZJ);
        sb.append(", channelBubbleText=");
        sb.append(this.LIZLLL);
        sb.append(", twoBubbleDuration=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Integer LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public C371301Po() {
        this(null, null, null, null, null);
    }

    public C371301Po(Integer num, String str, String str2, String str3, Long l) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = l;
    }
}
