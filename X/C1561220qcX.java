package X;

import android.text.TextUtils;
import com.lynx.tasm.provider.LynxResourceCallback;
import com.lynx.tasm.provider.LynxResourceProvider;
import com.lynx.tasm.provider.LynxResourceRequest;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qcX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1561220qcX extends LynxResourceProvider<Object, byte[]> {
    public final InterfaceC1574630qyA a;

    public C1561220qcX(InterfaceC1574630qyA resourceLoader) {
        Intrinsics.checkNotNullParameter(resourceLoader, "resourceLoader");
        this.a = resourceLoader;
    }

    @Override // com.lynx.tasm.provider.LynxResourceProvider
    public final void request(LynxResourceRequest<Object> request, LynxResourceCallback<byte[]> callback) {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(callback, "callback");
        String url = request.getUrl();
        if ((!TextUtils.isEmpty(url)) && url != null) {
            this.a.LIZJ(new C1561210qcW(callback), url);
        }
    }
}
