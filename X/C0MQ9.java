package X;

import com.ss.android.ugc.aweme.im.picker.rips.list.content.PayloadType;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0MQ9, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0MQ9 {
    public final C1842120xvb LIZ;
    public final List<PayloadType> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0MQ9) {
            return CheckNpe.checkEqual(((C0MQ9) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PickerItemChange:%s,%s", LIZ());
    }

    public C0MQ9(C1842120xvb model, List<PayloadType> payLoad) {
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(payLoad, "payLoad");
        this.LIZ = model;
        this.LIZIZ = payLoad;
    }
}
