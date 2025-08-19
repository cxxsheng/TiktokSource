package X;

import android.os.Looper;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.collection.WeakHandler;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SND, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SND {
    public final C0VK8 LIZ;
    public long LIZIZ;
    public int LIZJ;

    public C0SND(final WeakHandler.IHandler handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        WeakHandler weakHandler = new WeakHandler(handler, looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0VK8
            @Override // com.bytedance.common.utility.collection.WeakHandler, android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    this.getClass();
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(weakHandler, "FrameInterpolator_<init>");
        this.LIZ = (C0VK8) weakHandler;
    }
}
