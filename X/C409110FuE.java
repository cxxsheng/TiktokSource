package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FuE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C409110FuE {
    public final Function3<Integer, Effect, Exception, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIGCDownloadEffectOutPut:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C409110FuE(Function3<? super Integer, ? super Effect, ? super Exception, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = onResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C409110FuE)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C409110FuE) obj).LIZ}, new Object[]{this.LIZ});
    }
}
