package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NG3, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0NG3 {

    @SerializedName("live_cover_url")
    public final String LIZ;

    @SerializedName("live_title")
    public final String LIZIZ;

    @SerializedName("live_desc")
    public final String LIZJ;

    @SerializedName("live_room_schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0NG3)) {
            return false;
        }
        C0NG3 c0ng3 = (C0NG3) obj;
        return Intrinsics.areEqual(this.LIZ, c0ng3.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0ng3.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0ng3.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c0ng3.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LiveModule(liveCoverUrl=");
        sb.append(this.LIZ);
        sb.append(", liveTitle=");
        sb.append(this.LIZIZ);
        sb.append(", liveDesc=");
        sb.append(this.LIZJ);
        sb.append(", liveRoomSchema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C0NG3() {
        this(null, null, null, null);
    }

    public C0NG3(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
