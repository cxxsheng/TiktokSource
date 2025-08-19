package X;

import Y.AObjectS114S0000000_20;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XGd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C850040XGd {
    public final Function1<Integer, Integer> LIZ;

    public C850040XGd() {
        this(0);
    }

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("EzListConcatConfig:%s", this.LIZ);
    }

    public /* synthetic */ C850040XGd(int i) {
        this(new AObjectS114S0000000_20(1));
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C850040XGd(Function1<? super Integer, Integer> globalToLocalPosition) {
        Intrinsics.checkNotNullParameter(globalToLocalPosition, "globalToLocalPosition");
        this.LIZ = globalToLocalPosition;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C850040XGd)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C850040XGd) obj).LIZ}, new Object[]{this.LIZ});
    }
}
