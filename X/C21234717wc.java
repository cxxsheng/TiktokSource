package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17wc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21234717wc extends AbstractC21235217wh {
    public final Class<? extends InterfaceC1530005s7> LIZ;

    public final int hashCode() {
        return Objects.hash(this.LIZ);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ServiceContext$ScopeInterface:%s", this.LIZ);
    }

    public C21234717wc(Class<? extends InterfaceC1530005s7> scopeCls) {
        Intrinsics.checkNotNullParameter(scopeCls, "scopeCls");
        this.LIZ = scopeCls;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21234717wc)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C21234717wc) obj).LIZ}, new Object[]{this.LIZ});
    }
}
