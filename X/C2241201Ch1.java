package X;

import com.ss.android.ugc.aweme.socialnotice.bean.BaseNotice;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Ch1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2241201Ch1 extends AbstractC1758430vkc {
    public final boolean LIZ;
    public final List<BaseNotice> LIZIZ;
    public final boolean LIZJ;
    public final C2240991Cgg<? extends C14G8> LIZLLL;

    public final Object[] LIZ() {
        return new Object[]{Boolean.valueOf(this.LIZ), this.LIZIZ, Boolean.valueOf(this.LIZJ), this.LIZLLL};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C2241201Ch1) {
            return CheckNpe.checkEqual(((C2241201Ch1) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("NoticeResultState$Success:%s,%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C2241201Ch1(boolean z, List<? extends BaseNotice> list, boolean z2, C2240991Cgg<? extends C14G8> payLoads) {
        Intrinsics.checkNotNullParameter(list, "list");
        Intrinsics.checkNotNullParameter(payLoads, "payLoads");
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
        this.LIZLLL = payLoads;
    }
}
