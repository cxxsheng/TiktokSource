package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1758900vlN {
    public final Function1<List<C1878580ysP>, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingUploadResourceOutput:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C1758900vlN(Function1<? super List<C1878580ysP>, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = onResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1758900vlN)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1758900vlN) obj).LIZ}, new Object[]{this.LIZ});
    }
}
