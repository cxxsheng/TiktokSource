package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.JsonElement;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UnJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C787020UnJ {

    @SerializedName("activity_id")
    public final String LIZ;

    @SerializedName("activity_type")
    public final String LIZIZ;

    @SerializedName("enable")
    public final Boolean LIZJ;

    @SerializedName("version")
    public final int LIZLLL;

    @SerializedName("start")
    public final long LJ;

    @SerializedName("end")
    public final long LJFF;

    @SerializedName("activity_schema")
    public final String LJI;

    @SerializedName("config")
    public final JsonElement LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C787020UnJ)) {
            return false;
        }
        C787020UnJ c787020UnJ = (C787020UnJ) obj;
        return Intrinsics.areEqual(this.LIZ, c787020UnJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c787020UnJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c787020UnJ.LIZJ) && this.LIZLLL == c787020UnJ.LIZLLL && this.LJ == c787020UnJ.LJ && this.LJFF == c787020UnJ.LJFF && Intrinsics.areEqual(this.LJI, c787020UnJ.LJI) && Intrinsics.areEqual(this.LJII, c787020UnJ.LJII);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Boolean bool = this.LIZJ;
        int iHashCode3 = (((iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31) + this.LIZLLL) * 31;
        long j = this.LJ;
        int i = (iHashCode3 + ((int) (j ^ (j >>> 32)))) * 31;
        long j2 = this.LJFF;
        int i2 = (i + ((int) (j2 ^ (j2 >>> 32)))) * 31;
        String str3 = this.LJI;
        int iHashCode4 = (i2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        JsonElement jsonElement = this.LJII;
        return iHashCode4 + (jsonElement != null ? jsonElement.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskConfig(activityId=");
        sb.append(this.LIZ);
        sb.append(", activityType=");
        sb.append(this.LIZIZ);
        sb.append(", enable=");
        sb.append(this.LIZJ);
        sb.append(", version=");
        sb.append(this.LIZLLL);
        sb.append(", start=");
        sb.append(this.LJ);
        sb.append(", end=");
        sb.append(this.LJFF);
        sb.append(", activitySchema=");
        sb.append(this.LJI);
        sb.append(", config=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZIZ;
    }

    public C787020UnJ() {
        this(null, null, Boolean.FALSE, 0, 0L, 0L, "", null);
    }

    public C787020UnJ(String str, String str2, Boolean bool, int i, long j, long j2, String str3, JsonElement jsonElement) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = bool;
        this.LIZLLL = i;
        this.LJ = j;
        this.LJFF = j2;
        this.LJI = str3;
        this.LJII = jsonElement;
    }
}
