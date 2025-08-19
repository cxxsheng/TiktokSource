package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vk7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758120vk7 {
    public final Function0<Unit> LIZ;
    public final Function1<Integer, Unit> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1758120vk7) {
            return CheckNpe.checkEqual(((C1758120vk7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreviewContainerActions:%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1758120vk7(Function0<Unit> onClose, Function1<? super Integer, Unit> onChangePage) {
        Intrinsics.checkNotNullParameter(onClose, "onClose");
        Intrinsics.checkNotNullParameter(onChangePage, "onChangePage");
        this.LIZ = onClose;
        this.LIZIZ = onChangePage;
    }
}
