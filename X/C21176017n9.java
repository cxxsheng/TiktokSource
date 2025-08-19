package X;

import com.bytedance.android.live.recharge.order.BusinessType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17n9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21176017n9 {
    public final InterfaceC21186917ou LIZ;
    public final BusinessType LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C21176017n9) {
            return CheckNpe.checkEqual(((C21176017n9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OrderService$ProcessorDescriptor:%s,%s", LIZ());
    }

    public C21176017n9(InterfaceC21186917ou processor, BusinessType businessType) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        Intrinsics.checkNotNullParameter(businessType, "businessType");
        this.LIZ = processor;
        this.LIZIZ = businessType;
    }
}
