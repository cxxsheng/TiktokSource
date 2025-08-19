package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ffg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C400090Ffg {

    @SerializedName("same_goods")
    public final String LIZ;

    @SerializedName("same_goods_str")
    public final String LIZIZ;

    @SerializedName("video_type")
    public final Long LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C400090Ffg)) {
            return false;
        }
        C400090Ffg c400090Ffg = (C400090Ffg) obj;
        return Intrinsics.areEqual(this.LIZ, c400090Ffg.LIZ) && Intrinsics.areEqual(this.LIZIZ, c400090Ffg.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c400090Ffg.LIZJ);
    }

    public final int hashCode() {
        String str = this.LIZ;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l = this.LIZJ;
        return iHashCode2 + (l != null ? l.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NativeParam(sameGoods=");
        sb.append(this.LIZ);
        sb.append(", sameGoodsStr=");
        sb.append(this.LIZIZ);
        sb.append(", videoType=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C400090Ffg() {
        this(null, null, null);
    }

    public C400090Ffg(String str, String str2, Long l) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = l;
    }
}
