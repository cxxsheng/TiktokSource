package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08Zp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2181008Zp {

    @SerializedName("type")
    public final int LIZ;

    @SerializedName("itemInfoTotal")
    public final int LIZIZ;

    @SerializedName("itemTabList")
    public final List<C2193208bn> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C2181008Zp)) {
            return false;
        }
        C2181008Zp c2181008Zp = (C2181008Zp) obj;
        return this.LIZ == c2181008Zp.LIZ && this.LIZIZ == c2181008Zp.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2181008Zp.LIZJ);
    }

    public final int hashCode() {
        int i = ((this.LIZ * 31) + this.LIZIZ) * 31;
        List<C2193208bn> list = this.LIZJ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("HeadImageTabVO(type=");
        sb.append(this.LIZ);
        sb.append(", totalCount=");
        sb.append(this.LIZIZ);
        sb.append(", tabVOList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<C2193208bn> LIZ() {
        return this.LIZJ;
    }

    public final int LIZIZ() {
        return this.LIZIZ;
    }

    public C2181008Zp() {
        this(0, 0, null);
    }

    public C2181008Zp(int i, int i2, List<C2193208bn> list) {
        this.LIZ = i;
        this.LIZIZ = i2;
        this.LIZJ = list;
    }
}
