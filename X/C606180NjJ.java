package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NjJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C606180NjJ {
    public final List<C0NPE> LIZ;
    public final C606820NkL LIZIZ;
    public final ECHybridListVO LIZJ;
    public final ECHybridListVO LIZLLL;

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C606180NjJ)) {
            return false;
        }
        C606180NjJ c606180NjJ = (C606180NjJ) obj;
        return Intrinsics.areEqual(this.LIZ, c606180NjJ.LIZ) && Intrinsics.areEqual(this.LIZIZ, c606180NjJ.LIZIZ) && Intrinsics.areEqual(this.LIZJ, c606180NjJ.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c606180NjJ.LIZLLL);
    }

    public final int hashCode() {
        int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ.hashCode()) * 31;
        ECHybridListVO eCHybridListVO = this.LIZJ;
        int iHashCode2 = (iHashCode + (eCHybridListVO == null ? 0 : eCHybridListVO.hashCode())) * 31;
        ECHybridListVO eCHybridListVO2 = this.LIZLLL;
        return iHashCode2 + (eCHybridListVO2 != null ? eCHybridListVO2.hashCode() : 0);
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("WindowVOWrapper(list=");
        sb.append(this.LIZ);
        sb.append(", type=");
        sb.append(this.LIZIZ);
        sb.append(", hybridList=");
        sb.append(this.LIZJ);
        sb.append(", topHybridList=");
        sb.append(this.LIZLLL);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public /* synthetic */ C606180NjJ(List list, C606820NkL c606820NkL, ECHybridListVO eCHybridListVO, int i) {
        this((List<? extends C0NPE>) list, c606820NkL, (i & 4) != 0 ? null : eCHybridListVO, (ECHybridListVO) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C606180NjJ(List<? extends C0NPE> list, C606820NkL type, ECHybridListVO eCHybridListVO, ECHybridListVO eCHybridListVO2) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = list;
        this.LIZIZ = type;
        this.LIZJ = eCHybridListVO;
        this.LIZLLL = eCHybridListVO2;
    }
}
