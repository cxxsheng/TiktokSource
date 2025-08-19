package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0zvH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C1918800zvH {

    @SerializedName("profile_more_close_friend_title_add")
    public String LIZ;

    @SerializedName("profile_more_close_friend_title_remove")
    public String LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1918800zvH)) {
            return false;
        }
        C1918800zvH c1918800zvH = (C1918800zvH) obj;
        return Intrinsics.areEqual(this.LIZ, c1918800zvH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1918800zvH.LIZIZ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ProfileMoreCloseFriendConfig(profileMoreCloseFriendTitleAdd=");
        sb.append(this.LIZ);
        sb.append(", profileMoreCloseFriendTitleRemove=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public C1918800zvH(String str, String str2) {
        this.LIZ = str;
        this.LIZIZ = str2;
    }
}
