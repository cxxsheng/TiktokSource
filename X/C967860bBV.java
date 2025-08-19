package X;

import com.bytedance.locallife.live.goodsshelves.bean.LiveGoodsShelvesCard;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967860bBV {

    @SerializedName("server_time")
    public final long LIZ;

    @SerializedName("card_infos")
    public final List<LiveGoodsShelvesCard> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967860bBV)) {
            return false;
        }
        C967860bBV c967860bBV = (C967860bBV) obj;
        return this.LIZ == c967860bBV.LIZ && Intrinsics.areEqual(this.LIZIZ, c967860bBV.LIZIZ);
    }

    public final int hashCode() {
        long j = this.LIZ;
        int i = ((int) (j ^ (j >>> 32))) * 31;
        List<LiveGoodsShelvesCard> list = this.LIZIZ;
        return i + (list == null ? 0 : list.hashCode());
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("UpdatedGrouponInfo(serverTime=");
        sb.append(this.LIZ);
        sb.append(", cardInfos=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<LiveGoodsShelvesCard> LIZ() {
        return this.LIZIZ;
    }

    public C967860bBV() {
        this(0L, null);
    }

    public C967860bBV(long j, List<LiveGoodsShelvesCard> list) {
        this.LIZ = j;
        this.LIZIZ = list;
    }
}
