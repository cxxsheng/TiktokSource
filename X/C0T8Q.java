package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0T8Q, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0T8Q {
    public final int LIZ;
    public final InterfaceC1373650lk0 LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0T8Q) {
            return CheckNpe.checkEqual(((C0T8Q) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ChooseTemplateInfo:%s,%s", LIZ());
    }

    public C0T8Q(InterfaceC1373650lk0 model, int i) {
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = i;
        this.LIZIZ = model;
    }
}
