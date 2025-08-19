package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lHL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1355880lHL {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("AIResourceRequestResult$GeckoResult:%s", this.LIZ);
    }

    public C1355880lHL(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        this.LIZ = filePath;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1355880lHL)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1355880lHL) obj).LIZ}, new Object[]{this.LIZ});
    }
}
