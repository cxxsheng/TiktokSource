package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Lsu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C561170Lsu {

    @SerializedName("im_user_id")
    public final Long LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C561170Lsu) && Intrinsics.areEqual(this.LIZ, ((C561170Lsu) obj).LIZ);
    }

    public final int hashCode() {
        Long l = this.LIZ;
        if (l == null) {
            return 0;
        }
        return l.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InvitorInfo(imUserId=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Long LIZ() {
        return this.LIZ;
    }

    public C561170Lsu(Long l) {
        this.LIZ = l;
    }
}
