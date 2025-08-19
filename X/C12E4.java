package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12E4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12E4 {

    @SerializedName("room_id")
    public final String LIZ;

    @SerializedName("user_id")
    public final String LIZIZ;

    @SerializedName("token")
    public final String LIZJ;

    @SerializedName("server_uid")
    public final String LIZLLL;

    @SerializedName("role_asset_id")
    public final String LJ;

    @SerializedName("scene_asset_id")
    public final String LJFF;

    @SerializedName("action_id")
    public final String LJI;

    @SerializedName("resolution")
    public final String LJII;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C12E4)) {
            return false;
        }
        C12E4 c12e4 = (C12E4) obj;
        return Intrinsics.areEqual(this.LIZ, c12e4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c12e4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c12e4.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c12e4.LIZLLL) && Intrinsics.areEqual(this.LJ, c12e4.LJ) && Intrinsics.areEqual(this.LJFF, c12e4.LJFF) && Intrinsics.areEqual(this.LJI, c12e4.LJI) && Intrinsics.areEqual(this.LJII, c12e4.LJII);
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
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.LJI;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.LJII;
        return iHashCode7 + (str8 != null ? str8.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("CloudGameMsgPrepareRoomInfo(roomId=");
        sb.append(this.LIZ);
        sb.append(", userId=");
        sb.append(this.LIZIZ);
        sb.append(", token=");
        sb.append(this.LIZJ);
        sb.append(", serverUid=");
        sb.append(this.LIZLLL);
        sb.append(", roleAssetId=");
        sb.append(this.LJ);
        sb.append(", sceneAssetId=");
        sb.append(this.LJFF);
        sb.append(", actionId=");
        sb.append(this.LJI);
        sb.append(", resolution=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C12E4() {
        this(null, null, null, null, null, null, null, null);
    }

    public C12E4(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
        this.LJFF = str6;
        this.LJI = str7;
        this.LJII = str8;
    }
}
