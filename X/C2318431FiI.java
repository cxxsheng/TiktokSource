package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FiI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318431FiI {

    @SerializedName(Constants.APP_ID)
    public final int LIZ;

    @SerializedName("region_key")
    public final String LIZIZ;

    @SerializedName("panel_id")
    public final long LIZJ;

    @SerializedName("panel_key")
    public final String LIZLLL;

    @SerializedName("name")
    public final String LJ;

    @SerializedName("icon_uri")
    public final String LJFF;

    @SerializedName("categories")
    public final List<Object> LJI;

    @SerializedName("default_data")
    public final C20467814wD LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2318431FiI)) {
            return false;
        }
        C2318431FiI c2318431FiI = (C2318431FiI) obj;
        return this.LIZ == c2318431FiI.LIZ && Intrinsics.areEqual(this.LIZIZ, c2318431FiI.LIZIZ) && this.LIZJ == c2318431FiI.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2318431FiI.LIZLLL) && Intrinsics.areEqual(this.LJ, c2318431FiI.LJ) && Intrinsics.areEqual(this.LJFF, c2318431FiI.LJFF) && Intrinsics.areEqual(this.LJI, c2318431FiI.LJI) && Intrinsics.areEqual(this.LJII, c2318431FiI.LJII);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = str == null ? 0 : str.hashCode();
        long j = this.LIZJ;
        int i2 = (((i + iHashCode) * 31) + ((int) (j ^ (j >>> 32)))) * 31;
        String str2 = this.LIZLLL;
        int iHashCode2 = (i2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJFF;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        List<Object> list = this.LJI;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        C20467814wD c20467814wD = this.LJII;
        return iHashCode5 + (c20467814wD != null ? c20467814wD.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PanelData(appId=");
        sb.append(this.LIZ);
        sb.append(", regionKey=");
        sb.append(this.LIZIZ);
        sb.append(", panelId=");
        sb.append(this.LIZJ);
        sb.append(", panelKey=");
        sb.append(this.LIZLLL);
        sb.append(", name=");
        sb.append(this.LJ);
        sb.append(", iconUri=");
        sb.append(this.LJFF);
        sb.append(", categories=");
        sb.append(this.LJI);
        sb.append(", defaultData=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C2318431FiI() {
        this(0, "", 0L, "", "", "", null, null);
    }

    public C2318431FiI(int i, String str, long j, String str2, String str3, String str4, List<Object> list, C20467814wD c20467814wD) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = str4;
        this.LJI = list;
        this.LJII = c20467814wD;
    }
}
