package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0awR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C958520awR {

    @SerializedName("btn_text")
    public final String LIZ;

    @SerializedName("create_group_entrance_name")
    public final String LIZIZ;

    @SerializedName("filter_follower")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C958520awR)) {
            return false;
        }
        C958520awR c958520awR = (C958520awR) obj;
        return Intrinsics.areEqual(this.LIZ, c958520awR.LIZ) && Intrinsics.areEqual(this.LIZIZ, c958520awR.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c958520awR.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        return iHashCode2 + (str3 != null ? str3.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SelectGroupBizData(btnText=");
        sb.append(this.LIZ);
        sb.append(", createGroupEntranceName=");
        sb.append(this.LIZIZ);
        sb.append(", filterFollower=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public C958520awR() {
        this(null, null, null);
    }

    public C958520awR(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
