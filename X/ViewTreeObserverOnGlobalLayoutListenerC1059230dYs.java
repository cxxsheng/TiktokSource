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
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0dYs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1059230dYs extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Context a;
    public final View b;
    public final int c;
    public int d;
    public boolean e;
    public int f;
    public final boolean g;
    public final Rect h;
    public final HandlerC1059060dYb i;
    public InterfaceC1059080dYd j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f2868m;
    public int n;
    public final int o;
    public int p;

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        int measuredHeight;
        boolean z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(getContentView(), this.h);
        if (this.g) {
            this.d = UIUtils.getScreenHeight(this.a);
        }
        if (this.l && this.p != UIUtils.getScreenHeight(this.a)) {
            this.p = UIUtils.getScreenHeight(this.a);
            this.d = UIUtils.getScreenHeight(this.a);
        } else if (this.f2868m) {
            this.d = ScreenUtils.getScreenHeight(this.a) - ScreenUtils.getNavigationBarHeight();
        }
        C1052580dO9 c1052580dO9 = new C1052580dO9("KeyboardPopupWindow: layout", null);
        c1052580dO9.LJ(Integer.valueOf(this.h.bottom), "rectBottom");
        c1052580dO9.LJ(Integer.valueOf(this.d), "scrHeight");
        c1052580dO9.LJ(Integer.valueOf(getContentView().getMeasuredHeight() + ScreenUtils.getStatusBarHeight()), "measuredHeight");
        C1052230dNa.LIZIZ(c1052580dO9);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("FullEditPage: rect.bottom ");
        sb.append(this.h.bottom);
        C1053000dOp.LJI(StringBuilderCache.release(sb));
        if (this.k && C082200Cj.LIZ == 1) {
            measuredHeight = getContentView().getMeasuredHeight() + ScreenUtils.getStatusBarHeight();
        } else {
            measuredHeight = this.h.bottom;
        }
        int i = this.d;
        if (measuredHeight > i) {
            if (this.k) {
                this.n = measuredHeight - i;
            }
            this.d = measuredHeight;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("KeyboardPopupWindow: scrHeight=rectBottom=");
            sb2.append(this.d);
            C1052230dNa.LIZJ(StringBuilderCache.release(sb2));
        }
        int i2 = this.d;
        int i3 = i2 - measuredHeight;
        if (i3 > i2 * 0.62d && (!this.g || this.a.getResources().getConfiguration().orientation != 2)) {
            C1052580dO9 c1052580dO92 = new C1052580dO9("KeyboardPopupWindow: return", null);
            c1052580dO92.LJ(Integer.valueOf(i3), "kbHeight");
            c1052580dO92.LJ(Integer.valueOf(this.d), "scrHeight");
            C1052230dNa.LIZIZ(c1052580dO92);
            return;
        }
        if (i3 > this.d / this.c) {
            z = true;
        } else {
            z = false;
        }
        C1052580dO9 c1052580dO93 = new C1052580dO9("KeyboardPopupWindow", null);
        c1052580dO93.LIZLLL(Boolean.valueOf(z), "visible");
        c1052580dO93.LJ(Integer.valueOf(i3), "kbHeight");
        C1052230dNa.LIZIZ(c1052580dO93);
        if (!Intrinsics.areEqual(AppMonitor.INSTANCE.getCurrentActivity(), this.a) && (!this.e || z)) {
            C1052580dO9 c1052580dO94 = new C1052580dO9("KeyboardPopupWindow: return", null);
            c1052580dO94.LIZLLL(Boolean.valueOf(this.e), "isOpened");
            c1052580dO94.LIZLLL(Boolean.valueOf(z), "visible");
            C1052230dNa.LIZIZ(c1052580dO94);
            return;
        }
        if (this.g) {
            if (this.p != UIUtils.getScreenHeight(this.a) && i3 == 0 && this.e) {
                return;
            } else {
                this.p = UIUtils.getScreenHeight(this.a);
            }
        }
        if (z) {
            this.e = true;
            if (this.f != i3) {
                this.f = i3;
                if (this.k && this.n > 650 && this.d > 2950) {
                    LIZ((int) (i3 * 0.75f));
                    return;
                } else {
                    LIZ(i3);
                    return;
                }
            }
            return;
        }
        if (!this.e) {
            return;
        }
        this.e = false;
        this.f = 0;
        InterfaceC1059080dYd interfaceC1059080dYd = this.j;
        if (interfaceC1059080dYd == null) {
            return;
        }
        interfaceC1059080dYd.onClosed();
    }

    public final void LIZ(int i) {
        Message messageObtainMessage = obtainMessage(this.o);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.arg1 = i;
        QmiHandler.removeMessages2(this.i, this.o);
        sendMessageDelayed(messageObtainMessage, 0L);
    }

    public ViewTreeObserverOnGlobalLayoutListenerC1059230dYs(Context context, View anchorView) {
        boolean z;
        boolean z2;
        boolean z3;
        int screenHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = anchorView;
        this.c = 6;
        this.d = UIUtils.getScreenHeight(context);
        this.g = C1059240dYt.LIZ();
        this.h = new Rect();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0dYb
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    InterfaceC1059080dYd interfaceC1059080dYd = this.r.j;
                    if (interfaceC1059080dYd != null) {
                        interfaceC1059080dYd.onOpened(msg.arg1);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardFakePopupWindow_<init>");
        this.i = (HandlerC1059060dYb) transmitHandler;
        if (!DeviceUtils.isMiui() && !RomUtils.isMiuiRom()) {
            z = false;
        } else {
            z = true;
        }
        this.k = z;
        if (DeviceUtils.isMiui() && Intrinsics.areEqual(Build.DEVICE, "babylon")) {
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
        this.f2868m = z3;
        this.o = 1;
        this.p = -1;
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
