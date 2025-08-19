package X;

import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dXQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class HandlerC1058330dXQ extends TransmitHandler {
    public final WeakReference<InterfaceC1052210dNY> r;

    public HandlerC1058330dXQ(InterfaceC1052210dNY panel) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        this.r = new WeakReference<>(panel);
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        InterfaceC1052210dNY interfaceC1052210dNY;
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            WeakReference<InterfaceC1052210dNY> weakReference = this.r;
            if (weakReference != null && (interfaceC1052210dNY = weakReference.get()) != null) {
                interfaceC1052210dNY.hide(null);
            }
        } finally {
            StackCarrier.restore();
        }
    }
}
