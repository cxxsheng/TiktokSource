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
import com.bytedance.qmi.handler.base.QmiHandler;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1EHq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC2283031EHq extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener {
    public final Context a;
    public final View b;
    public final int c;
    public int d;
    public boolean e;
    public int f;
    public final boolean g;
    public final Rect h;
    public final HandlerC2269351DlK i;
    public InterfaceC2269361DlL j;
    public final boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f4776m;
    public final int n;
    public int o;

    public final void LIZJ() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(getContentView().getViewTreeObserver(), this);
        TimonTransmit.android_view_View_post(this.b, new Runnable() { // from class: X.1EHt
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                ViewTreeObserverOnGlobalLayoutListenerC2283031EHq viewTreeObserverOnGlobalLayoutListenerC2283031EHq = this.a;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC2283031EHq, viewTreeObserverOnGlobalLayoutListenerC2283031EHq.b, 0, 0, 0);
            }
        });
    }

    public final void LIZIZ() {
        Activity activity;
        this.f = 0;
        this.e = false;
        QmiHandler.removeMessages2(this.i, this.n);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getContentView().getViewTreeObserver(), this);
        Context context = this.a;
        if ((context instanceof Activity) && (activity = (Activity) context) != null && !activity.isFinishing()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        boolean z;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(getContentView(), this.h);
        if (this.g) {
            this.d = UIUtils.getScreenHeight(this.a);
        }
        if (this.l && this.o != UIUtils.getScreenHeight(this.a)) {
            this.o = UIUtils.getScreenHeight(this.a);
            this.d = UIUtils.getScreenHeight(this.a);
        }
        int i = this.h.bottom;
        int i2 = this.d;
        if (i > i2) {
            if (this.k) {
                this.f4776m = i - i2;
            }
            this.d = i;
        }
        int i3 = this.d;
        int i4 = i3 - i;
        if (i4 > i3 * 0.62d && (!this.g || this.a.getResources().getConfiguration().orientation != 2)) {
            return;
        }
        if (i4 > this.d / this.c) {
            z = true;
        } else {
            z = false;
        }
        if (!Intrinsics.areEqual(PlatformAbility.LIZIZ.getApplication().getCurrentActivity(), this.a) && (!this.e || z)) {
            return;
        }
        if (this.g) {
            if (this.o != UIUtils.getScreenHeight(this.a) && i4 == 0 && this.e) {
                return;
            } else {
                this.o = UIUtils.getScreenHeight(this.a);
            }
        }
        if (z) {
            this.e = true;
            if (this.f != i4) {
                this.f = i4;
                if (this.k) {
                    int i5 = this.f4776m;
                    C2283041EHr c2283041EHr = C2283051EHs.LIZ;
                    if (i5 > c2283041EHr.LIZIZ() && this.d > c2283041EHr.LIZ()) {
                        LIZ((int) (i4 * c2283041EHr.LIZJ()));
                        return;
                    }
                }
                LIZ(i4);
                return;
            }
            return;
        }
        if (!this.e) {
            return;
        }
        this.e = false;
        this.f = 0;
        InterfaceC2269361DlL interfaceC2269361DlL = this.j;
        if (interfaceC2269361DlL == null) {
            return;
        }
        interfaceC2269361DlL.onClosed();
    }

    public final void LIZ(int i) {
        Message messageObtainMessage = obtainMessage(this.n);
        Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
        messageObtainMessage.arg1 = i;
        QmiHandler.removeMessages2(this.i, this.n);
        sendMessageDelayed(messageObtainMessage, 0L);
    }

    public ViewTreeObserverOnGlobalLayoutListenerC2283031EHq(Context context, View anchorView) {
        boolean z;
        boolean z2;
        int screenHeight;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = anchorView;
        this.c = 6;
        this.d = UIUtils.getScreenHeight(context);
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        this.g = platformAbility.getPad().isPad();
        this.h = new Rect();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.1DlK
            @Override // android.os.Handler
            public final void handleMessage(Message msg) {
                try {
                    StackCarrier.replay(msg);
                    Intrinsics.checkNotNullParameter(msg, "msg");
                    super.handleMessage(msg);
                    InterfaceC2269361DlL interfaceC2269361DlL = this.r.j;
                    if (interfaceC2269361DlL != null) {
                        interfaceC2269361DlL.onOpened(msg.arg1);
                    }
                } finally {
                    StackCarrier.restore();
                }
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardFakePopupWindow_<init>");
        this.i = (HandlerC2269351DlK) transmitHandler;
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
        this.n = 1;
        this.o = -1;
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
            } else if (platformAbility.getApplication().getCurrentActivity() != null) {
                Activity currentActivity = platformAbility.getApplication().getCurrentActivity();
                Intrinsics.checkNotNull(currentActivity);
                screenHeight = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(currentActivity.getWindow()), R.id.content).getHeight();
            } else {
                screenHeight = UIUtils.getScreenHeight(context);
            }
            this.d = screenHeight;
        }
    }
}
