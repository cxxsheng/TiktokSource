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
import android.view.WindowInsets;
import android.view.WindowInsetsAnimation;
import android.widget.PopupWindow;
import androidx.core.view.WindowInsetsCompat;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.apimetric.WindowCallback;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.bytedance.dux.window.bean.BreakPointUpdate;
import com.bytedance.dux.window.interfaces.OnBreakPointChangeListener;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.utils.imm.RomUtils;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS910S0100000_26;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0hf7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 extends PopupWindow implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
    public final Context a;
    public final View b;
    public final Window c;
    public final Boolean d;
    public final RunnableC1216870hf8 e;
    public int f;
    public Boolean g;
    public Function0<Unit> h;
    public final int i;
    public int j;
    public boolean k;
    public final boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f3079m;
    public final HandlerC1216850hf6 n;
    public final Rect o;
    public final int p;
    public Boolean q;
    public InterfaceC1216840hf5 r;
    public InterfaceC1216830hf4 s;

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewDetachedFromWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
    }

    public final void LIZJ() {
        this.b.removeOnAttachStateChangeListener(this);
        TimonTransmit.android_view_View_removeCallbacks(this.b, this.e);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(getContentView().getViewTreeObserver(), this);
        Context context = this.a;
        if (context instanceof Activity) {
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type android.app.Activity");
            if (!((Activity) context).isFinishing()) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
            }
        }
        QmiHandler.removeMessages2(this.n, this.p);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x00b4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.Pair<java.lang.Integer, java.lang.Integer> LIZIZ() {
        /*
            r5 = this;
            android.content.Context r0 = r5.a
            int r4 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vZ8 r0 = r0.getPad()
            boolean r3 = r0.isInPadLandscapeMode()
            android.view.View r1 = r5.getContentView()
            android.graphics.Rect r0 = r5.o
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(r1, r0)
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r2 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SWITCH_PANEL
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "before keyboardHeight:"
            r1.append(r0)
            r0 = 0
            r1.append(r0)
            java.lang.String r0 = ", rect.bottom: "
            r1.append(r0)
            android.graphics.Rect r0 = r5.o
            int r0 = r0.bottom
            r1.append(r0)
            java.lang.String r0 = ", maxHeight: "
            r1.append(r0)
            int r0 = r5.j
            r1.append(r0)
            java.lang.String r0 = ", screenHeight: "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = " lastKeyboardHeight ="
            r1.append(r0)
            int r0 = r5.f
            r1.append(r0)
            java.lang.String r0 = "navigationBarHeight = "
            r1.append(r0)
            android.content.Context r0 = r5.a
            int r0 = X.C2296051EnI.LIZ(r0)
            r1.append(r0)
            java.lang.String r1 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            r0 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r2, r1, r0)
            android.graphics.Rect r0 = r5.o
            int r2 = r0.bottom
            int r1 = r5.j
            if (r2 <= r1) goto L78
            boolean r0 = r5.l
            if (r0 == 0) goto L76
            int r0 = r2 - r1
            r5.f3079m = r0
        L76:
            r5.j = r2
        L78:
            if (r3 == 0) goto L82
            android.content.Context r0 = r5.a
            int r0 = com.bytedance.common.utility.UIUtils.getScreenHeight(r0)
            r5.j = r0
        L82:
            boolean r0 = r5.l
            if (r0 == 0) goto Lb4
            int r1 = r5.f3079m
            X.0hfA r2 = X.C1216900hfB.LIZ
            int r0 = r2.LIZIZ()
            if (r1 <= r0) goto Lb4
            int r1 = r5.j
            int r0 = r2.LIZ()
            if (r1 <= r0) goto Lb4
            int r1 = r5.j
            android.graphics.Rect r0 = r5.o
            int r0 = r0.bottom
            int r1 = r1 - r0
            float r1 = (float) r1
            float r0 = r2.LIZJ()
            float r1 = r1 * r0
            int r1 = (int) r1
        La6:
            kotlin.Pair r3 = new kotlin.Pair
            java.lang.Integer r2 = java.lang.Integer.valueOf(r4)
            java.lang.Integer r0 = java.lang.Integer.valueOf(r1)
            r3.<init>(r2, r0)
            return r3
        Lb4:
            int r1 = r5.j
            android.graphics.Rect r0 = r5.o
            int r0 = r0.bottom
            int r1 = r1 - r0
            goto La6
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnGlobalLayoutListenerC1216860hf7.LIZIZ():kotlin.Pair");
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public final void onGlobalLayout() {
        if (C1754270vdu.LIZIZ().LJJJLL()) {
            if (this.b.getWindowToken() != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, this.b, 0, 0, 0);
                int iLIZ = LIZ(this.a, this.c);
                IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onGlobalLayout currentHeight is ");
                sb.append(iLIZ);
                sb.append(" maxHeight ");
                sb.append(this.j);
                IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                if (iLIZ != this.j) {
                    C1754270vdu.LIZIZ().LJJIJIL();
                    this.j = iLIZ;
                }
            } else {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this);
            }
        }
        if (this.q == null) {
            this.q = this.g;
        }
        Boolean bool = this.d;
        Boolean bool2 = Boolean.TRUE;
        if (!Intrinsics.areEqual(bool, bool2) || !Intrinsics.areEqual(this.q, bool2)) {
            Message messageObtainMessage = obtainMessage(this.p);
            Intrinsics.checkNotNullExpressionValue(messageObtainMessage, "obtainMessage(...)");
            QmiHandler.removeMessages2(this.n, this.p);
            sendMessageDelayed(messageObtainMessage, 40L);
        }
        Function0<Unit> function0 = this.h;
        if (function0 != null) {
            function0.invoke();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public final void onViewAttachedToWindow(View v) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (this.b.getWindowToken() != null) {
            TimonTransmit.android_view_View_post(v, new Runnable() { // from class: X.0dr4
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.a;
                    try {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(viewTreeObserverOnGlobalLayoutListenerC1216860hf7, viewTreeObserverOnGlobalLayoutListenerC1216860hf7.b, 0, 0, 0);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.sug3.inp.KeyboardStatePopupWindow$onViewAttachedToWindow$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C559630LqQ.LJI(th, false, false, 14);
                    }
                }
            });
        }
    }

    public static int LIZ(Context context, Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (window != null) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window), R.id.content);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.getHeight();
            }
            return UIUtils.getScreenHeight(context);
        }
        if (context instanceof Activity) {
            Window window2 = ((Activity) context).getWindow();
            if (window2 != null && (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2)) != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, R.id.content)) != null) {
                return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.getHeight();
            }
            return UIUtils.getScreenHeight(context);
        }
        if (C1740710vI2.LJ() != null) {
            Activity activityLJ = C1740710vI2.LJ();
            Intrinsics.checkNotNull(activityLJ);
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activityLJ.getWindow()), R.id.content).getHeight();
        }
        return UIUtils.getScreenHeight(context);
    }

    /* JADX WARN: Type inference failed for: r2v0, types: [X.0hf8, java.lang.Runnable] */
    public ViewTreeObserverOnGlobalLayoutListenerC1216860hf7(Context context, View anchorView, Window window, Boolean bool) {
        Object objCreateFailure;
        LifecycleOwner lifecycleOwner;
        WindowCallback windowCallbackLJJJLIIL;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(anchorView, "anchorView");
        this.a = context;
        this.b = anchorView;
        this.c = window;
        this.d = bool;
        ?? r2 = new Runnable() { // from class: X.0hf8
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (this.a.b.getWindowToken() != null) {
                    ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.a;
                    try {
                        viewTreeObserverOnGlobalLayoutListenerC1216860hf7.j = ViewTreeObserverOnGlobalLayoutListenerC1216860hf7.LIZ(viewTreeObserverOnGlobalLayoutListenerC1216860hf7.a, viewTreeObserverOnGlobalLayoutListenerC1216860hf7.c);
                        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(" init max height is ");
                        sb.append(viewTreeObserverOnGlobalLayoutListenerC1216860hf7.j);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        return;
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.i.sug3.inp.KeyboardStatePopupWindow$runnable$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        C559630LqQ.LJI(th, false, false, 14);
                        return;
                    }
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_dismiss(this.a);
            }
        };
        this.e = r2;
        View view = new View(context);
        setContentView(view);
        setWidth(0);
        setHeight(-1);
        setBackgroundDrawable(new ColorDrawable(0));
        setSoftInputMode(16);
        setInputMethodMode(1);
        setWindowLayoutType(1003);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this);
        if (anchorView.getWindowToken() != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_view_OperateLancet_showAtLocation_com_ss_android_ugc_aweme_lancet_dialogandpopup_GlobalGrayLancet_showAtLocation_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$PopupWindowLancet_showAtLocation(this, anchorView, 0, 0, 0);
        } else {
            anchorView.addOnAttachStateChangeListener(this);
        }
        TimonTransmit.android_view_View_post(anchorView, r2);
        if (Intrinsics.areEqual(bool, Boolean.TRUE) && window != null) {
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window);
            if (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView.setWindowInsetsAnimationCallback(new WindowInsetsAnimation.Callback() { // from class: X.0hf3
                    public long LIZ;

                    {
                        super(1);
                    }

                    /* JADX WARN: Removed duplicated region for block: B:24:0x007b  */
                    /* JADX WARN: Removed duplicated region for block: B:29:0x0085  */
                    @Override // android.view.WindowInsetsAnimation.Callback
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final void onEnd(android.view.WindowInsetsAnimation r10) {
                        /*
                            r9 = this;
                            java.lang.String r0 = "animation"
                            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r10, r0)
                            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r7 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SWITCH_PANEL
                            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                            java.lang.String r0 = "addWindowCallback onEnd startTime "
                            r2.append(r0)
                            long r0 = r9.LIZ
                            r2.append(r0)
                            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                            r6 = 0
                            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r7, r0, r6)
                            long r0 = r9.LIZ
                            r4 = 0
                            int r2 = (r0 > r4 ? 1 : (r0 == r4 ? 0 : -1))
                            if (r2 == 0) goto L81
                            long r2 = java.lang.System.currentTimeMillis()
                            long r0 = r9.LIZ
                            long r2 = r2 - r0
                            r9.LIZ = r4
                            X.0hf7 r0 = r9.LIZIZ
                            X.0hf4 r0 = r0.s
                            if (r0 == 0) goto L37
                            r0.LIZ(r2)
                        L37:
                            X.0hf7 r4 = r9.LIZIZ
                            int r3 = r4.f
                            android.content.Context r0 = r4.a
                            int r0 = X.C2296051EnI.LIZ(r0)
                            int r3 = r3 - r0
                            r5 = 1
                            r2 = 0
                            if (r3 <= 0) goto Lbe
                            r8 = 1
                        L47:
                            android.app.Activity r0 = X.C1740710vI2.LJ()
                            if (r0 == 0) goto L5d
                            android.app.Activity r1 = X.C1740710vI2.LJ()
                            android.content.Context r0 = r4.a
                            android.content.Context r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJIIIIZZ(r0)
                            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                            if (r0 == 0) goto L7b
                        L5d:
                            android.content.Context r1 = r4.a
                            boolean r0 = r1 instanceof androidx.lifecycle.LifecycleOwner
                            if (r0 == 0) goto L85
                            androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
                            if (r1 == 0) goto L85
                            androidx.lifecycle.Lifecycle r0 = r1.getLifecycle()
                            if (r0 == 0) goto L85
                            androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
                            if (r1 == 0) goto L85
                            androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.RESUMED
                            boolean r0 = r1.isAtLeast(r0)
                            if (r0 != 0) goto L85
                        L7b:
                            boolean r0 = r4.k
                            if (r0 == 0) goto L81
                            if (r8 == 0) goto L85
                        L81:
                            super.onEnd(r10)
                            return
                        L85:
                            java.lang.StringBuilder r1 = new java.lang.StringBuilder
                            java.lang.String r0 = "handleKeyBoardChange keyboardHeight:"
                            r1.<init>(r0)
                            r1.append(r3)
                            java.lang.String r0 = ",navigationBarHeight = "
                            r1.append(r0)
                            android.content.Context r0 = r4.a
                            int r0 = X.C2296051EnI.LIZ(r0)
                            r1.append(r0)
                            java.lang.String r0 = r1.toString()
                            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r7, r0, r6)
                            if (r8 == 0) goto Lb0
                            r4.k = r5
                            X.0hf5 r0 = r4.r
                            if (r0 == 0) goto L81
                            r0.onOpened(r3)
                            goto L81
                        Lb0:
                            boolean r0 = r4.k
                            if (r0 == 0) goto L81
                            r4.k = r2
                            X.0hf5 r0 = r4.r
                            if (r0 == 0) goto L81
                            r0.onClosed()
                            goto L81
                        Lbe:
                            r8 = 0
                            goto L47
                        */
                        throw new UnsupportedOperationException("Method not decompiled: X.C1216820hf3.onEnd(android.view.WindowInsetsAnimation):void");
                    }

                    @Override // android.view.WindowInsetsAnimation.Callback
                    public final WindowInsets onProgress(WindowInsets windowInsets, List<WindowInsetsAnimation> runningAnimations) {
                        Intrinsics.checkNotNullParameter(windowInsets, "windowInsets");
                        Intrinsics.checkNotNullParameter(runningAnimations, "runningAnimations");
                        int i = windowInsets.getInsets(WindowInsetsCompat.Type.ime()).bottom;
                        int i2 = windowInsets.getInsets(WindowInsetsCompat.Type.navigationBars()).bottom;
                        this.LIZIZ.f = i;
                        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addWindowCallback onProgress height = ");
                        sb.append(i);
                        sb.append("  nativeBarHeight = ");
                        sb.append(i2);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        InterfaceC1216830hf4 interfaceC1216830hf4 = this.LIZIZ.s;
                        if (interfaceC1216830hf4 != null) {
                            interfaceC1216830hf4.LIZIZ(i, i2);
                        }
                        return windowInsets;
                    }

                    @Override // android.view.WindowInsetsAnimation.Callback
                    public final WindowInsetsAnimation.Bounds onStart(WindowInsetsAnimation animation, WindowInsetsAnimation.Bounds bounds) {
                        Intrinsics.checkNotNullParameter(animation, "animation");
                        Intrinsics.checkNotNullParameter(bounds, "bounds");
                        IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("addWindowCallback onStart startTime ");
                        sb.append(this.LIZ);
                        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                        if (this.LIZ == 0) {
                            InterfaceC1216830hf4 interfaceC1216830hf4 = this.LIZIZ.s;
                            if (interfaceC1216830hf4 != null) {
                                interfaceC1216830hf4.LIZLLL(animation.getTypeMask());
                            }
                            this.LIZ = System.currentTimeMillis();
                        }
                        WindowInsetsAnimation.Bounds boundsOnStart = super.onStart(animation, bounds);
                        Intrinsics.checkNotNullExpressionValue(boundsOnStart, "onStart(...)");
                        return boundsOnStart;
                    }
                });
            }
            Window.Callback callback = window.getCallback();
            if (callback != null && (windowCallbackLJJJLIIL = PlatformAbility.LIZIZ.getPerfOpt().LJJJLIIL(callback, new ALambdaS910S0100000_26(this, 7))) != null) {
                window.setCallback(windowCallbackLJJJLIIL);
            }
        }
        try {
            objCreateFailure = Boolean.valueOf(SettingsManager.getInstance().getBooleanValue("im_xiaomi_fold_keyboard_height", true));
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.i.sug3.inp.key9", "gva", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (((Boolean) (Result.m1869exceptionOrNullimpl(objCreateFailure) != null ? Boolean.TRUE : objCreateFailure)).booleanValue()) {
            DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
            Object obj = this.a;
            if (obj instanceof LifecycleOwner) {
                lifecycleOwner = (LifecycleOwner) obj;
            } else {
                lifecycleOwner = null;
            }
            BreakPointConfig breakPointConfig = new BreakPointConfig(lifecycleOwner);
            breakPointConfig.setOrientation(2);
            OnBreakPointChangeListener onBreakPointChangeListener = new OnBreakPointChangeListener() { // from class: X.0hf9
                @Override // com.bytedance.dux.window.interfaces.OnBreakPointChangeListener
                public final void onChange(BreakPointUpdate breakPointUpdate) {
                    Intrinsics.checkNotNullParameter(breakPointUpdate, "breakPointUpdate");
                    ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf7 = this.a;
                    int iLIZ = ViewTreeObserverOnGlobalLayoutListenerC1216860hf7.LIZ(viewTreeObserverOnGlobalLayoutListenerC1216860hf7.a, viewTreeObserverOnGlobalLayoutListenerC1216860hf7.c);
                    IMModuleTag iMModuleTag = IMModuleTag.SWITCH_PANEL;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("addBreakPointChangeListener computeMaxHeight ");
                    sb.append(iLIZ);
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    ViewTreeObserverOnGlobalLayoutListenerC1216860hf7 viewTreeObserverOnGlobalLayoutListenerC1216860hf72 = this.a;
                    if (iLIZ != viewTreeObserverOnGlobalLayoutListenerC1216860hf72.j) {
                        viewTreeObserverOnGlobalLayoutListenerC1216860hf72.j = iLIZ;
                    }
                }
            };
            duxWindowAdaptManager.getClass();
            DuxWindowAdaptManager.LIZ(breakPointConfig, onBreakPointChangeListener);
        }
        int intValue = SettingsManager.getInstance().getIntValue("im_keyboard_height_range", 6);
        this.i = intValue > 0 ? intValue : 6;
        this.l = DeviceUtils.isMiui() || RomUtils.isMiuiRom();
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0hf6
            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                try {
                    StackCarrier.replay(message);
                    LJI(message);
                } finally {
                    StackCarrier.restore();
                }
            }

            /* JADX WARN: Removed duplicated region for block: B:23:0x00c9  */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LJI(android.os.Message r9) {
                /*
                    r8 = this;
                    java.lang.String r0 = "msg"
                    kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
                    super.handleMessage(r9)
                    X.0hf7 r3 = r8.r
                    kotlin.Pair r1 = r3.LIZIZ()
                    java.lang.Object r0 = r1.getFirst()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r6 = r0.intValue()
                    java.lang.Object r0 = r1.getSecond()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r4 = r0.intValue()
                    com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r1 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.SWITCH_PANEL
                    java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
                    java.lang.String r0 = "keyboardHeight:"
                    r2.append(r0)
                    r2.append(r4)
                    java.lang.String r0 = ", rect.bottom: "
                    r2.append(r0)
                    android.graphics.Rect r0 = r3.o
                    int r0 = r0.bottom
                    r2.append(r0)
                    java.lang.String r0 = ", maxHeight: "
                    r2.append(r0)
                    int r0 = r3.j
                    r2.append(r0)
                    java.lang.String r0 = ", screenHeight: "
                    r2.append(r0)
                    r2.append(r6)
                    java.lang.String r0 = " lastKeyboardHeight ="
                    r2.append(r0)
                    int r0 = r3.f
                    r2.append(r0)
                    java.lang.String r0 = "navigationBarHeight = "
                    r2.append(r0)
                    android.content.Context r0 = r3.a
                    int r0 = X.C2296051EnI.LIZ(r0)
                    r2.append(r0)
                    java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r2)
                    r7 = 0
                    com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r1, r0, r7)
                    boolean r0 = com.ss.android.ugc.aweme.im.abtest.ImBaiduKeyboardCoverInputUI.LIZIZ
                    r5 = 1
                    r2 = 0
                    if (r0 == 0) goto Lea
                    android.content.Context r0 = r3.a
                    android.content.res.Resources r0 = r0.getResources()
                    android.content.res.Configuration r0 = r0.getConfiguration()
                    int r1 = r0.keyboard
                    r0 = 2
                    if (r1 != r0) goto Lea
                    kotlin.Lazy r0 = com.ss.android.ugc.aweme.im.abtest.ImBaiduKeyboardCoverInputUI.LIZ
                    java.lang.Object r0 = r0.getValue()
                    java.lang.Number r0 = (java.lang.Number) r0
                    int r0 = r0.intValue()
                    int r6 = r6 / r0
                    if (r4 <= r6) goto Lf0
                L92:
                    r6 = 1
                L93:
                    r3.q = r7
                    android.app.Activity r0 = X.C1740710vI2.LJ()
                    if (r0 == 0) goto Lab
                    android.app.Activity r1 = X.C1740710vI2.LJ()
                    android.content.Context r0 = r3.a
                    android.content.Context r0 = com.ss.android.ugc.aweme.im.zoom.ZoomUtils.LJIIIIZZ(r0)
                    boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
                    if (r0 == 0) goto Lc9
                Lab:
                    android.content.Context r1 = r3.a
                    boolean r0 = r1 instanceof androidx.lifecycle.LifecycleOwner
                    if (r0 == 0) goto Ld0
                    androidx.lifecycle.LifecycleOwner r1 = (androidx.lifecycle.LifecycleOwner) r1
                    if (r1 == 0) goto Ld0
                    androidx.lifecycle.Lifecycle r0 = r1.getLifecycle()
                    if (r0 == 0) goto Ld0
                    androidx.lifecycle.Lifecycle$State r1 = r0.getCurrentState()
                    if (r1 == 0) goto Ld0
                    androidx.lifecycle.Lifecycle$State r0 = androidx.lifecycle.Lifecycle.State.RESUMED
                    boolean r0 = r1.isAtLeast(r0)
                    if (r0 != 0) goto Ld0
                Lc9:
                    boolean r0 = r3.k
                    if (r0 == 0) goto Lcf
                    if (r6 == 0) goto Ldc
                Lcf:
                    return
                Ld0:
                    if (r6 == 0) goto Ldc
                    r3.k = r5
                    X.0hf5 r0 = r3.r
                    if (r0 == 0) goto Lcf
                    r0.onOpened(r4)
                    return
                Ldc:
                    boolean r0 = r3.k
                    if (r0 == 0) goto Lcf
                    r3.k = r2
                    X.0hf5 r0 = r3.r
                    if (r0 == 0) goto Lcf
                    r0.onClosed()
                    return
                Lea:
                    int r0 = r3.i
                    int r6 = r6 / r0
                    if (r4 <= r6) goto Lf0
                    goto L92
                Lf0:
                    r6 = 0
                    goto L93
                */
                throw new UnsupportedOperationException("Method not decompiled: X.HandlerC1216850hf6.LJI(android.os.Message):void");
            }
        };
        QmiHandler.setName2(transmitHandler, "KeyboardStatePopupWindow_<init>");
        this.n = (HandlerC1216850hf6) transmitHandler;
        this.o = new Rect();
        this.p = 1000;
    }
}
