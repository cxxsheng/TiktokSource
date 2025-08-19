package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970010bEy implements InterfaceC970000bEx {
    public final C1375870lna LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IAigcCoreRet$EraseRet:%s", this.LIZ);
    }

    public C970010bEy(C1375870lna result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970010bEy)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C970010bEy) obj).LIZ}, new Object[]{this.LIZ});
    }
}
