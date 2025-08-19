package X;

import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VTv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C802640VTv implements C0VQK {
    public final C0VQK LIZ;

    @Override // X.C0VQK
    public final void onError(Integer num, String str) {
        this.LIZ.onError(num, str);
    }

    @Override // X.C0VQK
    public final void onSuccess() {
        TransmitHandler transmitHandler = new TransmitHandler();
        QmiHandler.setName2(transmitHandler, "PushSwitchAccountManager$SwitchPostWrapper_onSuccess");
        transmitHandler.post(new Runnable() { // from class: X.0VTx
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                this.a.LIZ.onSuccess();
            }
        });
    }

    public C802640VTv(C802620VTt origin) {
        Intrinsics.checkNotNullParameter(origin, "origin");
        this.LIZ = origin;
    }
}
