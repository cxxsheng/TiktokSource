package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967800bBP {

    @SerializedName("bundle")
    public final String LIZ;

    @SerializedName("channel")
    public final String LIZIZ;

    @SerializedName("card_type")
    public final String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967800bBP)) {
            return false;
        }
        C967800bBP c967800bBP = (C967800bBP) obj;
        return Intrinsics.areEqual(this.LIZ, c967800bBP.LIZ) && Intrinsics.areEqual(this.LIZIZ, c967800bBP.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c967800bBP.LIZJ);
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
        sb.append("ImBulletCardTransparentColorWhiteList(bundle=");
        sb.append(this.LIZ);
        sb.append(", channel=");
        sb.append(this.LIZIZ);
        sb.append(", cardType=");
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

    public C967800bBP() {
        this(null, null, null);
    }

    public C967800bBP(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
