package X;

import com.ss.android.ugc.aweme.tools.infini.aienhance.view.SwipeAnimationImageView;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0llm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1374750llm {
    public final Function0<Unit> LIZ;
    public final Function0<SwipeAnimationImageView> LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1374750llm) {
            return CheckNpe.checkEqual(((C1374750llm) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AiEnhanceAnimationActions:%s,%s", LIZ());
    }

    public C1374750llm(Function0<Unit> onSwipeAnimationEnd, Function0<SwipeAnimationImageView> getWindowAnimView) {
        Intrinsics.checkNotNullParameter(onSwipeAnimationEnd, "onSwipeAnimationEnd");
        Intrinsics.checkNotNullParameter(getWindowAnimView, "getWindowAnimView");
        this.LIZ = onSwipeAnimationEnd;
        this.LIZIZ = getWindowAnimView;
    }
}
