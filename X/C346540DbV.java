package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.ULong;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C346540DbV {

    @SerializedName("available_amount")
    public final String LIZ;

    @SerializedName("earliest_available_expired_time")
    public final long LIZIZ;

    @SerializedName("server_time")
    public final long LIZJ;

    @SerializedName("click_toast")
    public final C1028350cl4 LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C346540DbV)) {
            return false;
        }
        C346540DbV c346540DbV = (C346540DbV) obj;
        return Intrinsics.areEqual(this.LIZ, c346540DbV.LIZ) && this.LIZIZ == c346540DbV.LIZIZ && this.LIZJ == c346540DbV.LIZJ && Intrinsics.areEqual(this.LIZLLL, c346540DbV.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + ULong.m2052hashCodeimpl(this.LIZIZ)) * 31) + ULong.m2052hashCodeimpl(this.LIZJ)) * 31;
        C1028350cl4 c1028350cl4 = this.LIZLLL;
        return iHashCode + (c1028350cl4 != null ? c1028350cl4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RedPacketBanner(availableAmount=");
        sb.append(this.LIZ);
        sb.append(", earliestAvailableExpiredTime=");
        sb.append((Object) ULong.m2086toStringimpl(this.LIZIZ));
        sb.append(", serverTime=");
        sb.append((Object) ULong.m2086toStringimpl(this.LIZJ));
        sb.append(", clickToast=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final C1028350cl4 LIZIZ() {
        return this.LIZLLL;
    }

    public final long LIZJ() {
        return this.LIZIZ;
    }

    public final long LIZLLL() {
        return this.LIZJ;
    }

    public C346540DbV(String str, long j, long j2, C1028350cl4 c1028350cl4) {
        this.LIZ = str;
        this.LIZIZ = j;
        this.LIZJ = j2;
        this.LIZLLL = c1028350cl4;
    }
}
