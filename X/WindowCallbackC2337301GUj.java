package X;

import android.R;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Build;
import android.os.Looper;
import android.os.SystemClock;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.Menu;
import android.view.MenuItem;
import android.view.MotionEvent;
import android.view.PixelCopy;
import android.view.SearchEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.view.accessibility.AccessibilityEvent;
import com.GlobalProxyLancet;
import com.bytedance.crash.entity.EventBody;
import com.bytedance.crash.upload.EventUploadQueue;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.module.move_event.data.ViewListRecord;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitThread;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GUj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class WindowCallbackC2337301GUj implements Window.Callback {
    public static final /* synthetic */ int q = 0;
    public TransmitHandler a;
    public float b;
    public float c;
    public long d;
    public final Window.Callback e;
    public final Window f;
    public final C2336971GTc g;
    public final C2337391GUs h;
    public int i;
    public Rect j = new Rect(-1, -1, -1, -1);
    public Rect k = new Rect(-1, -1, -1, -1);
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4895m;
    public long n;
    public final Window.Callback o;
    public final C2336971GTc p;

    public static void LIZIZ(Window window, Rect rect, Bitmap bitmap, PixelCopyOnPixelCopyFinishedListenerC2337321GUl pixelCopyOnPixelCopyFinishedListenerC2337321GUl, TransmitHandler transmitHandler) {
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class)) {
            PixelCopy.request(window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC2337321GUl, transmitHandler);
            return;
        }
        Object[] objArr = {window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC2337321GUl, transmitHandler};
        if (HeliosOptimize.shouldSkip(102104, PixelCopy.class, objArr)) {
            PixelCopy.request(window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC2337321GUl, transmitHandler);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/view/Window;Landroid/graphics/Rect;Landroid/graphics/Bitmap;Landroid/view/PixelCopy$OnPixelCopyFinishedListener;Landroid/os/Handler;)V");
        extraInfo.setHashTokenValue(938316090);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(102104, "android/view/PixelCopy", "request", PixelCopy.class, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        PixelCopy.request(window, rect, bitmap, pixelCopyOnPixelCopyFinishedListenerC2337321GUl, transmitHandler);
    }

    @Override // android.view.Window.Callback
    public final void onAttachedToWindow() {
        Window.Callback callback = this.o;
        if (callback != null) {
            callback.onAttachedToWindow();
        }
    }

    @Override // android.view.Window.Callback
    public final void onContentChanged() {
        Window.Callback callback = this.o;
        if (callback != null) {
            callback.onContentChanged();
        }
    }

    @Override // android.view.Window.Callback
    public final void onDetachedFromWindow() {
        Window.Callback callback = this.o;
        if (callback != null) {
            callback.onDetachedFromWindow();
        }
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested() {
        Boolean boolValueOf;
        Window.Callback callback = this.o;
        if (callback != null) {
            boolValueOf = Boolean.valueOf(callback.onSearchRequested());
        } else {
            boolValueOf = null;
        }
        return boolValueOf.booleanValue();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyEvent(KeyEvent keyEvent) {
        return this.o.dispatchKeyEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchKeyShortcutEvent(KeyEvent keyEvent) {
        return this.o.dispatchKeyShortcutEvent(keyEvent);
    }

    @Override // android.view.Window.Callback
    public final void onActionModeFinished(ActionMode actionMode) {
        Window.Callback callback = this.o;
        if (callback != null) {
            callback.onActionModeFinished(actionMode);
        }
    }

    @Override // android.view.Window.Callback
    public final void onActionModeStarted(ActionMode actionMode) {
        Window.Callback callback = this.o;
        if (callback != null) {
            callback.onActionModeStarted(actionMode);
        }
    }

    @Override // android.view.Window.Callback
    public final void onWindowAttributesChanged(WindowManager.LayoutParams layoutParams) {
        Window.Callback callback = this.o;
        if (callback != null) {
            callback.onWindowAttributesChanged(layoutParams);
        }
    }

    @Override // android.view.Window.Callback
    public final void onWindowFocusChanged(boolean z) {
        Window.Callback callback = this.o;
        if (callback != null) {
            callback.onWindowFocusChanged(z);
        }
    }

    @Override // android.view.Window.Callback
    public final View onCreatePanelView(int i) {
        Window.Callback callback = this.o;
        if (callback != null) {
            return callback.onCreatePanelView(i);
        }
        return null;
    }

    public static void LIZJ(String str) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tag", str);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("FreezeDetector", eventMapBuilderNewBuilder.builder(), "com.bytedance.qss.module.move_event.mainwork.RigDetectorWindowCallBack", "com.bytedance.qss.module.move_event.mainwork.RigDetectorWindowCallBack", "mobEvent", "(Ljava/lang/String;)V", "0");
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchGenericMotionEvent(MotionEvent motionEvent) {
        Boolean boolValueOf;
        Window.Callback callback = this.o;
        if (callback != null) {
            boolValueOf = Boolean.valueOf(callback.dispatchGenericMotionEvent(motionEvent));
        } else {
            boolValueOf = null;
        }
        return boolValueOf.booleanValue();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchPopulateAccessibilityEvent(AccessibilityEvent accessibilityEvent) {
        Boolean boolValueOf;
        Window.Callback callback = this.o;
        if (callback != null) {
            boolValueOf = Boolean.valueOf(callback.dispatchPopulateAccessibilityEvent(accessibilityEvent));
        } else {
            boolValueOf = null;
        }
        return boolValueOf.booleanValue();
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTrackballEvent(MotionEvent motionEvent) {
        Boolean boolValueOf;
        Window.Callback callback = this.o;
        if (callback != null) {
            boolValueOf = Boolean.valueOf(callback.dispatchTrackballEvent(motionEvent));
        } else {
            boolValueOf = null;
        }
        return boolValueOf.booleanValue();
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback) {
        Window.Callback callback2 = this.o;
        if (callback2 != null) {
            return callback2.onWindowStartingActionMode(callback);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onSearchRequested(SearchEvent searchEvent) {
        Boolean boolValueOf;
        Window.Callback callback = this.o;
        if (callback != null) {
            boolValueOf = Boolean.valueOf(callback.onSearchRequested(searchEvent));
        } else {
            boolValueOf = null;
        }
        return boolValueOf.booleanValue();
    }

    public final void LJ(String str) {
        Rect rect;
        if (!this.g.LJI) {
            return;
        }
        Function0 function0 = (Function0) ((LinkedHashMap) C1GTK.LIZJ).get(str);
        if ((function0 != null && !((Boolean) function0.invoke()).booleanValue()) || (rect = (Rect) ((LinkedHashMap) C2335061GLt.LIZJ).get(str)) == null) {
            return;
        }
        try {
            Map<String, Bitmap> map = C2335061GLt.LIZ;
            if (((LinkedHashMap) map).get(str) == null) {
                if (str == null) {
                    Intrinsics.throwNpe();
                }
                map.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(rect.right - rect.left, rect.bottom - rect.top, Bitmap.Config.ARGB_8888));
            }
            Map<String, Bitmap> map2 = C2335061GLt.LIZIZ;
            if (((LinkedHashMap) map2).get(str) == null) {
                if (str == null) {
                    Intrinsics.throwNpe();
                }
                map2.put(str, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(rect.right - rect.left, rect.bottom - rect.top, Bitmap.Config.ARGB_8888));
            }
            TransmitHandler transmitHandler = this.a;
            if (transmitHandler == null) {
                Intrinsics.throwUninitializedPropertyAccessException("handler");
            }
            transmitHandler.post(new RunnableC2337361GUp(this, str));
        } catch (Exception unused) {
        }
    }

    @Override // android.view.Window.Callback
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) throws IllegalAccessException, IllegalArgumentException {
        Rect rect;
        boolean z;
        Function0<Boolean> function0;
        int iIntValue;
        Rect rect2;
        double d;
        double dSqrt;
        Rect rect3;
        Function0<Integer> function02;
        Integer numInvoke;
        Field field;
        Object obj;
        Object obj2;
        Map<String, Function0<Boolean>> map = C1GTK.LIZ;
        if (!map.isEmpty()) {
            for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                String str = (String) entry.getKey();
                if (((Boolean) ((Function0) entry.getValue()).invoke()).booleanValue()) {
                    float rawX = motionEvent.getRawX();
                    float rawY = motionEvent.getRawY();
                    int action = motionEvent.getAction();
                    if (action != 0) {
                        if (action != 1) {
                            if (action == 2 && !this.f4895m) {
                                Field field2 = C640702Ve.LIZ;
                                Object objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(this.f), R.id.content);
                                Intrinsics.checkExpressionValueIsNotNull(objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "window.decorView.findViewById(R.id.content)");
                                Field field3 = C640702Ve.LIZ;
                                if (field3 != null && (field = C640702Ve.LIZIZ) != null) {
                                    if ((objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && field3.get(objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById) != null) {
                                        objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = field.get(field3.get(objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById));
                                        if (objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                                            while ((objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById instanceof ViewGroup) && (obj = C640702Ve.LIZ.get(objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById)) != null && (obj2 = C640702Ve.LIZIZ.get(obj)) != null) {
                                                objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = obj2;
                                            }
                                            ((ArrayList) ViewListRecord.LIZ).set(ViewListRecord.LIZIZ, objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                            ViewListRecord.LIZIZ = (ViewListRecord.LIZIZ + 1) % 10;
                                            this.f4895m = true;
                                        }
                                    } else {
                                        ((ArrayList) ViewListRecord.LIZ).set(ViewListRecord.LIZIZ, objCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
                                        ViewListRecord.LIZIZ = (ViewListRecord.LIZIZ + 1) % 10;
                                        this.f4895m = true;
                                    }
                                }
                            }
                        } else {
                            float f = rawX - this.b;
                            float f2 = rawY - this.c;
                            if (Intrinsics.areEqual(str, "hotPage") && (function02 = C1GTK.LIZLLL) != null && (numInvoke = function02.invoke()) != null) {
                                iIntValue = numInvoke.intValue();
                            } else {
                                iIntValue = -1;
                            }
                            if (!this.l && Math.abs(f2) > 2 * Math.abs(f) && f2 < 0) {
                                C2337391GUs c2337391GUs = this.h;
                                int i = c2337391GUs.LIZLLL;
                                if (i >= this.g.LIZLLL) {
                                    if (i == 0) {
                                        d = 0.0d;
                                    } else {
                                        float f3 = 0.0f;
                                        for (int i2 = 0; i2 < i; i2++) {
                                            f3 += c2337391GUs.LIZIZ[i2];
                                        }
                                        d = f3 / c2337391GUs.LIZLLL;
                                    }
                                    C2337391GUs c2337391GUs2 = this.h;
                                    int i3 = c2337391GUs2.LIZLLL;
                                    if (i3 == 0) {
                                        dSqrt = 0.0d;
                                    } else {
                                        float f4 = 0.0f;
                                        for (int i4 = 0; i4 < i3; i4++) {
                                            f4 += c2337391GUs2.LIZIZ[i4];
                                        }
                                        double d2 = f4 / c2337391GUs2.LIZLLL;
                                        double d3 = 0.0d;
                                        for (int i5 = 0; i5 < c2337391GUs2.LIZLLL; i5++) {
                                            double d4 = c2337391GUs2.LIZIZ[i5] - d2;
                                            d3 += d4 * d4;
                                        }
                                        dSqrt = Math.sqrt(d3 / c2337391GUs2.LIZLLL);
                                    }
                                    Intrinsics.checkNotNullExpressionValue(String.format("average %.2f  %.2f  %.2f  %.2f", Arrays.copyOf(new Object[]{Double.valueOf(Math.abs(f2)), Double.valueOf((this.p.LJ * dSqrt) + d), Double.valueOf(d), Double.valueOf(dSqrt)}, 4)), "java.lang.String.format(format, *args)");
                                    if (Math.abs(f2) > d + (this.p.LJ * dSqrt)) {
                                        LIZJ("DetectFreeze_DY");
                                        Function0 function03 = (Function0) ((LinkedHashMap) C1GTK.LIZIZ).get(str);
                                        if (function03 == null || (rect3 = (Rect) function03.invoke()) == null) {
                                            rect3 = new Rect(-1, -1, -1, -1);
                                        }
                                        this.k = rect3;
                                        if (LIZ(iIntValue, str)) {
                                            LJ(str);
                                        } else {
                                            LIZJ("diff_rect_or_feedPosition");
                                        }
                                    }
                                }
                                C2337391GUs c2337391GUs3 = this.h;
                                float fAbs = Math.abs(f2);
                                float[] fArr = c2337391GUs3.LIZIZ;
                                int i6 = c2337391GUs3.LIZJ;
                                fArr[i6] = fAbs;
                                int i7 = c2337391GUs3.LIZ;
                                c2337391GUs3.LIZJ = (i6 + 1) % i7;
                                int i8 = c2337391GUs3.LIZLLL;
                                if (i8 < i7) {
                                    c2337391GUs3.LIZLLL = i8 + 1;
                                }
                                long jCurrentTimeMillis = System.currentTimeMillis();
                                long j = this.d;
                                if (j == 0) {
                                    this.d = jCurrentTimeMillis;
                                } else {
                                    long j2 = jCurrentTimeMillis - j;
                                    if (j2 <= this.g.LJFF && j2 >= 150) {
                                        LIZJ("Detect_Move_Interval");
                                        if (SystemClock.uptimeMillis() - motionEvent.getEventTime() > this.p.LJIIIIZZ) {
                                            LIZJ("moveEventDelay_too_long");
                                            return this.e.dispatchTouchEvent(motionEvent);
                                        }
                                        Function0 function04 = (Function0) ((LinkedHashMap) C1GTK.LIZIZ).get(str);
                                        if (function04 == null || (rect2 = (Rect) function04.invoke()) == null) {
                                            rect2 = new Rect(-1, -1, -1, -1);
                                        }
                                        this.k = rect2;
                                        if (LIZ(iIntValue, str)) {
                                            LJ(str);
                                        } else {
                                            LIZJ("diff_rect_or_feedPosition");
                                        }
                                    }
                                    this.d = jCurrentTimeMillis;
                                }
                            }
                            if (Intrinsics.areEqual(str, "hotPage")) {
                                this.i = iIntValue;
                            }
                        }
                    } else {
                        this.b = rawX;
                        this.c = rawY;
                        Function0 function05 = (Function0) ((LinkedHashMap) C1GTK.LIZIZ).get(str);
                        if (function05 == null || (rect = (Rect) function05.invoke()) == null) {
                            rect = new Rect(-1, -1, -1, -1);
                        }
                        this.j = rect;
                        if (Intrinsics.areEqual(str, "hotPage") && (function0 = C1GTK.LJ) != null && function0.invoke().booleanValue()) {
                            this.l = true;
                            z = false;
                        } else {
                            z = false;
                            this.l = false;
                        }
                        this.f4895m = z;
                    }
                    return this.e.dispatchTouchEvent(motionEvent);
                }
            }
        }
        return this.e.dispatchTouchEvent(motionEvent);
    }

    @Override // android.view.Window.Callback
    public final void onPanelClosed(int i, Menu menu) {
        Window.Callback callback = this.o;
        if (callback != null) {
            callback.onPanelClosed(i, menu);
        }
    }

    @Override // android.view.Window.Callback
    public final ActionMode onWindowStartingActionMode(ActionMode.Callback callback, int i) {
        Window.Callback callback2 = this.o;
        if (callback2 != null) {
            return callback2.onWindowStartingActionMode(callback, i);
        }
        return null;
    }

    @Override // android.view.Window.Callback
    public final boolean onCreatePanelMenu(int i, Menu menu) {
        Boolean boolValueOf;
        Window.Callback callback = this.o;
        if (callback != null) {
            boolValueOf = Boolean.valueOf(callback.onCreatePanelMenu(i, menu));
        } else {
            boolValueOf = null;
        }
        return boolValueOf.booleanValue();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuItemSelected(int i, MenuItem menuItem) {
        Boolean boolValueOf;
        Window.Callback callback = this.o;
        if (callback != null) {
            boolValueOf = Boolean.valueOf(callback.onMenuItemSelected(i, menuItem));
        } else {
            boolValueOf = null;
        }
        return boolValueOf.booleanValue();
    }

    @Override // android.view.Window.Callback
    public final boolean onMenuOpened(int i, Menu menu) {
        Boolean boolValueOf;
        Window.Callback callback = this.o;
        if (callback != null) {
            boolValueOf = Boolean.valueOf(callback.onMenuOpened(i, menu));
        } else {
            boolValueOf = null;
        }
        return boolValueOf.booleanValue();
    }

    public final boolean LIZ(int i, String str) {
        int i2;
        Rect rect;
        int i3;
        int i4;
        int i5;
        Rect rect2;
        int i6;
        int i7;
        Rect rect3;
        int i8;
        int i9;
        if (Intrinsics.areEqual(str, "hotPage")) {
            if (i == -1 || (i5 = this.i) == -1 || i != i5 || (i6 = (rect2 = this.j).left) == -1 || (i7 = rect2.right) == -1 || (i8 = (rect3 = this.k).left) == -1 || (i9 = rect3.right) == -1 || i6 != i8 || i7 != i9) {
                return false;
            }
            return true;
        }
        if (!Intrinsics.areEqual(str, "live")) {
            return true;
        }
        Rect rect4 = this.j;
        int i10 = rect4.left;
        if (i10 == -1 || (i2 = rect4.right) == -1 || (i3 = (rect = this.k).left) == -1 || (i4 = rect.right) == -1 || i10 != i3 || i2 != i4) {
            return false;
        }
        return true;
    }

    @Override // android.view.Window.Callback
    public final boolean onPreparePanel(int i, View view, Menu menu) {
        Boolean boolValueOf;
        Window.Callback callback = this.o;
        if (callback != null) {
            boolValueOf = Boolean.valueOf(callback.onPreparePanel(i, view, menu));
        } else {
            boolValueOf = null;
        }
        return boolValueOf.booleanValue();
    }

    public WindowCallbackC2337301GUj(Window window, Window.Callback callback, C2336971GTc c2336971GTc) {
        this.o = callback;
        this.p = c2336971GTc;
        this.e = callback;
        this.f = window;
        this.g = c2336971GTc;
        this.h = new C2337391GUs(c2336971GTc.LIZJ);
        TransmitThread transmitThread = new TransmitThread(new Runnable() { // from class: X.0HJC
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (Looper.myLooper() == null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_prepare();
                }
                Thread threadCurrentThread = ThreadMethodProxy.currentThread();
                Intrinsics.checkExpressionValueIsNotNull(threadCurrentThread, "Thread.currentThread()");
                Intrinsics.checkNotNullExpressionValue(String.format("monitorThread %d", Arrays.copyOf(new Object[]{Long.valueOf(threadCurrentThread.getId())}, 1)), "java.lang.String.format(format, *args)");
                WindowCallbackC2337301GUj windowCallbackC2337301GUj = this.a;
                TransmitHandler transmitHandler = new TransmitHandler();
                QmiHandler.setName2(transmitHandler, "RigDetectorWindowCallBack$monitorThread$1_run_handler");
                windowCallbackC2337301GUj.a = transmitHandler;
                Looper.loop();
            }
        });
        ThreadMethodProxy.setName(transmitThread, "RigDetectorWindowCallBack Thread Monitor");
        ThreadMethodProxy.start(transmitThread);
    }

    /* JADX WARN: Type inference failed for: r2v1, types: [X.1GUl] */
    public final void LIZLLL(String str, Bitmap bitmap, final Runnable runnable, final String str2) {
        try {
            Rect rect = (Rect) ((LinkedHashMap) C2335061GLt.LIZJ).get(str);
            if (rect != null && Build.VERSION.SDK_INT >= 26) {
                Window window = this.f;
                ?? r2 = new PixelCopy.OnPixelCopyFinishedListener() { // from class: X.1GUl
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i) {
                        if (i == 0) {
                            Intrinsics.checkNotNullExpressionValue(String.format("onPixelCopyFinished SUCCESS %s", Arrays.copyOf(new Object[]{str2}, 1)), "java.lang.String.format(format, *args)");
                            Runnable runnable2 = runnable;
                            if (runnable2 != null) {
                                runnable2.run();
                                return;
                            }
                            return;
                        }
                        Intrinsics.checkNotNullExpressionValue(String.format("onPixelCopyFinished Failed %s", Arrays.copyOf(new Object[]{str2}, 1)), "java.lang.String.format(format, *args)");
                        WindowCallbackC2337301GUj windowCallbackC2337301GUj = this.LIZ;
                        String str3 = String.format("PixelCopyFailed_%s", Arrays.copyOf(new Object[]{str2}, 1));
                        Intrinsics.checkNotNullExpressionValue(str3, "java.lang.String.format(format, *args)");
                        windowCallbackC2337301GUj.getClass();
                        WindowCallbackC2337301GUj.LIZJ(str3);
                    }
                };
                TransmitHandler transmitHandler = this.a;
                if (transmitHandler == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("handler");
                }
                LIZIZ(window, rect, bitmap, r2, transmitHandler);
            }
        } catch (Exception unused) {
            EventBody eventBodyWrapEnsure = EventBody.wrapEnsure(new StackTraceElement("java", "java", "RigDetectorWindowCallBack.kt", 119), "PixelCopyException", "PixelCopyException", "threadName", true, "EnsureNotReachHere", "LOG_TYPE_PUBLISH_FUSED_TEST");
            Intrinsics.checkExpressionValueIsNotNull(eventBodyWrapEnsure, "EventBody.wrapEnsure(ele…TYPE_PUBLISH_FUSED_TEST\")");
            EventUploadQueue.enqueue(eventBodyWrapEnsure);
        }
    }
}
