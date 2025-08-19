package X;

import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedItem;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11wy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19708111wy {
    public List<GameFeedItem> LIZ;
    public ArrayList<InterfaceC19710211xJ> LIZIZ;
    public Integer LIZJ;
    public Integer LIZLLL;
    public Boolean LJ;
    public String LJFF;

    public C19708111wy() {
        this(null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19708111wy)) {
            return false;
        }
        C19708111wy c19708111wy = (C19708111wy) obj;
        return Intrinsics.areEqual(this.LIZ, c19708111wy.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19708111wy.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19708111wy.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19708111wy.LIZLLL) && Intrinsics.areEqual(this.LJ, c19708111wy.LJ) && Intrinsics.areEqual(this.LJFF, c19708111wy.LJFF);
    }

    public final int hashCode() {
        List<GameFeedItem> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        ArrayList<InterfaceC19710211xJ> arrayList = this.LIZIZ;
        int iHashCode2 = (iHashCode + (arrayList == null ? 0 : arrayList.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.LJ;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str = this.LJFF;
        return iHashCode5 + (str != null ? str.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DetailFeedList(feedItems=");
        sb.append(this.LIZ);
        sb.append(", awemeModelList=");
        sb.append(this.LIZIZ);
        sb.append(", videoOffset=");
        sb.append(this.LIZJ);
        sb.append(", liveOffset=");
        sb.append(this.LIZLLL);
        sb.append(", hasMore=");
        sb.append(this.LJ);
        sb.append(", curTabId=");
        sb.append(this.LJFF);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19708111wy(Object obj) {
        Boolean bool = Boolean.FALSE;
        this.LIZ = null;
        this.LIZIZ = null;
        this.LIZJ = 0;
        this.LIZLLL = 0;
        this.LJ = bool;
        this.LJFF = "";
    }
}
