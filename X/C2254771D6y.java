package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1D6y, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2254771D6y {

    @SerializedName("enable_share_btn")
    public final boolean LIZ;

    @SerializedName("show_nickname")
    public final boolean LIZIZ;

    @SerializedName("unfollow_bottom_btn_config")
    public final C2031707qq LIZJ;

    @SerializedName("followed_bottom_btn_config")
    public final C2031707qq LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2254771D6y)) {
            return false;
        }
        C2254771D6y c2254771D6y = (C2254771D6y) obj;
        return this.LIZ == c2254771D6y.LIZ && this.LIZIZ == c2254771D6y.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2254771D6y.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2254771D6y.LIZLLL);
    }

    public final int hashCode() {
        int i = (((this.LIZ ? 1231 : 1237) * 31) + (this.LIZIZ ? 1231 : 1237)) * 31;
        C2031707qq c2031707qq = this.LIZJ;
        int iHashCode = (i + (c2031707qq == null ? 0 : c2031707qq.hashCode())) * 31;
        C2031707qq c2031707qq2 = this.LIZLLL;
        return iHashCode + (c2031707qq2 != null ? c2031707qq2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileAvatarFollowConfig(enableShareBtn=");
        sb.append(this.LIZ);
        sb.append(", usernameDisplay=");
        sb.append(this.LIZIZ);
        sb.append(", unfollowBottomBtnConfig=");
        sb.append(this.LIZJ);
        sb.append(", followedBottomBtnConfig=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final C2031707qq LIZIZ() {
        return this.LIZLLL;
    }

    public final C2031707qq LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public C2254771D6y() {
        this(false, false, null, null);
    }

    public C2254771D6y(boolean z, boolean z2, C2031707qq c2031707qq, C2031707qq c2031707qq2) {
        this.LIZ = z;
        this.LIZIZ = z2;
        this.LIZJ = c2031707qq;
        this.LIZLLL = c2031707qq2;
    }
}
