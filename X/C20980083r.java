package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.083r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C20980083r {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("user_info")
    public final List<C806850VeC> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C20980083r)) {
            return false;
        }
        C20980083r c20980083r = (C20980083r) obj;
        return this.LIZ == c20980083r.LIZ && Intrinsics.areEqual(this.LIZIZ, c20980083r.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c20980083r.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<C806850VeC> list = this.LIZJ;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SwitchUserInfoResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", userInfoList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final int LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final List<C806850VeC> LIZJ() {
        return this.LIZJ;
    }

    public C20980083r() {
        this(-1, "", CollectionsKt__CollectionsKt.emptyList());
    }

    public C20980083r(int i, String str, List<C806850VeC> list) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
    }
}
