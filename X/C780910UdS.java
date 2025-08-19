package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UdS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C780910UdS {
    public static final /* synthetic */ int LIZLLL = 0;

    @SerializedName("Data")
    public final C2341281Ge3 LIZ;

    @SerializedName("status_code")
    public final Integer LIZIZ;

    @SerializedName("status_msg")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C780910UdS)) {
            return false;
        }
        C780910UdS c780910UdS = (C780910UdS) obj;
        return Intrinsics.areEqual(this.LIZ, c780910UdS.LIZ) && Intrinsics.areEqual(this.LIZIZ, c780910UdS.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c780910UdS.LIZJ);
    }

    public final int hashCode() {
        C2341281Ge3 c2341281Ge3 = this.LIZ;
        int iHashCode = (c2341281Ge3 == null ? 0 : c2341281Ge3.hashCode()) * 31;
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

    public final C2341281Ge3 LIZ() {
        return this.LIZ;
    }

    public final Integer LIZIZ() {
        return this.LIZIZ;
    }

    public C780910UdS() {
        this(null, null, null);
    }

    public C780910UdS(C2341281Ge3 c2341281Ge3, Integer num, String str) {
        this.LIZ = c2341281Ge3;
        this.LIZIZ = num;
        this.LIZJ = str;
    }
}
