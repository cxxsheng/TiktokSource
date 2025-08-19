package X;

import com.lynx.tasm.provider.LynxResCallback;
import com.lynx.tasm.provider.LynxResRequest;
import com.lynx.tasm.provider.ResProvider;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qsR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571080qsR implements ResProvider {
    public final InterfaceC1574630qyA a;

    public C1571080qsR(InterfaceC1574630qyA resourceLoader) {
        Intrinsics.checkNotNullParameter(resourceLoader, "resourceLoader");
        this.a = resourceLoader;
    }

    @Override // com.lynx.tasm.provider.ResProvider
    public final void request(LynxResRequest requestParams, LynxResCallback lynxResCallback) {
        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
        String url = requestParams.getUrl();
        if (url != null && url.length() > 0) {
            this.a.LIZJ(new C1571070qsQ(lynxResCallback), url);
        }
    }
}
