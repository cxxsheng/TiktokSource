package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0upU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1723010upU {

    @SerializedName("send_role_info")
    public final C1723020upV LIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C1723010upU) && Intrinsics.areEqual(this.LIZ, ((C1723010upU) obj).LIZ);
    }

    public final int hashCode() {
        C1723020upV c1723020upV = this.LIZ;
        if (c1723020upV == null) {
            return 0;
        }
        return c1723020upV.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EnterpriseConsultInfo(enterpriseSendRoleInfo=");
        sb.append(this.LIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1723020upV LIZ() {
        return this.LIZ;
    }

    public C1723010upU() {
        this(null);
    }

    public C1723010upU(C1723020upV c1723020upV) {
        this.LIZ = c1723020upV;
    }
}
