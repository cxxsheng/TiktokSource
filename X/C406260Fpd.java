package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fpd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406260Fpd {
    public final Function1<String, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingCompressResourceOutput:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C406260Fpd(Function1<? super String, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = onResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C406260Fpd)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C406260Fpd) obj).LIZ}, new Object[]{this.LIZ});
    }
}
