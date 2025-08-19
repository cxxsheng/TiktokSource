package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.coremedia.iso.boxes.UserBox;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vFG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1738990vFG {

    @SerializedName("process_id")
    public final Integer LIZ;

    @SerializedName(UserBox.TYPE)
    public final String LIZIZ;

    @SerializedName("file_type")
    public final String LIZJ;

    @SerializedName("real_message_type")
    public final Integer LIZLLL;

    @SerializedName("is_live_photo")
    public final Boolean LJ;

    @SerializedName(Scene.SCENE_SERVICE)
    public final String LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1738990vFG)) {
            return false;
        }
        C1738990vFG c1738990vFG = (C1738990vFG) obj;
        return Intrinsics.areEqual(this.LIZ, c1738990vFG.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1738990vFG.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1738990vFG.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1738990vFG.LIZLLL) && Intrinsics.areEqual(this.LJ, c1738990vFG.LJ) && Intrinsics.areEqual(this.LJFF, c1738990vFG.LJFF);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.LJFF;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TaskMobInfo(processId=");
        sb.append(this.LIZ);
        sb.append(", uuid=");
        sb.append(this.LIZIZ);
        sb.append(", fileType=");
        sb.append(this.LIZJ);
        sb.append(", realMessageType=");
        sb.append(this.LIZLLL);
        sb.append(", isLivePhoto=");
        sb.append(this.LJ);
        sb.append(", scene=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final Integer LIZIZ() {
        return this.LIZ;
    }

    public final Integer LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LJFF;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public final Boolean LJFF() {
        return this.LJ;
    }

    public C1738990vFG(Integer num, String str, String str2, Integer num2, Boolean bool, String str3) {
        this.LIZ = num;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = num2;
        this.LJ = bool;
        this.LJFF = str3;
    }
}
