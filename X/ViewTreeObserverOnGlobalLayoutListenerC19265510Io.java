package X;

import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10Io, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC19265510Io extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final View a;
    public final int b;
    public int c;
    public boolean d;
    public int e;
    public final Rect f;
    public final HandlerC19265610Ip g;
    public InterfaceC19255310Eq h;
    public final int i;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(getContentView(), this.f);
        if (this.c == 0) {
            Rect rect = new Rect();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.a, rect);
            this.c = Math.max(this.f.bottom, rect.bottom);
        }
        int i = this.c;
        int i2 = this.f.bottom;
        int i3 = i - i2;
        if (i2 < 50) {
            return;
        }
        if (i3 > i / this.b) {
            this.d = true;
            if (this.e != i3) {
                this.e = i3;
                Message messageObtainMessage = obtainMessage(this.i);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                messageObtainMessage.arg1 = i3;
                QmiHandler.removeMessages2(this.g, this.i);
                sendMessageDelayed(messageObtainMessage, 0L);
                return;
            }
            return;
        }
        if (!this.d) {
            return;
        }
        this.d = false;
        this.e = 0;
        InterfaceC19255310Eq interfaceC19255310Eq = this.h;
        if (interfaceC19255310Eq == null) {
            return;
        }
        interfaceC19255310Eq.onClosed();
    }

    public ViewTreeObserverOnGlobalLayoutListenerC19265510Io(Context context, View anchorView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = anchorView;
        this.b = 6;
        this.f = new Rect();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.10Ip
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    InterfaceC19255310Eq interfaceC19255310Eq = this.r.h;
                    if (interfaceC19255310Eq != null) {
                        interfaceC19255310Eq.onOpened(msg.arg1);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardFakePopupWindow_<init>");
        this.g = (HandlerC19265610Ip) transmitHandler;
        this.i = 1;
        setContentView(new View(context));
        setWidth(0);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(0));
        setSoftInputMode(16);
        setInputMethodMode(1);
        setWindowLayoutType(1003);
    }
}
