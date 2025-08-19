package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LCd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C543240LCd {

    @SerializedName("enter_from")
    public final String LIZ;

    @SerializedName("shoot_way")
    public final String LIZIZ;

    @SerializedName("creation_id")
    public final String LIZJ;

    @SerializedName("callback_business_id")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C543240LCd)) {
            return false;
        }
        C543240LCd c543240LCd = (C543240LCd) obj;
        return Intrinsics.areEqual(this.LIZ, c543240LCd.LIZ) && Intrinsics.areEqual(this.LIZIZ, c543240LCd.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c543240LCd.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c543240LCd.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        String str = this.LIZJ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SocialTextBizDataDraftModel(enterFrom=");
        sb.append(this.LIZ);
        sb.append(", shootWay=");
        sb.append(this.LIZIZ);
        sb.append(", creationId=");
        sb.append(this.LIZJ);
        sb.append(", callbackBusinessId=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZLLL;
    }

    public final String LIZIZ() {
        return this.LIZJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public C543240LCd(String enterFrom, String shootWay, String str, String str2) {
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(shootWay, "shootWay");
        this.LIZ = enterFrom;
        this.LIZIZ = shootWay;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
