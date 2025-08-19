package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FwO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C410450FwO {

    @SerializedName("err_no")
    public final int LIZ;

    @SerializedName("err_tips")
    public final String LIZIZ;

    @SerializedName("data")
    public final C1149090fto LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C410450FwO)) {
            return false;
        }
        C410450FwO c410450FwO = (C410450FwO) obj;
        return this.LIZ == c410450FwO.LIZ && Intrinsics.areEqual(this.LIZIZ, c410450FwO.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c410450FwO.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        C1149090fto c1149090fto = this.LIZJ;
        return iHashCode + (c1149090fto != null ? c1149090fto.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExcitationAdOneMoreResponse(errNo=");
        sb.append(this.LIZ);
        sb.append(", errTips=");
        sb.append(this.LIZIZ);
        sb.append(", data=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C1149090fto LIZ() {
        return this.LIZJ;
    }

    public C410450FwO() {
        this(0, null, null);
    }

    public C410450FwO(int i, String str, C1149090fto c1149090fto) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = c1149090fto;
    }
}
