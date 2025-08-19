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
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.utils.StatusBarUtil;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0grc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1186170grc extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Context a;
    public final View b;
    public final int c;
    public boolean d;
    public int e;
    public final Rect f;
    public final HandlerC1186180grd g;
    public InterfaceC1186190gre h;
    public final int i;
    public Integer j;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int iAbs;
        boolean z;
        int screenHeight = UIUtils.getScreenHeight(this.a);
        int measuredHeight = getContentView().getMeasuredHeight();
        if (this.j == null && screenHeight - measuredHeight < screenHeight / this.c) {
            this.j = Integer.valueOf(measuredHeight);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(getContentView(), this.f);
        int statusBarHeight = StatusBarUtil.getStatusBarHeight();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGlobalLayout: rect.bottom=");
        sb.append(this.f.bottom);
        sb.append(", screenHeight=");
        sb.append(screenHeight);
        sb.append(", statusBarHeight=");
        sb.append(statusBarHeight);
        StringBuilderCache.release(sb);
        int i = screenHeight + statusBarHeight;
        int i2 = this.f.bottom;
        if (i2 > i) {
            i = i2;
        }
        Integer num = this.j;
        if (num != null) {
            iAbs = Math.abs(num.intValue() - measuredHeight);
        } else {
            iAbs = i - i2;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onGlobalLayout: keyboardHeight=");
        sb2.append(iAbs);
        StringBuilderCache.release(sb2);
        if (iAbs > i * 0.62d) {
            return;
        }
        if (iAbs > i / this.c) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(AppMonitor.INSTANCE.getCurrentActivity(), this.a) && (!this.d || z)) {
            return;
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("onGlobalLayout: visible=");
        sb3.append(z);
        sb3.append(", lastKeyboardHeight=");
        sb3.append(this.e);
        sb3.append(", keyboardHeight=");
        sb3.append(iAbs);
        StringBuilderCache.release(sb3);
        if (Math.abs(this.e - iAbs) <= 250) {
            return;
        }
        if (z) {
            this.d = true;
            if (this.e != iAbs) {
                this.e = iAbs;
                Message messageObtainMessage = obtainMessage(this.i);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                messageObtainMessage.arg1 = iAbs;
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
        InterfaceC1186190gre interfaceC1186190gre = this.h;
        if (interfaceC1186190gre == null) {
            return;
        }
        interfaceC1186190gre.onClosed();
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1186170grc(Context context, View anchorView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = anchorView;
        this.c = 6;
        this.f = new Rect();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0grd
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    InterfaceC1186190gre interfaceC1186190gre = this.r.h;
                    if (interfaceC1186190gre != null) {
                        interfaceC1186190gre.onOpened(msg.arg1);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardFakePopupWindow_<init>");
        this.g = (HandlerC1186180grd) transmitHandler;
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
