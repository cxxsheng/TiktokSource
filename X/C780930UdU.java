package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780930UdU {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("Data")
    public final C2341291Ge4 LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780930UdU)) {
            return false;
        }
        C780930UdU c780930UdU = (C780930UdU) obj;
        return Intrinsics.areEqual(this.LIZ, c780930UdU.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780930UdU.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c780930UdU.LIZJ);
    }

    public final int hashCode() {
        C2341291Ge4 c2341291Ge4 = this.LIZ;
        int iHashCode = (c2341291Ge4 == null ? 0 : c2341291Ge4.hashCode()) * 31;
        Integer num = this.LIZIZ;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.LIZJ;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GroupPurchasePackComponentResponse(data=");
        sb.append(this.LIZ);
        sb.append(", statusCode=");
        sb.append(this.LIZIZ);
        sb.append(", statusMsg=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C2341291Ge4 LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C780930UdU() {
        this(null, null, null);
    }

    public C780930UdU(C2341291Ge4 c2341291Ge4, Integer num, String str) {
        this.LIZ = c2341291Ge4;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
