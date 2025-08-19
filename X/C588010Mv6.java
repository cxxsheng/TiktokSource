package X;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListVO;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mv6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C588010Mv6 {
    public final ECHybridListVO LIZ;
    public final int LIZIZ;
    public final boolean LIZJ;
    public final long LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ), Boolean.valueOf(this.LIZJ), Long.valueOf(this.LIZLLL)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C588010Mv6) {
            return CheckNpe.checkEqual(((C588010Mv6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("MallSaasStraightOutCache:%s,%s,%s,%s", LIZ());
    }

    public C588010Mv6(ECHybridListVO listVo, int i, boolean z, long j) {
        Intrinsics.checkNotNullParameter(listVo, "listVo");
        this.LIZ = listVo;
        this.LIZIZ = i;
        this.LIZJ = z;
        this.LIZLLL = j;
    }
}
