package X;

import android.os.Handler;
import android.os.Message;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Ok5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C632140Ok5 {
    public static final TransmitHandler LIZ;

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), new Handler.Callback() { // from class: X.0Ok4
            @Override // android.os.Handler.Callback
            public final boolean handleMessage(Message msg) {
                Runnable runnable;
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    Object obj = msg.obj;
                    if ((obj instanceof Runnable) && (runnable = (Runnable) obj) != null) {
                        runnable.run();
                    }
                    StackCarrier.restore();
                    return true;
                } catch (Throwable th) {
                    StackCarrier.restore();
                    throw th;
                }
            }
        });
        QmiHandler.setName2(transmitHandler, "ProfileInflateCommitter_<clinit>_handler");
        LIZ = transmitHandler;
    }
}
