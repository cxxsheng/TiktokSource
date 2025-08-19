package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0foY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145830foY {

    @SerializedName("avatar_desc")
    public final String LIZ;

    @SerializedName("config")
    public final Map<String, C404790FnG> LIZIZ;

    @SerializedName("finish_button")
    public final String LIZJ;

    @SerializedName("name_desc")
    public final String LIZLLL;

    @SerializedName("type")
    public final String LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1145830foY)) {
            return false;
        }
        C1145830foY c1145830foY = (C1145830foY) obj;
        return Intrinsics.areEqual(this.LIZ, c1145830foY.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1145830foY.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1145830foY.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1145830foY.LIZLLL) && Intrinsics.areEqual(this.LJ, c1145830foY.LJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Map<String, C404790FnG> map = this.LIZIZ;
        int iHashCode2 = (iHashCode + (map == null ? 0 : map.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LJ;
        return iHashCode4 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditAvatarNameData(avatarDesc=");
        sb.append(this.LIZ);
        sb.append(", config=");
        sb.append(this.LIZIZ);
        sb.append(", finishButton=");
        sb.append(this.LIZJ);
        sb.append(", nameDesc=");
        sb.append(this.LIZLLL);
        sb.append(", type=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final Map<String, C404790FnG> LIZIZ() {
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

    public C1145830foY(String str, Map<String, C404790FnG> map, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = str4;
    }
}
