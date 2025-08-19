package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xgj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1832900xgj {

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZ;

    @SerializedName("required")
    public final Boolean LIZIZ;

    @SerializedName("line_num")
    public final Integer LIZJ;

    @SerializedName("placeholder")
    public final String LIZLLL;

    @SerializedName("limit")
    public final C964140b5V LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1832900xgj)) {
            return false;
        }
        C1832900xgj c1832900xgj = (C1832900xgj) obj;
        return Intrinsics.areEqual(this.LIZ, c1832900xgj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1832900xgj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1832900xgj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1832900xgj.LIZLLL) && Intrinsics.areEqual(this.LJ, c1832900xgj.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        C964140b5V c964140b5V = this.LJ;
        return iHashCode4 + (c964140b5V != null ? c964140b5V.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TextItemInfo(title=");
        sb.append(this.LIZ);
        sb.append(", required=");
        sb.append(this.LIZIZ);
        sb.append(", lineNum=");
        sb.append(this.LIZJ);
        sb.append(", placeholder=");
        sb.append(this.LIZLLL);
        sb.append(", limit=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C964140b5V LIZIZ() {
        return this.LJ;
    }

    public final Integer LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final Boolean LJ() {
        return this.LIZIZ;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public C1832900xgj() {
        this(null, null, null, null, null);
    }

    public static C1832900xgj LIZ(C1832900xgj c1832900xgj, Boolean bool) {
        return new C1832900xgj(c1832900xgj.LIZ, bool, c1832900xgj.LIZJ, c1832900xgj.LIZLLL, c1832900xgj.LJ);
    }

    public C1832900xgj(String str, Boolean bool, Integer num, String str2, C964140b5V c964140b5V) {
        this.LIZ = str;
        this.LIZIZ = bool;
        this.LIZJ = num;
        this.LIZLLL = str2;
        this.LJ = c964140b5V;
    }
}
