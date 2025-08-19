package X;

import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yDa, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1853270yDa implements C18NZ, InterfaceC1850980y9t {
    public final InterfaceC1850980y9t a;

    @Override // X.C18NZ
    public final void LJJLL(boolean z) {
        this.a.LJJLL(z);
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("PersonalRecommendStatusListenerProxyKt$unwrap$Internal:%s", this.a);
    }

    public C1853270yDa(InterfaceC1850980y9t real) {
        Intrinsics.checkNotNullParameter(real, "real");
        this.a = real;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1853270yDa)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1853270yDa) obj).a}, new Object[]{this.a});
    }
}
