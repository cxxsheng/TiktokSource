package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Cw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2121908Cw {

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
        if (!(obj instanceof C2121908Cw)) {
            return false;
        }
        C2121908Cw c2121908Cw = (C2121908Cw) obj;
        return this.LIZ == c2121908Cw.LIZ && Intrinsics.areEqual(this.LIZIZ, c2121908Cw.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c2121908Cw.LIZJ);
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
        sb.append("IMVideoSafetyCheckItem(safetyCode=");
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

    public final int LIZIZ() {
        return this.LIZ;
    }

    public C2121908Cw() {
        this(0, null, null);
    }

    public C2121908Cw(int i, String str, String str2) {
        this.LIZ = i;
        this.LIZIZ = str;
        this.LIZJ = str2;
    }
}
