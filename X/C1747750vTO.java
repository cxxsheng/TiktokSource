package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vTO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1747750vTO {

    @SerializedName("msg_id")
    public final String LIZ;

    @SerializedName("pet_id")
    public final String LIZIZ;

    @SerializedName("create_time")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1747750vTO)) {
            return false;
        }
        C1747750vTO c1747750vTO = (C1747750vTO) obj;
        return Intrinsics.areEqual(this.LIZ, c1747750vTO.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1747750vTO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1747750vTO.LIZJ);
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
        sb.append("InviteState(msgId=");
        sb.append(this.LIZ);
        sb.append(", petId=");
        sb.append(this.LIZIZ);
        sb.append(", createTime=");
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

    public C1747750vTO() {
        this(null, null, null);
    }

    public C1747750vTO(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
