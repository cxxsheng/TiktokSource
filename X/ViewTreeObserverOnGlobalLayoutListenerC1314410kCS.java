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
import android.view.Window;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1314410kCS extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Context a;
    public final int b;
    public int c;
    public boolean d;
    public final Rect e;
    public final HandlerC1314420kCT f;
    public InterfaceC1314430kCU g;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        Message messageObtainMessage = obtainMessage(1000);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        QmiHandler.removeMessages2(this.f, 1000);
        sendMessageDelayed(messageObtainMessage, 40L);
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1314410kCS(Context context, final View anchorView) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = 6;
        this.e = new Rect();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0kCT
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:21:0x0078  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r9) {
                /*
                    r8 = this;
                    java.lang.String r0 = "msg"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    X.0kCS r5 = r8.r
                    android.content.Context r0 = r5.a
                    int r7 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
                    android.view.View r1 = r5.getContentView()
                    android.graphics.Rect r0 = r5.e
                    com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(r1, r0)
                    android.graphics.Rect r0 = r5.e
                    int r1 = r0.bottom
                    int r0 = r5.c
                    if (r1 <= r0) goto L20
                    r5.c = r1
                L20:
                    com.ss.android.ugc.aweme.pad_api.common.IPadCommonService r0 = com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl.LIZJ()
                    boolean r0 = r0.isInPadLandscapeMode()
                    if (r0 == 0) goto L32
                    android.content.Context r0 = r5.a
                    int r0 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
                    r5.c = r0
                L32:
                    int r6 = r5.c
                    android.graphics.Rect r0 = r5.e
                    int r0 = r0.bottom
                    int r6 = r6 - r0
                    java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "keyboardHeight:"
                    r1.append(r0)
                    r1.append(r6)
                    java.lang.String r2 = com.bytedance.memoryx.StringBuilderCache.release(r1)
                    r1 = 4
                    java.lang.String r0 = "TAGKeyBoardObserve"
                    com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r1, r0, r2)
                    int r0 = r5.b
                    int r7 = r7 / r0
                    r4 = 0
                    r3 = 1
                    if (r6 <= r7) goto L92
                    r2 = 1
                L57:
                    android.content.Context r0 = r5.a
                    boolean r0 = r0 instanceof android.app.Activity
                    if (r0 == 0) goto L78
                    com.bytedance.ies.ugc.appcontext.AppMonitor r1 = com.bytedance.ies.ugc.appcontext.AppMonitor.INSTANCE
                    android.app.Activity r0 = r1.getCurrentActivity()
                    if (r0 == 0) goto L78
                    android.app.Activity r1 = r1.getCurrentActivity()
                    android.content.Context r0 = r5.a
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 != 0) goto L78
                    boolean r0 = r5.d
                    if (r0 == 0) goto L77
                    if (r2 == 0) goto L84
                L77:
                    return
                L78:
                    if (r2 == 0) goto L84
                    r5.d = r3
                    X.0kCU r0 = r5.g
                    if (r0 == 0) goto L77
                    r0.onOpened(r6)
                    return
                L84:
                    boolean r0 = r5.d
                    if (r0 == 0) goto L77
                    r5.d = r4
                    X.0kCU r0 = r5.g
                    if (r0 == 0) goto L77
                    r0.onClosed()
                    return
                L92:
                    r2 = 0
                    goto L57
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC1314420kCT.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardObservePopupWindow_<init>");
        this.f = (HandlerC1314420kCT) transmitHandler;
        View view = new View(context);
        setContentView(view);
        setWidth(0);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(0));
        setSoftInputMode(16);
        setInputMethodMode(1);
        setWindowLayoutType(1003);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this);
        TimonTransmit.android_view_View_post(anchorView, new Runnable() { // from class: X.0kCR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                int screenHeight;
                Activity currentActivity;
                Window window;
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this.a, anchorView, 0, 0, 0);
                ViewTreeObserverOnGlobalLayoutListenerC1314410kCS viewTreeObserverOnGlobalLayoutListenerC1314410kCS = this.a;
                Context context2 = viewTreeObserverOnGlobalLayoutListenerC1314410kCS.a;
                if (context2 instanceof Activity) {
                    Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.app.Activity");
                    screenHeight = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context2).getWindow()), R.id.content).getHeight();
                } else {
                    AppMonitor appMonitor = AppMonitor.INSTANCE;
                    if (appMonitor.getCurrentActivity() != null && (currentActivity = appMonitor.getCurrentActivity()) != null && (window = currentActivity.getWindow()) != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content)) != null) {
                        screenHeight = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
                    } else {
                        screenHeight = UIUtils.getScreenHeight(this.a.a);
                    }
                }
                viewTreeObserverOnGlobalLayoutListenerC1314410kCS.c = screenHeight;
            }
        });
    }
}
