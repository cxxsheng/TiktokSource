package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OBS, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0OBS {

    @SerializedName("live_cover_url")
    public final String LIZ;

    @SerializedName("live_desc")
    public final String LIZIZ;

    @SerializedName("live_detail")
    public final String LIZJ;

    @SerializedName("live_room_schema")
    public final String LIZLLL;

    @SerializedName("live_title")
    public final String LJ;

    @SerializedName("user_cover_url")
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0OBS)) {
            return false;
        }
        C0OBS c0obs = (C0OBS) obj;
        return Intrinsics.areEqual(this.LIZ, c0obs.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0obs.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0obs.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0obs.LIZLLL) && Intrinsics.areEqual(this.LJ, c0obs.LJ) && Intrinsics.areEqual(this.LJFF, c0obs.LJFF);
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
        String str5 = this.LJ;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.LJFF;
        return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveCardSpecific(liveCoverUrl=");
        sb.append(this.LIZ);
        sb.append(", liveDesc=");
        sb.append(this.LIZIZ);
        sb.append(", liveDetail=");
        sb.append(this.LIZJ);
        sb.append(", liveRoomSchema=");
        sb.append(this.LIZLLL);
        sb.append(", liveTitle=");
        sb.append(this.LJ);
        sb.append(", userCoverUrl=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final String LJFF() {
        return this.LJFF;
    }

    public C0OBS() {
        this(null, null, null, null, null, null);
    }

    public C0OBS(String str, String str2, String str3, String str4, String str5, String str6) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
    }
}
