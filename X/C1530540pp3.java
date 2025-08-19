package X;

import com.bytedance.forest.model.Response;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0pp3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1530540pp3 {
    public final Response LIZ;
    public final boolean LIZIZ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, Boolean.valueOf(this.LIZIZ)};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1530540pp3) {
            return CheckNpe.checkEqual(((C1530540pp3) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PreloadResult:%s,%s", LIZ());
    }

    public C1530540pp3(Response response, boolean z) {
        this.LIZ = response;
        this.LIZIZ = z;
    }
}
