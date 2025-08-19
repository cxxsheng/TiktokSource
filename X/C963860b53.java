package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0b53, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C963860b53 {

    @SerializedName("jx_enable_new_more_options")
    public Boolean LIZ;

    @SerializedName("jx_enable_content_search")
    public Boolean LIZIZ;

    @SerializedName("jx_content_manage_comment_manager_enable")
    public Boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C963860b53)) {
            return false;
        }
        C963860b53 c963860b53 = (C963860b53) obj;
        return Intrinsics.areEqual(this.LIZ, c963860b53.LIZ) && Intrinsics.areEqual(this.LIZIZ, c963860b53.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c963860b53.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Boolean bool2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.LIZJ;
        return iHashCode2 + (bool3 != null ? bool3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("JxContentManagerOptions(enableNewMoreOptions=");
        sb.append(this.LIZ);
        sb.append(", enableContentSearch=");
        sb.append(this.LIZIZ);
        sb.append(", enableContentCommentManager=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final Boolean LIZ() {
        return this.LIZJ;
    }

    public final Boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final Boolean LIZJ() {
        return this.LIZ;
    }

    public C963860b53() {
        this(Boolean.TRUE, Boolean.TRUE, Boolean.TRUE);
    }

    public C963860b53(Boolean bool, Boolean bool2, Boolean bool3) {
        this.LIZ = bool;
        this.LIZIZ = bool2;
        this.LIZJ = bool3;
    }
}
