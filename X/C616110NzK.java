package X;

import com.bytedance.android.ec.model.ECUrlModel;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NzK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C616110NzK {

    @SerializedName("appoint_icon")
    public final ECUrlModel LIZ;

    @SerializedName("appoint_text")
    public final String LIZIZ;

    @SerializedName("appointed_text")
    public final String LIZJ;

    @SerializedName("is_appointed")
    public final Boolean LIZLLL;

    @SerializedName("start_time")
    public final long LJ;

    @SerializedName("start_date")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C616110NzK)) {
            return false;
        }
        C616110NzK c616110NzK = (C616110NzK) obj;
        return Intrinsics.areEqual(this.LIZ, c616110NzK.LIZ) && Intrinsics.areEqual(this.LIZIZ, c616110NzK.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c616110NzK.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c616110NzK.LIZLLL) && this.LJ == c616110NzK.LJ && Intrinsics.areEqual(this.LJFF, c616110NzK.LJFF);
    }

    public final int hashCode() {
        ECUrlModel eCUrlModel = this.LIZ;
        int iHashCode = (eCUrlModel == null ? 0 : eCUrlModel.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZLLL;
        int iHashCode4 = bool == null ? 0 : bool.hashCode();
        long j = this.LJ;
        int i = (((iHashCode3 + iHashCode4) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str3 = this.LJFF;
        return i + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TimingSaleInfo(appointIcon=");
        sb.append(this.LIZ);
        sb.append(", appointText=");
        sb.append(this.LIZIZ);
        sb.append(", appointedText=");
        sb.append(this.LIZJ);
        sb.append(", isAppointed=");
        sb.append(this.LIZLLL);
        sb.append(", startTime=");
        sb.append(this.LJ);
        sb.append(", startDate=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final long LIZ() {
        return this.LJ;
    }

    public C616110NzK() {
        this(null, null, null, null, 0L, null);
    }

    public C616110NzK(ECUrlModel eCUrlModel, String str, String str2, Boolean bool, long j, String str3) {
        this.LIZ = eCUrlModel;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = bool;
        this.LJ = j;
        this.LJFF = str3;
    }
}
