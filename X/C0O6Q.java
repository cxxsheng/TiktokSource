package X;

import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0O6Q, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O6Q {
    public final BcmRawChain.Item LIZ;
    public final int LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Integer.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0O6Q) {
            return CheckNpe.checkEqual(((C0O6Q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ItemWrapped:%s,%s", LIZ());
    }

    public C0O6Q(BcmRawChain.Item item, int i) {
        this.LIZ = item;
        this.LIZIZ = i;
    }
}
