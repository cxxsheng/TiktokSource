package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.discover.hotspot_ai.HotSpotDynamicTab;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b5s, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C964370b5s {

    @SerializedName("tabs")
    public final List<HotSpotDynamicTab> LIZ;

    @SerializedName("has_background_card")
    public final boolean LIZIZ;

    @SerializedName("special_background_type")
    public final int LIZJ;

    @SerializedName("tab_background_config")
    public final C964360b5r LIZLLL;

    @SerializedName("enable_card_pulling_through")
    public final Boolean LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C964370b5s)) {
            return false;
        }
        C964370b5s c964370b5s = (C964370b5s) obj;
        return Intrinsics.areEqual(this.LIZ, c964370b5s.LIZ) && this.LIZIZ == c964370b5s.LIZIZ && this.LIZJ == c964370b5s.LIZJ && Intrinsics.areEqual(this.LIZLLL, c964370b5s.LIZLLL) && Intrinsics.areEqual(this.LJ, c964370b5s.LJ);
    }

    public final int hashCode() {
        List<HotSpotDynamicTab> list = this.LIZ;
        int iHashCode = (((((list == null ? 0 : list.hashCode()) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31) + this.LIZJ) * 31;
        C964360b5r c964360b5r = this.LIZLLL;
        int iHashCode2 = (iHashCode + (c964360b5r == null ? 0 : c964360b5r.hashCode())) * 31;
        Boolean bool = this.LJ;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DisplayData(tabs=");
        sb.append(this.LIZ);
        sb.append(", hasBackgroundCard=");
        sb.append(this.LIZIZ);
        sb.append(", specialBackgroundType=");
        sb.append(this.LIZJ);
        sb.append(", backgroundConfig=");
        sb.append(this.LIZLLL);
        sb.append(", enablePullingThrough=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C964360b5r LIZ() {
        return this.LIZLLL;
    }

    public final Boolean LIZIZ() {
        return this.LJ;
    }

    public final List<HotSpotDynamicTab> LIZJ() {
        return this.LIZ;
    }

    public C964370b5s() {
        this(null, false, 0, null, null);
    }

    public C964370b5s(List<HotSpotDynamicTab> list, boolean z, int i, C964360b5r c964360b5r, Boolean bool) {
        this.LIZ = list;
        this.LIZIZ = z;
        this.LIZJ = i;
        this.LIZLLL = c964360b5r;
        this.LJ = bool;
    }
}
