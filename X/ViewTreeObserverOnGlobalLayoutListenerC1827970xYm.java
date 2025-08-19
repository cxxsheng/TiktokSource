package X;

import android.R;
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
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0xYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1827970xYm extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Context a;
    public final int b;
    public int c;
    public boolean d;
    public final Rect e;
    public final HandlerC1827940xYj f;
    public final int g;
    public InterfaceC1827950xYk h;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Message messageObtainMessage = obtainMessage(this.g);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        QmiHandler.removeMessages2(this.f, this.g);
        sendMessageDelayed(messageObtainMessage, 50L);
        InterfaceC1827950xYk interfaceC1827950xYk = this.h;
        if (interfaceC1827950xYk != null) {
            interfaceC1827950xYk.LIZ();
        }
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1827970xYm(Context context, final View anchorView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        View view = new View(context);
        setContentView(view);
        setWidth(0);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(0));
        setSoftInputMode(16);
        setInputMethodMode(1);
        setWindowLayoutType(1003);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this);
        TimonTransmit.android_view_View_post(anchorView, new Runnable() { // from class: X.0xYA
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int screenHeight;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.a, anchorView, 0, 0, 0);
                ViewTreeObserverOnGlobalLayoutListenerC1827970xYm viewTreeObserverOnGlobalLayoutListenerC1827970xYm = this.a;
                Context context2 = viewTreeObserverOnGlobalLayoutListenerC1827970xYm.a;
                if (context2 instanceof Activity) {
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    screenHeight = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context2).getWindow()), R.id.content).getHeight();
                } else {
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    if (appMonitor.getCurrentActivity() != null) {
                        Activity currentActivity = appMonitor.getCurrentActivity();
                        Intrinsics.checkNotNull(currentActivity);
                        screenHeight = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow()), R.id.content).getHeight();
                    } else {
                        screenHeight = UIUtils.getScreenHeight(this.a.a);
                    }
                }
                viewTreeObserverOnGlobalLayoutListenerC1827970xYm.c = screenHeight;
            }
        });
        this.b = 6;
        this.e = new Rect();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0xYj
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            public final void LJI(Message msg) {
                boolean z;
                Intrinsics.checkNotNullParameter(msg, "msg");
                super.handleMessage(msg);
                ViewTreeObserverOnGlobalLayoutListenerC1827970xYm viewTreeObserverOnGlobalLayoutListenerC1827970xYm = this.r;
                int screenHeight = UIUtils.getScreenHeight(viewTreeObserverOnGlobalLayoutListenerC1827970xYm.a);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(viewTreeObserverOnGlobalLayoutListenerC1827970xYm.getContentView(), viewTreeObserverOnGlobalLayoutListenerC1827970xYm.e);
                int i = viewTreeObserverOnGlobalLayoutListenerC1827970xYm.e.bottom;
                if (i > viewTreeObserverOnGlobalLayoutListenerC1827970xYm.c) {
                    viewTreeObserverOnGlobalLayoutListenerC1827970xYm.c = i;
                }
                int i2 = viewTreeObserverOnGlobalLayoutListenerC1827970xYm.c - i;
                if (i2 > screenHeight / viewTreeObserverOnGlobalLayoutListenerC1827970xYm.b) {
                    z = true;
                } else {
                    z = false;
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("visible:");
                sb.append(z);
                sb.append(" = keyboardHeight:");
                sb.append(i2);
                sb.append(" > screenHeight:");
                sb.append(screenHeight);
                sb.append(" / range:");
                sb.append(viewTreeObserverOnGlobalLayoutListenerC1827970xYm.b);
                CrashlyticsWrapper.log(4, "KeyboardStatePopupWindow", StringBuilderCache.release(sb));
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (appMonitor.getCurrentActivity() != null && !Intrinsics.areEqual(appMonitor.getCurrentActivity(), viewTreeObserverOnGlobalLayoutListenerC1827970xYm.a)) {
                    if (!viewTreeObserverOnGlobalLayoutListenerC1827970xYm.d || z) {
                        return;
                    }
                } else if (z) {
                    viewTreeObserverOnGlobalLayoutListenerC1827970xYm.d = true;
                    InterfaceC1827950xYk interfaceC1827950xYk = viewTreeObserverOnGlobalLayoutListenerC1827970xYm.h;
                    if (interfaceC1827950xYk == null) {
                        return;
                    }
                    interfaceC1827950xYk.onOpened(i2);
                    return;
                }
                if (!viewTreeObserverOnGlobalLayoutListenerC1827970xYm.d) {
                    return;
                }
                viewTreeObserverOnGlobalLayoutListenerC1827970xYm.d = false;
                InterfaceC1827950xYk interfaceC1827950xYk2 = viewTreeObserverOnGlobalLayoutListenerC1827970xYm.h;
                if (interfaceC1827950xYk2 == null) {
                    return;
                }
                interfaceC1827950xYk2.onClosed();
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardStatePopupWindow_<init>");
        this.f = (HandlerC1827940xYj) transmitHandler;
        this.g = 1000;
    }
}
