package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.04oF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1251204oF {
    public final Function0<Unit> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ScanTagActions:%s", this.LIZ);
    }

    public C1251204oF(Function0<Unit> onTagCLick) {
        Intrinsics.checkNotNullParameter(onTagCLick, "onTagCLick");
        this.LIZ = onTagCLick;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1251204oF)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1251204oF) obj).LIZ}, new Object[]{this.LIZ});
    }
}
