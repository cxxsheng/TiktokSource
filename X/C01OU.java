package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.01OU, reason: invalid class name */
/* loaded from: classes.dex */
public final class C01OU {

    @SerializedName("status_code")
    public final int LIZ;

    @SerializedName("status_msg")
    public final String LIZIZ;

    @SerializedName("familiars")
    public final List<String> LIZJ;

    @SerializedName("toast_msg")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C01OU)) {
            return false;
        }
        C01OU c01ou = (C01OU) obj;
        return this.LIZ == c01ou.LIZ && Intrinsics.areEqual(this.LIZIZ, c01ou.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c01ou.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c01ou.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.LIZJ;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BatchOperateFollowingGroupUserResponse(statusCode=");
        sb.append(this.LIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZIZ);
        sb.append(", familiars=");
        sb.append(this.LIZJ);
        sb.append(", toast_msg=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<String> LIZ() {
        return this.LIZJ;
    }

    public C01OU() {
        this(-1, "", new ArrayList(), "");
    }

    public C01OU(int i, String str, List<String> list, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = list;
        this.LIZLLL = str2;
    }
}
