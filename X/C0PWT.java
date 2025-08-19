package X;

import com.bytedance.android.live.profit.dress.config.ILinkmicRealTimeChorusStage;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PWT, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PWT extends C0PWU {
    public final Boolean LIZ;
    public final Long LIZIZ;
    public final List<ILinkmicRealTimeChorusStage> LIZJ;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0PWT)) {
            return false;
        }
        C0PWT c0pwt = (C0PWT) obj;
        return Intrinsics.areEqual(this.LIZ, c0pwt.LIZ) && Intrinsics.areEqual(this.LIZIZ, c0pwt.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c0pwt.LIZJ);
    }

    public final int hashCode() {
        Boolean bool = this.LIZ;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Long l = this.LIZIZ;
        int iHashCode2 = (iHashCode + (l == null ? 0 : l.hashCode())) * 31;
        List<ILinkmicRealTimeChorusStage> list = this.LIZJ;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LinkmicRealTimeChorusDress(globalValid=");
        sb.append(this.LIZ);
        sb.append(", allowListId=");
        sb.append(this.LIZIZ);
        sb.append(", stageList=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0PWT(Boolean bool, Long l, List<? extends ILinkmicRealTimeChorusStage> list) {
        this.LIZ = bool;
        this.LIZIZ = l;
        this.LIZJ = list;
    }
}
