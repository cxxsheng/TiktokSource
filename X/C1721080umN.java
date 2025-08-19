package X;

import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0umN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721080umN implements InterfaceC1709380uTV {
    public final InterfaceC1728110uxi a;
    public final String b;

    public final Object[] LIZ() {
        return new Object[]{this.a, this.b};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C1721080umN) {
            return CheckNpe.checkEqual(((C1721080umN) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ContinuesChatConfig:%s,%s", LIZ());
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a.LJI();
    }

    public C1721080umN(InterfaceC1728110uxi ripsContext, String showLocation) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        Intrinsics.checkNotNullParameter(showLocation, "showLocation");
        this.a = ripsContext;
        this.b = showLocation;
    }
}
