package X;

import android.net.Uri;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.tasm.component.DynamicComponentFetcher;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qxv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574480qxv implements DynamicComponentFetcher {
    public InterfaceC1574630qyA a;
    public final Map<String, C1574560qy3> b;
    public final boolean c;

    public C1574480qxv(InterfaceC1574630qyA resourceLoader) {
        Intrinsics.checkNotNullParameter(resourceLoader, "resourceLoader");
        this.a = resourceLoader;
        this.b = null;
        this.c = false;
    }

    @Override // com.lynx.tasm.component.DynamicComponentFetcher
    public final void loadDynamicComponent(String str, DynamicComponentFetcher.LoadedHandler loadedHandler) {
        Uri uri;
        if (str != null && (uri = Uri.parse(str)) != null) {
            TransmitHandler transmitHandler = new TransmitHandler();
            QmiHandler.setName2(transmitHandler, "LokiDynamicComponentFetcher_loadDynamicComponent_currentThreadHandler");
            ThreadMethodProxy.start(new TransmitThread(new RunnableC1574500qxx(this, uri, str, transmitHandler, loadedHandler)));
        }
    }
}
