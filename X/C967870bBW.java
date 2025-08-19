package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.live.goodsshelves.bean.LiveGoodsShelvesCard;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bBW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C967870bBW {

    @SerializedName("server_time")
    public final long LIZ;

    @SerializedName("card_infos")
    public final List<LiveGoodsShelvesCard> LIZIZ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C967870bBW)) {
            return false;
        }
        C967870bBW c967870bBW = (C967870bBW) obj;
        return this.LIZ == c967870bBW.LIZ && Intrinsics.areEqual(this.LIZIZ, c967870bBW.LIZIZ);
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

    public C967870bBW() {
        this(0L, null);
    }

    public C967870bBW(long j, List<LiveGoodsShelvesCard> list) {
        this.LIZ = j;
        this.LIZIZ = list;
    }
}
