package X;

import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import com.bytedance.im.core.utils.IHandle;
import com.ss.android.ugc.aweme.im.business.chat.feature.chatlist.refresh.base.FakeMainExecuteHandlerKt;
import com.ss.android.ugc.aweme.im.thread.ImHandler;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1714630uby {
    public final WeakReference<InterfaceC1714420ubd> LIZ;
    public final ImHandler LIZIZ;

    public C1714630uby(InterfaceC1714420ubd handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        Looper looper = ((HandlerThread) FakeMainExecuteHandlerKt.LIZ.getValue()).getLooper();
        Intrinsics.checkNotNullExpressionValue(looper, "getLooper(...)");
        this.LIZIZ = new ImHandler(looper, new IHandle() { // from class: X.0ubz
            @Override // com.bytedance.im.core.utils.IHandle
            public final void handleMsg(Message message) {
                this.a.LIZ(message, 0L);
            }
        }, false);
        this.LIZ = new WeakReference<>(handler);
    }

    public final void LIZ(Message message, long j) {
        InterfaceC1714420ubd interfaceC1714420ubd = this.LIZ.get();
        if (interfaceC1714420ubd != null && message != null) {
            int i = message.what;
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            Object obj = message.obj;
                            Intrinsics.checkNotNullExpressionValue(obj, "obj");
                            interfaceC1714420ubd.LIZ(obj);
                            return;
                        }
                        return;
                    }
                    Object obj2 = message.obj;
                    Intrinsics.checkNotNullExpressionValue(obj2, "obj");
                    interfaceC1714420ubd.LIZ(obj2);
                    this.LIZIZ.removeMessages(3);
                    return;
                }
                message.what = 3;
                this.LIZIZ.sendMessageDelayed(message, j);
                return;
            }
            message.what = 4;
            this.LIZIZ.sendMessageDelayed(message, 0L);
        }
    }
}
