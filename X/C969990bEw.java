package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bEw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C969990bEw implements InterfaceC970000bEx {
    public final C1993807kj LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("IAigcCoreRet$EnhanceApplyResourceRet:%s", this.LIZ);
    }

    public C969990bEw(C1993807kj result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.LIZ = result;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C969990bEw)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C969990bEw) obj).LIZ}, new Object[]{this.LIZ});
    }
}
