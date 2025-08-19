package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0epb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1108040epb {

    @SerializedName("desc")
    public final String LIZ;

    @SerializedName("left_btn")
    public final String LIZIZ;

    @SerializedName("right_btn")
    public final String LIZJ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1108040epb)) {
            return false;
        }
        C1108040epb c1108040epb = (C1108040epb) obj;
        return Intrinsics.areEqual(this.LIZ, c1108040epb.LIZ) && Intrinsics.areEqual(this.LIZIZ, c1108040epb.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c1108040epb.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c1108040epb.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.LIZLLL;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Banner(desc=");
        sb.append(this.LIZ);
        sb.append(", leftBtn=");
        sb.append(this.LIZIZ);
        sb.append(", rightBtn=");
        sb.append(this.LIZJ);
        sb.append(", title=");
        sb.append(this.LIZLLL);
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

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C1108040epb() {
        this(null, null, null, null);
    }

    public C1108040epb(String str, String str2, String str3, String str4) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
        this.LIZLLL = str4;
    }
}
