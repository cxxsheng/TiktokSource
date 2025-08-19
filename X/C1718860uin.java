package X;

import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uin, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1718860uin implements InterfaceC1709380uTV {
    public final String a;
    public final InterfaceC1728110uxi b;

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.b.LJI();
    }

    public C1718860uin(InterfaceC1728110uxi ripsContext, String str) {
        Intrinsics.checkNotNullParameter(ripsContext, "ripsContext");
        this.a = str;
        this.b = ripsContext;
    }
}
