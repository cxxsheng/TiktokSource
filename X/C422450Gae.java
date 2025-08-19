package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS305S0000000_9;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Gae, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C422450Gae {
    public final Function0<Unit> LIZ;
    public final Function0<Unit> LIZIZ;
    public final Function0<Unit> LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C422450Gae) {
            return CheckNpe.checkEqual(((C422450Gae) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCUgcFusionToolsImagePreviewAction:%s,%s,%s", LIZ());
    }

    public C422450Gae() {
        this(AFLambdaS305S0000000_9.get$arr$(473), AFLambdaS305S0000000_9.get$arr$(474), AFLambdaS305S0000000_9.get$arr$(475));
    }

    public C422450Gae(Function0<Unit> onClickRefImage, Function0<Unit> onClickBack, Function0<Unit> onClickReplaceButton) {
        Intrinsics.checkNotNullParameter(onClickRefImage, "onClickRefImage");
        Intrinsics.checkNotNullParameter(onClickBack, "onClickBack");
        Intrinsics.checkNotNullParameter(onClickReplaceButton, "onClickReplaceButton");
        this.LIZ = onClickRefImage;
        this.LIZIZ = onClickBack;
        this.LIZJ = onClickReplaceButton;
    }
}
