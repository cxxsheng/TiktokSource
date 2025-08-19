package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12Ev, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19765412Ev {

    @SerializedName("event_type")
    public Integer LIZ;

    @SerializedName("distribute_id")
    public String LIZIZ;

    @SerializedName("artifact_id")
    public Integer LIZJ;

    @SerializedName("device_id")
    public String LIZLLL;

    @SerializedName("ac")
    public String LJ;

    @SerializedName("package_type")
    public Integer LJFF;

    @SerializedName("tip_version_code")
    public Integer LJI;

    @SerializedName("tip_version_name")
    public String LJII;

    @SerializedName("call_type")
    public Integer LJIIIIZZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19765412Ev)) {
            return false;
        }
        C19765412Ev c19765412Ev = (C19765412Ev) obj;
        return Intrinsics.areEqual(this.LIZ, c19765412Ev.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19765412Ev.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19765412Ev.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19765412Ev.LIZLLL) && Intrinsics.areEqual(this.LJ, c19765412Ev.LJ) && Intrinsics.areEqual(this.LJFF, c19765412Ev.LJFF) && Intrinsics.areEqual(this.LJI, c19765412Ev.LJI) && Intrinsics.areEqual(this.LJII, c19765412Ev.LJII) && Intrinsics.areEqual(this.LJIIIIZZ, c19765412Ev.LJIIIIZZ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Integer num3 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.LJI;
        int iHashCode7 = (iHashCode6 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str4 = this.LJII;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Integer num5 = this.LJIIIIZZ;
        return iHashCode8 + (num5 != null ? num5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdateReportInfo(eventType=");
        sb.append(this.LIZ);
        sb.append(", distributeId=");
        sb.append(this.LIZIZ);
        sb.append(", artifactId=");
        sb.append(this.LIZJ);
        sb.append(", deviceId=");
        sb.append(this.LIZLLL);
        sb.append(", ac=");
        sb.append(this.LJ);
        sb.append(", packageType=");
        sb.append(this.LJFF);
        sb.append(", tipVersionCode=");
        sb.append(this.LJI);
        sb.append(", tipVersionName=");
        sb.append(this.LJII);
        sb.append(", callType=");
        sb.append(this.LJIIIIZZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19765412Ev() {
        this(null, null, null, null, null, null, null, null, null);
    }

    public final void LIZ(Integer num) {
        this.LIZ = num;
    }

    public C19765412Ev(Integer num, String str, Integer num2, String str2, String str3, Integer num3, Integer num4, String str4, Integer num5) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = num2;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = num3;
        this.LJI = num4;
        this.LJII = str4;
        this.LJIIIIZZ = num5;
    }
}
