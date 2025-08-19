package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ms4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C586130Ms4 {

    @SerializedName("from_pitaya")
    public final Boolean LIZ;

    @SerializedName("leave_timeout")
    public final Long LIZIZ;

    @SerializedName("page_name")
    public final List<String> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C586130Ms4)) {
            return false;
        }
        C586130Ms4 c586130Ms4 = (C586130Ms4) obj;
        return Intrinsics.areEqual(this.LIZ, c586130Ms4.LIZ) && Intrinsics.areEqual(this.LIZIZ, c586130Ms4.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c586130Ms4.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List<String> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GulRefreshConfig(fromPitaya=");
        sb.append(this.LIZ);
        sb.append(", leaveTimeout=");
        sb.append(this.LIZIZ);
        sb.append(", pageName=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C586130Ms4() {
        this(null, null, null);
    }

    public final Long LIZ(String str) {
        List<String> list;
        if (str == null || (list = this.LIZJ) == null || !list.contains(str)) {
            return null;
        }
        return this.LIZIZ;
    }

    public final boolean LIZIZ(String str) {
        List<String> list;
        if (str == null || !Intrinsics.areEqual(this.LIZ, Boolean.TRUE) || (list = this.LIZJ) == null || !list.contains(str)) {
            return false;
        }
        return true;
    }

    public C586130Ms4(Boolean bool, Long l, List<String> list) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = list;
    }
}
