package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dQ8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1053810dQ8 extends AbstractC1056870dV4 {
    public final String LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PageStateEvent$OnDismiss:%s", this.LIZ);
    }

    public C1053810dQ8(String clickType) {
        Intrinsics.checkNotNullParameter(clickType, "clickType");
        this.LIZ = clickType;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1053810dQ8)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1053810dQ8) obj).LIZ}, new Object[]{this.LIZ});
    }
}
