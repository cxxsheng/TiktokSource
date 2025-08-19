package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FiH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2318421FiH {

    @SerializedName(Constants.APP_ID)
    public final int LIZ;

    @SerializedName("region_key")
    public final String LIZIZ;

    @SerializedName("category_id")
    public final long LIZJ;

    @SerializedName("name")
    public final String LIZLLL;

    @SerializedName("icon_uri")
    public final String LJ;

    @SerializedName("data_infos")
    public final C20467814wD LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2318421FiH)) {
            return false;
        }
        C2318421FiH c2318421FiH = (C2318421FiH) obj;
        return this.LIZ == c2318421FiH.LIZ && Intrinsics.areEqual(this.LIZIZ, c2318421FiH.LIZIZ) && this.LIZJ == c2318421FiH.LIZJ && Intrinsics.areEqual(this.LIZLLL, c2318421FiH.LIZLLL) && Intrinsics.areEqual(this.LJ, c2318421FiH.LJ) && Intrinsics.areEqual(this.LJFF, c2318421FiH.LJFF);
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
        C20467814wD c20467814wD = this.LJFF;
        return iHashCode3 + (c20467814wD != null ? c20467814wD.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CategoryData(appId=");
        sb.append(this.LIZ);
        sb.append(", regionKey=");
        sb.append(this.LIZIZ);
        sb.append(", categoryId=");
        sb.append(this.LIZJ);
        sb.append(", name=");
        sb.append(this.LIZLLL);
        sb.append(", iconUri=");
        sb.append(this.LJ);
        sb.append(", dataInfos=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C20467814wD LIZ() {
        return this.LJFF;
    }

    public C2318421FiH() {
        this(0, "", 0L, "", "", null);
    }

    public C2318421FiH(int i, String str, long j, String str2, String str3, C20467814wD c20467814wD) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = j;
        this.LIZLLL = str2;
        this.LJ = str3;
        this.LJFF = c20467814wD;
    }
}
