package X;

import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.List;
import java.util.concurrent.Executor;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0xyH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843780xyH<T> {
    public final InterfaceC1843760xyF LIZ;
    public final C1843820xyL<T> LIZIZ;
    public final Executor LIZJ;
    public int LIZLLL;
    public List<? extends T> LJ;

    public final int LIZ() {
        List<? extends T> list = this.LJ;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public C1843780xyH(C0DXD mUpdateCallback, C1843820xyL mConfig) {
        Intrinsics.checkNotNullParameter(mUpdateCallback, "mUpdateCallback");
        Intrinsics.checkNotNullParameter(mConfig, "mConfig");
        this.LIZ = mUpdateCallback;
        this.LIZIZ = mConfig;
        Executor executor = mConfig.LIZJ;
        this.LIZJ = executor == null ? new Executor() { // from class: X.07oc
            public final TransmitHandler a;

            {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "AsyncListDiffer$MainThreadExecutor_<init>_handler");
                this.a = transmitHandler;
            }

            @Override // java.util.concurrent.Executor
            public final void execute(Runnable command) {
                Intrinsics.checkNotNullParameter(command, "command");
                this.a.post(command);
            }
        } : executor;
    }
}
