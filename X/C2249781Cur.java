package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cur, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2249781Cur {

    @SerializedName("cover_url")
    public final String LIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZIZ;

    @SerializedName("origin_url")
    public final String LIZJ;

    @SerializedName("hash")
    public final String LIZLLL;

    @SerializedName(MiPushMessage.KEY_EXTRA)
    public final C968960bDH LJ;

    @SerializedName("display_text")
    public final String LJFF;

    @SerializedName("flags")
    public final Integer LJI;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2249781Cur)) {
            return false;
        }
        C2249781Cur c2249781Cur = (C2249781Cur) obj;
        return Intrinsics.areEqual(this.LIZ, c2249781Cur.LIZ) && Intrinsics.areEqual(this.LIZIZ, c2249781Cur.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2249781Cur.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2249781Cur.LIZLLL) && Intrinsics.areEqual(this.LJ, c2249781Cur.LJ) && Intrinsics.areEqual(this.LJFF, c2249781Cur.LJFF) && Intrinsics.areEqual(this.LJI, c2249781Cur.LJI);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        C968960bDH c968960bDH = this.LJ;
        int iHashCode5 = (iHashCode4 + (c968960bDH == null ? 0 : c968960bDH.hashCode())) * 31;
        String str5 = this.LJFF;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Integer num = this.LJI;
        return iHashCode6 + (num != null ? num.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UrlCard(coverUrl=");
        sb.append(this.LIZ);
        sb.append(", title=");
        sb.append(this.LIZIZ);
        sb.append(", originUrl=");
        sb.append(this.LIZJ);
        sb.append(", hash=");
        sb.append(this.LIZLLL);
        sb.append(", extra=");
        sb.append(this.LJ);
        sb.append(", displayText=");
        sb.append(this.LJFF);
        sb.append(", flags=");
        sb.append(this.LJI);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LJFF;
    }

    public final C968960bDH LIZJ() {
        return this.LJ;
    }

    public final Integer LIZLLL() {
        return this.LJI;
    }

    public final String LJ() {
        return this.LIZLLL;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public final String LJI() {
        return this.LIZIZ;
    }

    public C2249781Cur() {
        this("", "", "", "", null, "", 0);
    }

    public C2249781Cur(String str, String str2, String str3, String str4, C968960bDH c968960bDH, String str5, Integer num) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = c968960bDH;
        this.LJFF = str5;
        this.LJI = num;
    }
}
