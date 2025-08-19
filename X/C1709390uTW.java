package X;

import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uTW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1709390uTW implements InterfaceC1709380uTV {
    public final InterfaceC1728110uxi a;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a.LJI();
    }

    public final int hashCode() {
        return Objects.hash(this.a);
    }

    public final String toString() {
        return CheckNpe.toStringFormat("BottomMsgPublishConfig:%s", this.a);
    }

    public C1709390uTW(InterfaceC1728110uxi ripsContext) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.a = ripsContext;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1709390uTW)) {
            return false;
        }
        return CheckNpe.checkEqual(new Object[]{((C1709390uTW) obj).a}, new Object[]{this.a});
    }
}
