package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NrH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611120NrH {

    @SerializedName(MiPushMessage.KEY_DESC)
    public final C611140NrJ LIZ;

    @SerializedName("discount_desc")
    public final C611130NrI LIZIZ;

    @SerializedName("action_desc")
    public final String LIZJ;

    @SerializedName("schema")
    public final String LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C611120NrH)) {
            return false;
        }
        C611120NrH c611120NrH = (C611120NrH) obj;
        return Intrinsics.areEqual(this.LIZ, c611120NrH.LIZ) && Intrinsics.areEqual(this.LIZIZ, c611120NrH.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c611120NrH.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c611120NrH.LIZLLL);
    }

    public final int hashCode() {
        C611140NrJ c611140NrJ = this.LIZ;
        int iHashCode = (c611140NrJ == null ? 0 : c611140NrJ.hashCode()) * 31;
        C611130NrI c611130NrI = this.LIZIZ;
        int iHashCode2 = (iHashCode + (c611130NrI == null ? 0 : c611130NrI.hashCode())) * 31;
        String str = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZLLL;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowCouponInfo(description=");
        sb.append(this.LIZ);
        sb.append(", discountDesc=");
        sb.append(this.LIZIZ);
        sb.append(", actionDesc=");
        sb.append(this.LIZJ);
        sb.append(", schema=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final C611140NrJ LIZIZ() {
        return this.LIZ;
    }

    public final C611130NrI LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public C611120NrH() {
        this(null, null, null, null);
    }

    public C611120NrH(C611140NrJ c611140NrJ, C611130NrI c611130NrI, String str, String str2) {
        this.LIZ = c611140NrJ;
        this.LIZIZ = c611130NrI;
        this.LIZJ = str;
        this.LIZLLL = str2;
    }
}
