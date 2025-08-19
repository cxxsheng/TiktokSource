package X;

import com.ss.android.ugc.aweme.videoquality.model.BaseVideoQualityParams;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1I29, reason: invalid class name */
/* loaded from: classes49.dex */
public final class C1I29<R extends BaseVideoQualityParams> {
    public final Function1<C1I2B<R>, C1I2B<R>> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("CompileStrategyCreatorParams:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1I29(Function1<? super C1I2B<R>, ? extends C1I2B<R>> creator) {
        Intrinsics.checkNotNullParameter(creator, "creator");
        this.LIZ = creator;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1I29)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1I29) obj).LIZ}, new Object[]{this.LIZ});
    }
}
