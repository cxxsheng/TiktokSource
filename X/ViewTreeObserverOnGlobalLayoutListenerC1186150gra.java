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
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.ies.uikit.statusbar.StatusBarUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0gra, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1186150gra extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Context a;
    public final View b;
    public final int c;
    public boolean d;
    public int e;
    public final Rect f;
    public final HandlerC1180420giL g;
    public InterfaceC1180430giM h;
    public final int i;

    public final void LIZIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getContentView().getViewTreeObserver(), this);
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0grb
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewTreeObserverOnGlobalLayoutListenerC1186150gra viewTreeObserverOnGlobalLayoutListenerC1186150gra = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC1186150gra, viewTreeObserverOnGlobalLayoutListenerC1186150gra.b, 0, 0, 0);
            }
        });
    }

    public final void LIZ() {
        Activity activity;
        this.e = 0;
        this.d = false;
        QmiHandler.removeMessages2(this.g, this.i);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getContentView().getViewTreeObserver(), this);
        Context context = this.a;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(getContentView(), this.f);
        int screenHeight = UIUtils.getScreenHeight(this.a);
        int statusBarHeight = StatusBarUtils.getStatusBarHeight(this.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onGlobalLayout: rect.bottom=");
        sb.append(this.f.bottom);
        sb.append(", screenHeight=");
        sb.append(screenHeight);
        sb.append(", statusBarHeight=");
        sb.append(statusBarHeight);
        StringBuilderCache.release(sb);
        if (SettingsManager.getInstance().getBooleanValue("fix_keyboard_height_bug_switch", true)) {
            screenHeight += statusBarHeight;
        }
        int i = this.f.bottom;
        if (i > screenHeight) {
            screenHeight = i;
        }
        int i2 = screenHeight - i;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("onGlobalLayout: keyboardHeight=");
        sb2.append(i2);
        StringBuilderCache.release(sb2);
        if (i2 > screenHeight * 0.62d) {
            return;
        }
        if (i2 > screenHeight / this.c) {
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
        sb3.append(i2);
        StringBuilderCache.release(sb3);
        if (SettingsManager.getInstance().getBooleanValue("fix_keyboard_height_bug_switch", true) && Math.abs(this.e - i2) <= 250) {
            return;
        }
        if (z) {
            this.d = true;
            if (this.e != i2) {
                this.e = i2;
                Message messageObtainMessage = obtainMessage(this.i);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                messageObtainMessage.arg1 = i2;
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
        InterfaceC1180430giM interfaceC1180430giM = this.h;
        if (interfaceC1180430giM == null) {
            return;
        }
        interfaceC1180430giM.onClosed();
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1186150gra(Context context, View anchorView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = anchorView;
        this.c = 6;
        this.f = new Rect();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0giL
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    InterfaceC1180430giM interfaceC1180430giM = this.r.h;
                    if (interfaceC1180430giM != null) {
                        interfaceC1180430giM.onOpened(msg.arg1);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardFakePopupWindow_<init>");
        this.g = (HandlerC1180420giL) transmitHandler;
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
