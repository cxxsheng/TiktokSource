package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NpA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C609810NpA {

    @SerializedName("amount")
    public final String LIZ;

    @SerializedName("unit")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C609810NpA)) {
            return false;
        }
        C609810NpA c609810NpA = (C609810NpA) obj;
        return Intrinsics.areEqual(this.LIZ, c609810NpA.LIZ) && Intrinsics.areEqual(this.LIZIZ, c609810NpA.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c609810NpA.LIZJ);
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
        sb.append("WindowNumItemDTO(amount=");
        sb.append(this.LIZ);
        sb.append(", unit=");
        sb.append(this.LIZIZ);
        sb.append(", itemTitle=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZ;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public C609810NpA() {
        this(null, null, null);
    }

    public C609810NpA(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
