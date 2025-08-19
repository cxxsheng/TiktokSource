package X;

import com.bytedance.retrofit2.client.Header;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.List;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LSO, reason: invalid class name */
/* loaded from: classes6.dex */
public final class C0LSO<T> extends C0LSQ<T> {
    public final Exception LIZ;
    public List<Header> LIZIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("Result$Error:%s", this.LIZ);
    }

    public C0LSO(Exception exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        this.LIZ = exception;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0LSO)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C0LSO) obj).LIZ}, new Object[]{this.LIZ});
    }
}
