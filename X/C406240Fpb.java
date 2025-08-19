package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Fpb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C406240Fpb {
    public final Function1<List<Pair<String, String>>, Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("InpaintingDownloadResourceOutput:%s", this.LIZ);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C406240Fpb(Function1<? super List<Pair<String, String>>, Unit> onResult) {
        Intrinsics.checkNotNullParameter(onResult, "onResult");
        this.LIZ = onResult;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C406240Fpb)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C406240Fpb) obj).LIZ}, new Object[]{this.LIZ});
    }
}
