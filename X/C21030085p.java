package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.085p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C21030085p {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("message")
    public final String LIZJ;

    @SerializedName("data")
    public final C965830b8E LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21030085p)) {
            return false;
        }
        C21030085p c21030085p = (C21030085p) obj;
        return this.LIZ == c21030085p.LIZ && Intrinsics.areEqual(this.LIZIZ, c21030085p.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c21030085p.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c21030085p.LIZLLL);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C965830b8E c965830b8E = this.LIZLLL;
        return iHashCode2 + (c965830b8E != null ? c965830b8E.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ShareMessageResponse(errNo=");
        sb.append(this.LIZ);
        sb.append(", errTips=");
        sb.append(this.LIZIZ);
        sb.append(", message=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C965830b8E LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C21030085p() {
        this(0, null, null, null);
    }

    public C21030085p(int i, String str, String str2, C965830b8E c965830b8E) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = c965830b8E;
    }
}
