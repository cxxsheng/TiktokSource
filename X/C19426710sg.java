package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10sg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19426710sg {

    @SerializedName("friend")
    public final C19426410sd LIZ;

    @SerializedName("close_friend")
    public final C19426410sd LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19426710sg)) {
            return false;
        }
        C19426710sg c19426710sg = (C19426710sg) obj;
        return Intrinsics.areEqual(this.LIZ, c19426710sg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19426710sg.LIZIZ);
    }

    public final int hashCode() {
        C19426410sd c19426410sd = this.LIZ;
        int iHashCode = (c19426410sd == null ? 0 : c19426410sd.hashCode()) * 31;
        C19426410sd c19426410sd2 = this.LIZIZ;
        return iHashCode + (c19426410sd2 != null ? c19426410sd2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RelationTagConfigs(friendConfig=");
        sb.append(this.LIZ);
        sb.append(", closeFriendsConfig=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C19426410sd LIZ() {
        return this.LIZIZ;
    }

    public final C19426410sd LIZIZ() {
        return this.LIZ;
    }

    public C19426710sg() {
        this(null, null);
    }

    public C19426710sg(C19426410sd c19426410sd, C19426410sd c19426410sd2) {
        this.LIZ = c19426410sd;
        this.LIZIZ = c19426410sd2;
    }
}
