package X;

import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0X9O, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0X9O extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Context a;
    public final View b;
    public final int c;
    public int d;
    public boolean e;
    public int f;
    public final Rect g;
    public final C0X9P h;
    public C0X9Q i;
    public final int j;

    public final void LIZ() {
        Activity activity;
        this.f = 0;
        this.e = false;
        QmiHandler.removeMessages2(this.h, this.j);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getContentView().getViewTreeObserver(), this);
        Context context = this.a;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(getContentView(), this.g);
        if (this.d == 0) {
            Rect rect = new Rect();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.b, rect);
            this.d = Math.max(this.g.bottom, rect.bottom);
        }
        int i = this.d;
        int i2 = this.g.bottom;
        int i3 = i - i2;
        if (i2 < 50) {
            return;
        }
        if (i3 > i / this.c) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(AppMonitor.INSTANCE.getCurrentActivity(), this.a)) {
            if (!this.e || z) {
                return;
            }
        } else if (z) {
            this.e = true;
            if (this.f != i3) {
                this.f = i3;
                Message messageObtainMessage = obtainMessage(this.j);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                messageObtainMessage.arg1 = i3;
                QmiHandler.removeMessages2(this.h, this.j);
                sendMessageDelayed(messageObtainMessage, 0L);
                return;
            }
            return;
        }
        if (!this.e) {
            return;
        }
        this.e = false;
        this.f = 0;
        C0X9Q c0x9q = this.i;
        if (c0x9q == null) {
            return;
        }
        c0x9q.onClosed();
    }

    public C0X9O(Context context, View anchorView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = anchorView;
        this.c = 6;
        this.g = new Rect();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0X9P
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    C0X9Q c0x9q = this.r.i;
                    if (c0x9q != null) {
                        c0x9q.onOpened(msg.arg1);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardFakePopupWindow_<init>");
        this.h = (C0X9P) transmitHandler;
        this.j = 1;
        setContentView(new View(context));
        setWidth(0);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(0));
        setSoftInputMode(16);
        setInputMethodMode(1);
        setWindowLayoutType(1003);
    }
}
