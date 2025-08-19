package X;

import com.ss.android.ugc.aweme.api.popview.IDynamicPopViewHandler;
import com.ss.android.ugc.aweme.homepage.popview.task.lynxpop.AbsLynxDynamicPopViewTask;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1CkW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2243371CkW extends AbsLynxDynamicPopViewTask implements InterfaceC856540Xc9 {
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2243371CkW(C2243471Ckg config, C2243451Cke registryMsg, IDynamicPopViewHandler iDynamicPopViewHandler) {
        super(config, registryMsg, iDynamicPopViewHandler);
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(registryMsg, "registryMsg");
    }
}
