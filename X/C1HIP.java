package X;

import com.bytedance.bdp.serviceapi.hostimpl.businessmethod.IHostBusinessMethodExecutor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1HIP, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1HIP implements InterfaceC1459660nyj {
    public final /* synthetic */ IHostBusinessMethodExecutor.IHostBusinessMethodCallback LIZ;
    public final /* synthetic */ C1HIM LIZIZ;

    @Override // X.InterfaceC1459660nyj
    public final void LIZ(C1459990nzG result) {
        Intrinsics.checkNotNullParameter(result, "result");
        IHostBusinessMethodExecutor.IHostBusinessMethodCallback iHostBusinessMethodCallback = this.LIZ;
        if (iHostBusinessMethodCallback != null) {
            this.LIZIZ.getClass();
            iHostBusinessMethodCallback.onResponse(C1HIM.LIZIZ(result));
        }
    }

    public C1HIP(IHostBusinessMethodExecutor.IHostBusinessMethodCallback iHostBusinessMethodCallback, C1HIM c1him) {
        this.LIZ = iHostBusinessMethodCallback;
        this.LIZIZ = c1him;
    }
}
