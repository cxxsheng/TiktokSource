package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bF0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970030bF0 implements InterfaceC970000bEx {
    public final C714460RtZ LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IAigcCoreRet$EraseUploadSourceRet:%s", this.LIZ);
    }

    public C970030bF0(C714460RtZ result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C970030bF0)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C970030bF0) obj).LIZ}, new Object[]{this.LIZ});
    }
}
