package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0EnZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C379500EnZ {

    @SerializedName("table_name")
    public final String LIZ;

    @SerializedName("table_msg_id")
    public final String LIZIZ;

    @SerializedName("valid")
    public final boolean LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C379500EnZ)) {
            return false;
        }
        C379500EnZ c379500EnZ = (C379500EnZ) obj;
        return Intrinsics.areEqual(this.LIZ, c379500EnZ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c379500EnZ.LIZIZ) && this.LIZJ == c379500EnZ.LIZJ;
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        return ((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + (this.LIZJ ? 1231 : 1237);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ReCheckResult(tableName=");
        sb.append(this.LIZ);
        sb.append(", tableMsgId=");
        sb.append(this.LIZIZ);
        sb.append(", valid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean LIZ() {
        return this.LIZJ;
    }

    public C379500EnZ() {
        this(null, null, false);
    }

    public C379500EnZ(String str, String str2, boolean z) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = z;
    }
}
