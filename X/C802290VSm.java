package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VSm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802290VSm {

    @SerializedName("game_id")
    public final String LIZ;

    @SerializedName("game_name")
    public final String LIZIZ;

    @SerializedName("game_user_id")
    public final String LIZJ;

    @SerializedName("role_id")
    public final String LIZLLL;

    @SerializedName("role_name")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C802290VSm)) {
            return false;
        }
        C802290VSm c802290VSm = (C802290VSm) obj;
        return Intrinsics.areEqual(this.LIZ, c802290VSm.LIZ) && Intrinsics.areEqual(this.LIZIZ, c802290VSm.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c802290VSm.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c802290VSm.LIZLLL) && Intrinsics.areEqual(this.LJ, c802290VSm.LJ);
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
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ThirdGameAccountRelation(gameID=");
        sb.append(this.LIZ);
        sb.append(", gameName=");
        sb.append(this.LIZIZ);
        sb.append(", gameUserID=");
        sb.append(this.LIZJ);
        sb.append(", roleID=");
        sb.append(this.LIZLLL);
        sb.append(", roleName=");
        sb.append(this.LJ);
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
        return this.LJ;
    }

    public C802290VSm() {
        this(null, null, null, null, null);
    }

    public final Map<String, String> LIZLLL() {
        HashMap map = new HashMap();
        String str = this.LIZ;
        if (str != null) {
            map.put("game_id", str);
        }
        String str2 = this.LIZIZ;
        if (str2 != null) {
            map.put("game_name", str2);
        }
        String str3 = this.LIZJ;
        if (str3 != null) {
            map.put("game_user_id", str3);
        }
        String str4 = this.LIZLLL;
        if (str4 != null) {
            map.put("role_id", str4);
        }
        String str5 = this.LIZLLL;
        if (str5 != null) {
            map.put("role_name", str5);
        }
        return map;
    }

    public C802290VSm(String str, String str2, String str3, String str4, String str5) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
        this.LJ = str5;
    }
}
