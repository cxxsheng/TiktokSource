package X;

import android.os.Message;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19Qu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class HandlerC21580119Qu extends TransmitHandler {
    public final InterfaceC21580219Qv r;

    public HandlerC21580119Qu(InterfaceC21580219Qv listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.r = listener;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            if (msg.what == 1) {
                this.r.LIZIZ();
            }
        } finally {
            StackCarrier.restore();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HandlerC21580119Qu(InterfaceC21580219Qv listener, TransmitHandler handler) {
        super(handler.getLooper());
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.r = listener;
    }
}
