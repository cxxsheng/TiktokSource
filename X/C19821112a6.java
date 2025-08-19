package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12a6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19821112a6 {
    public final Object LIZ;
    public final AbstractC856610XcG LIZIZ;
    public final String LIZJ;
    public final C11EK LIZLLL;
    public final C112J LJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C19821112a6) {
            return CheckNpe.checkEqual(((C19821112a6) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ForcePopViewShowingMsg:%s,%s,%s,%s,%s", LIZ());
    }

    public final C112J LIZIZ() {
        return this.LJ;
    }

    public C19821112a6(Object currentShowingPopView, AbstractC856610XcG task, String registryId, C11EK barrierCondition, C112J popViewContext) {
        Intrinsics.checkNotNullParameter(currentShowingPopView, "currentShowingPopView");
        Intrinsics.checkNotNullParameter(task, "task");
        Intrinsics.checkNotNullParameter(registryId, "registryId");
        Intrinsics.checkNotNullParameter(barrierCondition, "barrierCondition");
        Intrinsics.checkNotNullParameter(popViewContext, "popViewContext");
        this.LIZ = currentShowingPopView;
        this.LIZIZ = task;
        this.LIZJ = registryId;
        this.LIZLLL = barrierCondition;
        this.LJ = popViewContext;
    }
}
