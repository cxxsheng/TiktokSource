package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Pxj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C666080Pxj {
    public final Integer LIZ;
    public List<Integer> LIZIZ;
    public final C666190Pxu LIZJ;
    public final C666190Pxu LIZLLL;
    public final List<C666070Pxi> LJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C666080Pxj)) {
            return false;
        }
        C666080Pxj c666080Pxj = (C666080Pxj) obj;
        return Intrinsics.areEqual(this.LIZ, c666080Pxj.LIZ) && Intrinsics.areEqual(this.LIZIZ, c666080Pxj.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c666080Pxj.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c666080Pxj.LIZLLL) && Intrinsics.areEqual(this.LJ, c666080Pxj.LJ);
    }

    public final int hashCode() {
        Integer num = this.LIZ;
        int iHashCode = (((((num == null ? 0 : num.hashCode()) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
        C666190Pxu c666190Pxu = this.LIZLLL;
        return ((iHashCode + (c666190Pxu != null ? c666190Pxu.hashCode() : 0)) * 31) + this.LJ.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DynamicFrameInfo(uiLayout=");
        sb.append(this.LIZ);
        sb.append(", uiFeatureList=");
        sb.append(this.LIZIZ);
        sb.append(", seatFrame=");
        sb.append(this.LIZJ);
        sb.append(", barSeatFrame=");
        sb.append(this.LIZLLL);
        sb.append(", seatList=");
        sb.append(this.LJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C666080Pxj(Integer num, List<Integer> uiFeatureList, C666190Pxu seatFrame, C666190Pxu c666190Pxu, List<C666070Pxi> seatList) {
        Intrinsics.checkNotNullParameter(uiFeatureList, "uiFeatureList");
        Intrinsics.checkNotNullParameter(seatFrame, "seatFrame");
        Intrinsics.checkNotNullParameter(seatList, "seatList");
        this.LIZ = num;
        this.LIZIZ = uiFeatureList;
        this.LIZJ = seatFrame;
        this.LIZLLL = c666190Pxu;
        this.LJ = seatList;
    }

    public /* synthetic */ C666080Pxj(Integer num, C666190Pxu c666190Pxu, C666190Pxu c666190Pxu2, List list, int i) {
        this((i & 1) != 0 ? null : num, (List<Integer>) ((i & 2) != 0 ? CollectionsKt__CollectionsKt.emptyList() : null), c666190Pxu, c666190Pxu2, (List<C666070Pxi>) list);
    }
}
