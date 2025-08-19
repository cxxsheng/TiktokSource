package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0s6w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1618510s6w {

    @SerializedName("group_purchase_card_info")
    public final String LIZ;

    @SerializedName("group_purchase_extra")
    public final String LIZIZ;

    @SerializedName("event_from")
    public final String LIZJ;

    @SerializedName("life_extra_info_map")
    public final Map<String, String> LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1618510s6w)) {
            return false;
        }
        C1618510s6w c1618510s6w = (C1618510s6w) obj;
        return Intrinsics.areEqual(this.LIZ, c1618510s6w.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1618510s6w.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1618510s6w.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1618510s6w.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Map<String, String> map = this.LIZLLL;
        return iHashCode3 + (map != null ? map.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPurchaseCardParams(groupPurchaseCardInfo=");
        sb.append(this.LIZ);
        sb.append(", groupPurchaseExtra=");
        sb.append(this.LIZIZ);
        sb.append(", eventFrom=");
        sb.append(this.LIZJ);
        sb.append(", lifeExtraInfoMap=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final Map<String, String> LIZLLL() {
        return this.LIZLLL;
    }

    public C1618510s6w() {
        this(null, null, null, null);
    }

    public C1618510s6w(String str, String str2, String str3, Map<String, String> map) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = map;
    }
}
