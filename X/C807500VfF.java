package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VfF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C807500VfF {

    @SerializedName("show_red_point")
    public final boolean LIZ;

    @SerializedName("page_scene")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("main_text")
    public final String LIZLLL;

    @SerializedName("left_guiding_link")
    public final C807510VfG LJ;

    @SerializedName("right_guiding_link")
    public final C807510VfG LJFF;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C807500VfF)) {
            return false;
        }
        C807500VfF c807500VfF = (C807500VfF) obj;
        return this.LIZ == c807500VfF.LIZ && Intrinsics.areEqual(this.LIZIZ, c807500VfF.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c807500VfF.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c807500VfF.LIZLLL) && Intrinsics.areEqual(this.LJ, c807500VfF.LJ) && Intrinsics.areEqual(this.LJFF, c807500VfF.LJFF);
    }

    public final int hashCode() {
        int i = (this.LIZ ? 1231 : 1237) * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZLLL;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        C807510VfG c807510VfG = this.LJ;
        int iHashCode4 = (iHashCode3 + (c807510VfG == null ? 0 : c807510VfG.hashCode())) * 31;
        C807510VfG c807510VfG2 = this.LJFF;
        return iHashCode4 + (c807510VfG2 != null ? c807510VfG2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SceneConfig(showRedPoint=");
        sb.append(this.LIZ);
        sb.append(", pageScene=");
        sb.append(this.LIZIZ);
        sb.append(", title=");
        sb.append(this.LIZJ);
        sb.append(", mainTitle=");
        sb.append(this.LIZLLL);
        sb.append(", leftBtn=");
        sb.append(this.LJ);
        sb.append(", rightBtn=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C807510VfG LIZ() {
        return this.LJ;
    }

    public final String LIZIZ() {
        return this.LIZLLL;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final C807510VfG LIZLLL() {
        return this.LJFF;
    }

    public final boolean LJ() {
        return this.LIZ;
    }

    public final String LJFF() {
        return this.LIZJ;
    }

    public C807500VfF() {
        this(false, null, null, null, null, null);
    }

    public C807500VfF(boolean z, String str, String str2, String str3, C807510VfG c807510VfG, C807510VfG c807510VfG2) {
        this.LIZ = z;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = str3;
        this.LJ = c807510VfG;
        this.LJFF = c807510VfG2;
    }
}
