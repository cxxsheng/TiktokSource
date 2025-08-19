package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02uv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C783002uv {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("VosScene:%s", this.LIZ);
    }

    public C783002uv(String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.LIZ = name;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C783002uv)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C783002uv) obj).LIZ}, new Object[]{this.LIZ});
    }
}
