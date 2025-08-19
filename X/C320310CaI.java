package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0CaI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320310CaI {

    @SerializedName("reply_author_info")
    public List<C2222008gR> LIZ;

    @SerializedName("insert_ids")
    public List<Long> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C320310CaI)) {
            return false;
        }
        C320310CaI c320310CaI = (C320310CaI) obj;
        return Intrinsics.areEqual(this.LIZ, c320310CaI.LIZ) && Intrinsics.areEqual(this.LIZIZ, c320310CaI.LIZIZ);
    }

    public final int hashCode() {
        List<C2222008gR> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<Long> list2 = this.LIZIZ;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ExtraData(authroInfo=");
        sb.append(this.LIZ);
        sb.append(", insertId=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C320310CaI() {
        this(null, null);
    }

    public final void LIZ(List<C2222008gR> list) {
        this.LIZ = list;
    }

    public final void LIZIZ(List<Long> list) {
        this.LIZIZ = list;
    }

    public C320310CaI(List<C2222008gR> list, List<Long> list2) {
        this.LIZ = list;
        this.LIZIZ = list2;
    }
}
