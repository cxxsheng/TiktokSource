package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IQk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C470510IQk {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PushSearchCaptionEvent:%s", this.LIZ);
    }

    public C470510IQk(String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.LIZ = data;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C470510IQk)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C470510IQk) obj).LIZ}, new Object[]{this.LIZ});
    }
}
