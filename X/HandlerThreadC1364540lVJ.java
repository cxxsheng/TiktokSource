package X;

import android.os.Handler;
import android.os.Message;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitHandlerThread;
import com.ss.android.ugc.bytex.async.stack.delegate.idelegate.IContextGetter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0lVJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class HandlerThreadC1364540lVJ extends TransmitHandlerThread implements Handler.Callback {
    public static final /* synthetic */ int f = 0;
    public CallbackRunnable _d_p;
    public boolean b;
    public int c;
    public InterfaceC1364530lVI d;
    public TransmitHandler e;

    public HandlerThreadC1364540lVJ() {
        super("ImageVideoGenerator");
    }

    public final void LIZLLL() {
        TransmitHandler transmitHandler = this.e;
        if (transmitHandler != null && this.b) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
            transmitHandler.sendMessageDelayed(transmitHandler.obtainMessage(), 33L);
        }
    }

    @Override // android.os.HandlerThread
    public final void onLooperPrepared() {
        try {
            StackCarrier.replay((IContextGetter) this);
            super.onLooperPrepared();
            TransmitHandler transmitHandler = new TransmitHandler(getLooper(), this);
            QmiHandler.setName2(transmitHandler, "ImageFrameHandler_com_ss_android_ugc_aweme_dsp_playpage_playerview_pictures_ImageFrameHandler_fork_by_async_onLooperPrepared_mHandler");
            this.e = transmitHandler;
            this.b = true;
            LIZLLL();
        } finally {
            StackCarrier.restore((IContextGetter) this);
        }
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message msg) {
        try {
            StackCarrier.replay(msg);
            Intrinsics.checkNotNullParameter(msg, "msg");
            int i = this.c;
            this.c = i + 1;
            C1364510lVG c1364510lVGLIZ = C1364520lVH.LIZ(i);
            InterfaceC1364530lVI interfaceC1364530lVI = this.d;
            if (interfaceC1364530lVI != null) {
                interfaceC1364530lVI.LIZ(c1364510lVGLIZ);
            }
            LIZLLL();
            StackCarrier.restore();
            return false;
        } catch (Throwable th) {
            StackCarrier.restore();
            throw th;
        }
    }

    public final void LJ(long j, boolean z) {
        int i = (int) (j * 0.03f);
        this.c = i;
        this.b = z;
        C1364510lVG c1364510lVGLIZ = C1364520lVH.LIZ(i);
        InterfaceC1364530lVI interfaceC1364530lVI = this.d;
        if (interfaceC1364530lVI != null) {
            interfaceC1364530lVI.LIZ(c1364510lVGLIZ);
        }
        LIZLLL();
    }
}
