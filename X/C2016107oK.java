package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07oK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2016107oK {

    @SerializedName("key")
    public final String LIZ;

    @SerializedName("rule_list")
    public final List<String> LIZIZ;

    @SerializedName("compensate_scene_list")
    public final List<String> LIZJ;

    @SerializedName("compensate_times_per_day")
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2016107oK)) {
            return false;
        }
        C2016107oK c2016107oK = (C2016107oK) obj;
        return Intrinsics.areEqual(this.LIZ, c2016107oK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2016107oK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2016107oK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2016107oK.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.LIZLLL;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PopupConfig(key=");
        sb.append(this.LIZ);
        sb.append(", ruleList=");
        sb.append(this.LIZIZ);
        sb.append(", compensateSceneList=");
        sb.append(this.LIZJ);
        sb.append(", compensateTimesPerDay=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final List<String> LIZLLL() {
        return this.LIZIZ;
    }

    public C2016107oK() {
        this(null, null, null, null);
    }

    public C2016107oK(String str, List<String> list, List<String> list2, Integer num) {
        this.LIZ = str;
        this.LIZIZ = list;
        this.LIZJ = list2;
        this.LIZLLL = num;
    }
}
