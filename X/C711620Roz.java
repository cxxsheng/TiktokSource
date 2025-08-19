package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Roz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C711620Roz {
    public final Function1<Integer, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InfiniPreviewPageTabsAction:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C711620Roz(Function1<? super Integer, Unit> onTabSelected) {
        Intrinsics.checkNotNullParameter(onTabSelected, "onTabSelected");
        this.LIZ = onTabSelected;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C711620Roz)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C711620Roz) obj).LIZ}, new Object[]{this.LIZ});
    }
}
