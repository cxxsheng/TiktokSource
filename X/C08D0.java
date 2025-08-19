package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08D0, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C08D0 {

    @SerializedName("safety_code")
    public int LIZ;

    @SerializedName("safety_msg")
    public String LIZIZ;

    @SerializedName("item_id")
    public String LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C08D0)) {
            return false;
        }
        C08D0 c08d0 = (C08D0) obj;
        return this.LIZ == c08d0.LIZ && Intrinsics.areEqual(this.LIZIZ, c08d0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c08d0.LIZJ);
    }

    public final int hashCode() {
        int i = this.LIZ * 31;
        String str = this.LIZIZ;
        int iHashCode = (i + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.LIZJ;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoSafetyCheckItem(safetyCode=");
        sb.append(this.LIZ);
        sb.append(", safetyMsg=");
        sb.append(this.LIZIZ);
        sb.append(", aid=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final String LIZ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public final String LJ() {
        return this.LIZIZ;
    }

    public C08D0() {
        this(0, null, null);
    }

    public final boolean LIZIZ() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final String LIZJ() {
        String str = this.LIZJ;
        if (str == null) {
            return "";
        }
        return str;
    }

    public C08D0(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
