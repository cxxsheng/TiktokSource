package X;

import com.ss.android.ugc.aweme.rips.InjectionAware;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0vT7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public class C1747580vT7 implements InterfaceC1738350vEE {
    public final InjectionAware a;

    public void LIZIZ() {
    }

    public void LIZJ() {
    }

    public void LIZLLL() {
    }

    @Override // X.InterfaceC1738350vEE
    public void onCreate() {
    }

    public void onDestroy() {
    }

    @Override // X.InterfaceC1738350vEE
    public final void onHidden(boolean z) {
    }

    @Override // com.ss.android.ugc.aweme.rips.DI
    public final InjectionAware getInjectionAware() {
        return this.a;
    }

    public C1747580vT7(InjectionAware injectAware) {
        Intrinsics.checkNotNullParameter(injectAware, "injectAware");
        this.a = injectAware;
    }
}
