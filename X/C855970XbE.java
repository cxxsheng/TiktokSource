package X;

import com.ss.android.ugc.aweme.homepage.dialog.manager.PizzaPopViewComponentData;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XbE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C855970XbE {
    public final String LIZ;
    public final PizzaPopViewComponentData LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C855970XbE) {
            return CheckNpe.checkEqual(((C855970XbE) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("DialogMonitorPizzaDataManager$DialogMonitorPizzaPopViewData:%s,%s", LIZ());
    }

    public C855970XbE(String taskId, PizzaPopViewComponentData componentData) {
        Intrinsics.checkNotNullParameter(taskId, "taskId");
        Intrinsics.checkNotNullParameter(componentData, "componentData");
        this.LIZ = taskId;
        this.LIZIZ = componentData;
    }
}
