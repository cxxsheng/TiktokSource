package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05Zg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1415705Zg {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("OpenPublicScreenConfigEvent:%s", this.LIZ);
    }

    public C1415705Zg(String source) {
        Intrinsics.checkNotNullParameter(source, "source");
        this.LIZ = source;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1415705Zg)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1415705Zg) obj).LIZ}, new Object[]{this.LIZ});
    }
}
