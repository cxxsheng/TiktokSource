package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0JlX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C505640JlX {

    @SerializedName("ret")
    public final String LIZ;

    @SerializedName("err_no")
    public final int LIZIZ;

    @SerializedName("err_tips")
    public final String LIZJ;

    @SerializedName("data")
    public final C505630JlW LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C505640JlX)) {
            return false;
        }
        C505640JlX c505640JlX = (C505640JlX) obj;
        return Intrinsics.areEqual(this.LIZ, c505640JlX.LIZ) && this.LIZIZ == c505640JlX.LIZIZ && Intrinsics.areEqual(this.LIZJ, c505640JlX.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c505640JlX.LIZLLL);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.LIZIZ) * 31;
        String str2 = this.LIZJ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        C505630JlW c505630JlW = this.LIZLLL;
        return iHashCode2 + (c505630JlW != null ? c505630JlW.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LvGetShareIdResponse(ret=");
        sb.append(this.LIZ);
        sb.append(", errNo=");
        sb.append(this.LIZIZ);
        sb.append(", errorMsg=");
        sb.append(this.LIZJ);
        sb.append(", data=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final C505630JlW LIZ() {
        return this.LIZLLL;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C505640JlX() {
        this(null, -1, null, null);
    }

    public C505640JlX(String str, int i, String str2, C505630JlW c505630JlW) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = str2;
        this.LIZLLL = c505630JlW;
    }
}
