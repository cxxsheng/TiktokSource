package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17Za, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21091917Za extends AbstractC21092117Zc {
    public final C17RU LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SharerStatus$Created:%s", this.LIZ);
    }

    public C21091917Za(C17RU sharer) {
        Intrinsics.checkNotNullParameter(sharer, "sharer");
        this.LIZ = sharer;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21091917Za)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C21091917Za) obj).LIZ}, new Object[]{this.LIZ});
    }
}
