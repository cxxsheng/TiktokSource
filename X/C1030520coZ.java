package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0coZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1030520coZ {

    @SerializedName("refresh")
    public List<C02M2> LIZ;

    @SerializedName("play_duration")
    public List<C1030530coa> LIZIZ;

    @SerializedName("trans_type")
    public List<String> LIZJ;

    @SerializedName("business_id")
    public String LIZLLL;

    @SerializedName("task_name")
    public String LJ;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public String LJFF;

    @SerializedName("offset")
    public Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1030520coZ)) {
            return false;
        }
        C1030520coZ c1030520coZ = (C1030520coZ) obj;
        return Intrinsics.areEqual(this.LIZ, c1030520coZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1030520coZ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1030520coZ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1030520coZ.LIZLLL) && Intrinsics.areEqual(this.LJ, c1030520coZ.LJ) && Intrinsics.areEqual(this.LJFF, c1030520coZ.LJFF) && Intrinsics.areEqual(this.LJI, c1030520coZ.LJI);
    }

    public final int hashCode() {
        List<C02M2> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<C1030530coa> list2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<String> list3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (list3 == null ? 0 : list3.hashCode())) * 31;
        String str = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num = this.LJI;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FeedCardPitayaParams(refresh=");
        sb.append(this.LIZ);
        sb.append(", playDuration=");
        sb.append(this.LIZIZ);
        sb.append(", transTypes=");
        sb.append(this.LIZJ);
        sb.append(", businessId=");
        sb.append(this.LIZLLL);
        sb.append(", packageName=");
        sb.append(this.LJ);
        sb.append(", extra=");
        sb.append(this.LJFF);
        sb.append(", offset=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final Integer LIZJ() {
        return this.LJI;
    }

    public final String LIZLLL() {
        return this.LJ;
    }

    public final List<C1030530coa> LJ() {
        return this.LIZIZ;
    }

    public final List<C02M2> LJFF() {
        return this.LIZ;
    }

    public final List<String> LJI() {
        return this.LIZJ;
    }

    public C1030520coZ() {
        this(null, null, null, null, null, null, null);
    }

    public C1030520coZ(List<C02M2> list, List<C1030530coa> list2, List<String> list3, String str, String str2, String str3, Integer num) {
        this.LIZ = list;
        this.LIZIZ = list2;
        this.LIZJ = list3;
        this.LIZLLL = str;
        this.LJ = str2;
        this.LJFF = str3;
        this.LJI = num;
    }
}
