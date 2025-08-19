package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C808270VgU {

    @SerializedName("nickname")
    public final String LIZ;

    @SerializedName("user_id")
    public final String LIZIZ;

    @SerializedName("follower_count")
    public final int LIZJ;

    @SerializedName("following_count")
    public final int LIZLLL;

    @SerializedName("avatar")
    public final C01YJ LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C808270VgU)) {
            return false;
        }
        C808270VgU c808270VgU = (C808270VgU) obj;
        return Intrinsics.areEqual(this.LIZ, c808270VgU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c808270VgU.LIZIZ) && this.LIZJ == c808270VgU.LIZJ && this.LIZLLL == c808270VgU.LIZLLL && Intrinsics.areEqual(this.LJ, c808270VgU.LJ);
    }

    public final int hashCode() {
        int iHashCode = ((((((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ) * 31) + this.LIZLLL) * 31;
        C01YJ c01yj = this.LJ;
        return iHashCode + (c01yj == null ? 0 : c01yj.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VcdUserStruct(nickname=");
        sb.append(this.LIZ);
        sb.append(", uid=");
        sb.append(this.LIZIZ);
        sb.append(", followerCount=");
        sb.append(this.LIZJ);
        sb.append(", followingCount=");
        sb.append(this.LIZLLL);
        sb.append(", avatarUrl=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C01YJ LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZJ;
    }

    public final int LIZJ() {
        return this.LIZLLL;
    }

    public final String LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C808270VgU() {
        this("", "", 0, 0, null);
    }

    public C808270VgU(String nickname, String uid, int i, int i2, C01YJ c01yj) {
        Intrinsics.checkNotNullParameter(nickname, "nickname");
        Intrinsics.checkNotNullParameter(uid, "uid");
        this.LIZ = nickname;
        this.LIZIZ = uid;
        this.LIZJ = i;
        this.LIZLLL = i2;
        this.LJ = c01yj;
    }
}
