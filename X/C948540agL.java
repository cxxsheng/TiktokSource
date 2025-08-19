package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948540agL {

    @SerializedName("user_profile")
    public final C948530agK LIZ;

    @SerializedName("user_data")
    public final User LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C948540agL)) {
            return false;
        }
        C948540agL c948540agL = (C948540agL) obj;
        return Intrinsics.areEqual(this.LIZ, c948540agL.LIZ) && Intrinsics.areEqual(this.LIZIZ, c948540agL.LIZIZ);
    }

    public final int hashCode() {
        C948530agK c948530agK = this.LIZ;
        int iHashCode = (c948530agK == null ? 0 : c948530agK.hashCode()) * 31;
        User user = this.LIZIZ;
        return iHashCode + (user != null ? user.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("MomentUserProfileData(userProfile=");
        sb.append(this.LIZ);
        sb.append(", userData=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C948530agK LIZ() {
        return this.LIZ;
    }

    public C948540agL() {
        this(null, null);
    }

    public C948540agL(C948530agK c948530agK, User user) {
        this.LIZ = c948530agK;
        this.LIZIZ = user;
    }
}
