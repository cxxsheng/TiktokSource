package X;

import com.bytedance.android.gamecp.gamecpstrategy_impl.strategy.data.GameFeedTabInfo;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11x0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19708311x0 implements InterfaceC673990QPa {
    public final List<GameFeedTabInfo> LIZ;
    public final String LIZIZ;
    public final Integer LIZJ;
    public final Integer LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C19708311x0)) {
            return false;
        }
        C19708311x0 c19708311x0 = (C19708311x0) obj;
        return Intrinsics.areEqual(this.LIZ, c19708311x0.LIZ) && Intrinsics.areEqual(this.LIZIZ, c19708311x0.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c19708311x0.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c19708311x0.LIZLLL);
    }

    public final int hashCode() {
        List<GameFeedTabInfo> list = this.LIZ;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.LIZIZ;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.LIZJ;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.LIZLLL;
        return iHashCode3 + (num2 != null ? num2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("GameStrategySecondaryLabelPanelProps(dataList=");
        sb.append(this.LIZ);
        sb.append(", upperLabel=");
        sb.append(this.LIZIZ);
        sb.append(", maxHeight=");
        sb.append(this.LIZJ);
        sb.append(", selectPosition=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C19708311x0(List<GameFeedTabInfo> list, String str, Integer num, Integer num2) {
        this.LIZ = list;
        this.LIZIZ = str;
        this.LIZJ = num;
        this.LIZLLL = num2;
    }
}
