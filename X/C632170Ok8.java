package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ok8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C632170Ok8 extends AbstractC632180Ok9 {
    public final InterfaceC1710680uVb LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Result1$Instance:%s", this.LIZ);
    }

    public C632170Ok8(InterfaceC1710680uVb holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.LIZ = holder;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C632170Ok8)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C632170Ok8) obj).LIZ}, new Object[]{this.LIZ});
    }
}
