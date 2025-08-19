package X;

import android.animation.Animator;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0WG7, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WG7 {
    public final AbstractC2142408Kt LIZ;
    public final List<Animator> LIZIZ;
    public final List<Animator> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C0WG7) {
            return CheckNpe.checkEqual(((C0WG7) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("HomeCaptionViewConfig:%s,%s,%s", LIZ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C0WG7(AbstractC2142408Kt captionView, List<? extends Animator> showAnimators, List<? extends Animator> hideAnimators) {
        Intrinsics.checkNotNullParameter(captionView, "captionView");
        Intrinsics.checkNotNullParameter(showAnimators, "showAnimators");
        Intrinsics.checkNotNullParameter(hideAnimators, "hideAnimators");
        this.LIZ = captionView;
        this.LIZIZ = showAnimators;
        this.LIZJ = hideAnimators;
    }
}
