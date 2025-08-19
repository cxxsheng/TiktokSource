package X;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.PopupWindow;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.utils.ScreenUtils;
import com.ss.android.ugc.aweme.comment.experiment.CommentMiFoldKeyboardHeightFixSettings;
import com.ss.android.ugc.aweme.comment.experiment.CommentMiuiKeyboardHeightFixSettings;
import com.ss.android.ugc.aweme.experiment.CommentFixKeyboardLeakMemorySettings;
import com.ss.android.ugc.aweme.pad_api.fold.IFoldCommonServiceDelegate;
import com.ss.android.ugc.aweme.pad_impl.common.PadCommonServiceImpl;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import t.TimonTransmit;

/* renamed from: X.0dYr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1059220dYr extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Context a;
    public final View b;
    public final int c;
    public int d;
    public boolean e;
    public int f;
    public final boolean g;
    public final Rect h;
    public final HandlerC1059070dYc i;
    public InterfaceC1059090dYe j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f2867m;
    public final boolean n;
    public int o;
    public final int p;
    public int q;
    public RunnableC1058620dXt r;

    /* JADX WARN: Type inference failed for: r1v2, types: [X.0dXt, java.lang.Runnable] */
    public final void LIZ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getContentView().getViewTreeObserver(), this);
        if (CommentFixKeyboardLeakMemorySettings.LIZ()) {
            TimonTransmit.android_view_View_removeCallbacks(this.b, this.r);
            ?? r1 = new Runnable() { // from class: X.0dXt
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1053000dOp.LJI("KeyboardPopupWindow#show");
                    ViewTreeObserverOnGlobalLayoutListenerC1059220dYr viewTreeObserverOnGlobalLayoutListenerC1059220dYr = this.a;
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC1059220dYr, viewTreeObserverOnGlobalLayoutListenerC1059220dYr.b, 0, 0, 0);
                }
            };
            TimonTransmit.android_view_View_post(this.b, r1);
            this.r = r1;
            return;
        }
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.0dXv
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1053000dOp.LJI("KeyboardPopupWindow#show");
                ViewTreeObserverOnGlobalLayoutListenerC1059220dYr viewTreeObserverOnGlobalLayoutListenerC1059220dYr = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC1059220dYr, viewTreeObserverOnGlobalLayoutListenerC1059220dYr.b, 0, 0, 0);
            }
        });
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int measuredHeight;
        boolean z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(getContentView(), this.h);
        if (this.g) {
            this.d = UIUtils.getScreenHeight(this.a);
        }
        if ((this.l || this.n) && this.q != UIUtils.getScreenHeight(this.a)) {
            this.q = UIUtils.getScreenHeight(this.a);
            this.d = UIUtils.getScreenHeight(this.a);
        } else if (this.f2867m) {
            this.d = ScreenUtils.getScreenHeight(this.a) - ScreenUtils.getNavigationBarHeight();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("KeyboardPopupWindow#layout: rectBottom=");
        sb.append(this.h.bottom);
        sb.append(", scrHeight=");
        sb.append(this.d);
        sb.append(", meaHeight=");
        sb.append(getContentView().getMeasuredHeight() + ScreenUtils.getStatusBarHeight());
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (this.k && ((Number) CommentMiuiKeyboardHeightFixSettings.LIZ.getValue()).intValue() != 1 && (!((Boolean) CommentMiFoldKeyboardHeightFixSettings.LIZ.getValue()).booleanValue() || !this.l)) {
            measuredHeight = getContentView().getMeasuredHeight() + ScreenUtils.getStatusBarHeight();
        } else {
            measuredHeight = this.h.bottom;
        }
        int i = this.d;
        if (measuredHeight > i) {
            if (this.k) {
                this.o = measuredHeight - i;
            }
            this.d = measuredHeight;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KeyboardPopupWindow#scrHeight=rectBottom=");
            sb2.append(this.d);
            C1053000dOp.LJI(StringBuilderCache.release(sb2));
        }
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("FullEditPage: rect.bottom ");
        sb3.append(this.h.bottom);
        sb3.append(", screenH=");
        sb3.append(this.d);
        sb3.append(", realH=");
        sb3.append(measuredHeight);
        C1053000dOp.LJI(StringBuilderCache.release(sb3));
        int i2 = this.d;
        int i3 = i2 - measuredHeight;
        if (i3 > i2 * 0.62d && (!this.g || this.a.getResources().getConfiguration().orientation != 2)) {
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("KeyboardPopupWindow#return: kbHeight=");
            sb4.append(i3);
            sb4.append(", scrHeight=");
            sb4.append(this.d);
            C1053000dOp.LJI(StringBuilderCache.release(sb4));
            return;
        }
        if (i3 > this.d / this.c) {
            z = true;
        } else {
            z = false;
        }
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("KeyboardPopupWindow#visible=");
        sb5.append(z);
        sb5.append(", kbHeight=");
        sb5.append(i3);
        C1053000dOp.LJI(StringBuilderCache.release(sb5));
        if (!Intrinsics.areEqual(AppMonitor.INSTANCE.getCurrentActivity(), this.a) && (!this.e || z)) {
            StringBuilder sb6 = StringBuilderCache.get();
            sb6.append("KeyboardPopupWindow#return: isOpened=");
            sb6.append(this.e);
            sb6.append(", visible=");
            sb6.append(z);
            C1053000dOp.LJI(StringBuilderCache.release(sb6));
            return;
        }
        if (this.g) {
            if (this.q != UIUtils.getScreenHeight(this.a) && i3 == 0 && this.e) {
                return;
            } else {
                this.q = UIUtils.getScreenHeight(this.a);
            }
        }
        if (z) {
            this.e = true;
            if (this.f != i3) {
                this.f = i3;
                if (this.k && this.o > 650 && this.d > 2950) {
                    Message messageObtainMessage = obtainMessage(this.p);
                    Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
                    messageObtainMessage.arg1 = (int) (i3 * 0.75f);
                    QmiHandler.removeMessages2(this.i, this.p);
                    sendMessage(messageObtainMessage);
                    return;
                }
                Message messageObtainMessage2 = obtainMessage(this.p);
                Intrinsics.checkNotNullExpressionValue(messageObtainMessage2, "obtainMessage(...)");
                messageObtainMessage2.arg1 = i3;
                QmiHandler.removeMessages2(this.i, this.p);
                sendMessage(messageObtainMessage2);
                return;
            }
            return;
        }
        if (!this.e) {
            return;
        }
        this.e = false;
        this.f = 0;
        InterfaceC1059090dYe interfaceC1059090dYe = this.j;
        if (interfaceC1059090dYe == null) {
            return;
        }
        interfaceC1059090dYe.onClosed();
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1059220dYr(Context context, View anchorView) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        int screenHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = anchorView;
        this.c = 6;
        this.d = UIUtils.getScreenHeight(context);
        this.g = PadCommonServiceImpl.LIZJ().isPad();
        this.h = new Rect();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0dYc
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    InterfaceC1059090dYe interfaceC1059090dYe = this.r.j;
                    if (interfaceC1059090dYe != null) {
                        interfaceC1059090dYe.onOpened(msg.arg1);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardDetectPopupWindow_<init>");
        this.i = (HandlerC1059070dYc) transmitHandler;
        if (!DeviceUtils.isMiui() && !RomUtils.isMiuiRom()) {
            z = false;
        } else {
            z = true;
        }
        this.k = z;
        if (DeviceUtils.isMiui() && IFoldCommonServiceDelegate.INSTANCE.isFoldDevice()) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l = z2;
        if (DeviceUtils.isOppo() && StringsKt__StringsJVMKt.equals("OP4E75L1", Build.DEVICE, true)) {
            z3 = true;
        } else {
            z3 = false;
        }
        this.f2867m = z3;
        if (DeviceUtils.isHuawei() && StringsKt__StringsJVMKt.equals("GRL-AL10", Build.MODEL, true)) {
            z4 = true;
        } else {
            z4 = false;
        }
        this.n = z4;
        this.p = 1;
        this.q = -1;
        setContentView(new View(context));
        setWidth(0);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(0));
        setSoftInputMode(16);
        setInputMethodMode(1);
        int i = Build.VERSION.SDK_INT;
        setWindowLayoutType(1003);
        if (i == 31 && z) {
            if (context instanceof Activity) {
                Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
                screenHeight = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(((Activity) context).getWindow()), R.id.content).getHeight();
            } else {
                AppMonitor appMonitor = AppMonitor.INSTANCE;
                if (appMonitor.getCurrentActivity() != null) {
                    Activity currentActivity = appMonitor.getCurrentActivity();
                    Intrinsics.checkNotNull(currentActivity);
                    screenHeight = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow()), R.id.content).getHeight();
                } else {
                    screenHeight = UIUtils.getScreenHeight(context);
                }
            }
            this.d = screenHeight;
        }
    }
}
