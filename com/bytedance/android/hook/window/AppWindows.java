package com.bytedance.android.hook.window;

import X.C0WSZ;
import X.C552601yr;
import X.InterfaceC564100Lxd;
import X.InterfaceC833560WgB;
import X.WindowCallbackC1907250zce;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Configuration;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.ContextThemeWrapper;
import android.view.InputQueue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.hook.window.AppWindows;
import com.bytedance.android.hook.window.ab.AppWindowHookSyncOpt;
import com.bytedance.android.hook.window.report.ErrorType;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS139S0400000_20;
import kotlin.jvm.internal.ALambdaS545S0200000_20;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes14.dex */
public final class AppWindows {
    public Class<?> LIZ;
    public Object LIZIZ;
    public C552601yr LJFF;
    public InterfaceC833560WgB LJII;
    public boolean LJIIIIZZ;
    public final Map<Integer, WeakReference<Object>> LIZJ = new LinkedHashMap();
    public final Map<Integer, WeakReference<WindowCallbackC1907250zce>> LIZLLL = new LinkedHashMap();
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy((AppWindows$xiguaWindowCallbackClazz$2) new Function0<Class<?>>() { // from class: com.bytedance.android.hook.window.AppWindows$xiguaWindowCallbackClazz$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Class<?> invoke() {
            try {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("com.ixigua.commonui.view.window.WindowCallbackWrapper");
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.hoo.wi.AppWindows$xiguaWindowCallbackClazz$2", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                return null;
            }
        }
    });
    public final CopyOnWriteArrayList<InterfaceC564100Lxd> LJI = new CopyOnWriteArrayList<>();
    public final Lazy LJIIIZ = LazyKt__LazyJVMKt.lazy((AppWindows$mainHandler$2) new Function0<Handler>() { // from class: com.bytedance.android.hook.window.AppWindows$mainHandler$2
        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Handler invoke() {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "AppWindows$mainHandler$2_invoke");
            return transmitHandler;
        }
    });

    public final void LIZJ() {
        try {
            Class<?> cls = this.LIZ;
            if (cls == null) {
                Intrinsics.throwUninitializedPropertyAccessException("classWindowManagerGlobal");
                cls = null;
            }
            Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(cls.getDeclaredMethod("getWindowSession", new Class[0]), null, new Object[0]);
            Intrinsics.checkNotNullExpressionValue(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, "invoke(...)");
            this.LIZIZ = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke;
            Class<?> cls2 = objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke.getClass();
            Object objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance(cls2.getClassLoader(), cls2.getInterfaces(), new InvocationHandler() { // from class: X.0Wg9
                @Override // java.lang.reflect.InvocationHandler
                public final Object invoke(Object obj, Method method, Object[] objArr) {
                    Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                    if (objArr == null) {
                        Object obj2 = this.a.LIZIZ;
                        if (obj2 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("windowSession");
                            obj2 = Unit.INSTANCE;
                        }
                        objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj2, new Object[0]);
                    } else {
                        Object obj3 = this.a.LIZIZ;
                        if (obj3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("windowSession");
                            obj3 = Unit.INSTANCE;
                        }
                        objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj3, Arrays.copyOf(objArr, objArr.length));
                    }
                    String name = method.getName();
                    Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
                    if (StringsKt__StringsJVMKt.startsWith$default(name, "addToDisplay", false, 2, null)) {
                        try {
                            AppWindows appWindows = this.a;
                            Object obj4 = ((WeakReference) CollectionsKt___CollectionsKt.last(((LinkedHashMap) appWindows.LIZJ).values())).get();
                            if (obj4 != null) {
                                try {
                                    appWindows.LIZ(obj4);
                                } catch (Throwable th) {
                                    CatcherTrace.reportThrowable(th, "c.b.a.hoo.wi.app22", "ovrooadd4tdis1", "java/lang/Throwable", ProfileManager.VERSION);
                                    appWindows.LJFF(false, "onViewRootAddedToDisplay", ErrorType.HookExceptionThrow, th);
                                }
                                InterfaceC833560WgB interfaceC833560WgB = appWindows.LJII;
                                if (interfaceC833560WgB != null) {
                                    interfaceC833560WgB.LIZJ(obj4);
                                    return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                                }
                            }
                        } catch (Throwable th2) {
                            CatcherTrace.reportThrowable(th2, "c.b.a.hoo.wi.AppWindows$hookAddToDisplay$proxy$1", "inv1", "java/lang/Throwable", ProfileManager.VERSION);
                            this.a.LJFF(false, "onAddToDisplayCalled", ErrorType.HookExceptionThrow, th2);
                        }
                    }
                    return objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke2;
                }
            });
            Class<?> cls3 = this.LIZ;
            if (cls3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("classWindowManagerGlobal");
                cls3 = null;
            }
            Field declaredField = cls3.getDeclaredField("sWindowSession");
            declaredField.setAccessible(true);
            declaredField.set(null, objCom_ss_android_ugc_aweme_lancet_ProxyLancet_newProxyInstance);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.hoo.wi.app22", "hoatdis1", "java/lang/Throwable", ProfileManager.VERSION);
            th.getMessage();
            LJFF(false, "hookAddToDisplay", ErrorType.HookExceptionThrow, th);
        }
    }

    public final void LIZLLL() throws IllegalAccessException, NoSuchFieldException, NoSuchMethodException, SecurityException, IllegalArgumentException {
        Class<?> cls = this.LIZ;
        Class<?> cls2 = null;
        if (cls == null) {
            Intrinsics.throwUninitializedPropertyAccessException("classWindowManagerGlobal");
            cls = null;
        }
        Method declaredMethod = cls.getDeclaredMethod("getInstance", new Class[0]);
        declaredMethod.setAccessible(true);
        Object objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(declaredMethod, null, new Object[0]);
        ALambdaS545S0200000_20 aLambdaS545S0200000_20 = new ALambdaS545S0200000_20(this, objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke, 3);
        Lazy lazy = AppWindowHookSyncOpt.LIZ;
        if (((Boolean) AppWindowHookSyncOpt.LIZ.getValue()).booleanValue()) {
            Class<?> cls3 = this.LIZ;
            if (cls3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("classWindowManagerGlobal");
            } else {
                cls2 = cls3;
            }
            Field declaredField = cls2.getDeclaredField("mLock");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(objCom_ss_android_ugc_aweme_lancet_MethodLancet_invoke);
            Intrinsics.checkNotNull(obj);
            synchronized (obj) {
                aLambdaS545S0200000_20.invoke();
            }
            return;
        }
        aLambdaS545S0200000_20.invoke();
    }

    public static String LIZIZ(Window window) {
        Context context;
        if (window.getContext() instanceof ContextThemeWrapper) {
            Context context2 = window.getContext();
            Intrinsics.checkNotNull(context2, "null cannot be cast to non-null type android.view.ContextThemeWrapper");
            context = ((ContextWrapper) context2).getBaseContext();
        } else {
            context = window.getContext();
        }
        if (context instanceof Activity) {
            String simpleName = context.getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
            return simpleName;
        }
        return "";
    }

    public final void LJ(Object obj) {
        WindowCallbackC1907250zce windowCallbackC1907250zce;
        this.LIZJ.remove(Integer.valueOf(obj.hashCode()));
        WeakReference<WindowCallbackC1907250zce> weakReferenceRemove = this.LIZLLL.remove(Integer.valueOf(obj.hashCode()));
        if (this.LJIIIIZZ && weakReferenceRemove != null && (windowCallbackC1907250zce = weakReferenceRemove.get()) != null) {
            Window window = windowCallbackC1907250zce.b;
            Iterator<InterfaceC564100Lxd> it = this.LJI.iterator();
            while (it.hasNext()) {
                it.next().LIZ(window, windowCallbackC1907250zce.c, LIZIZ(window));
            }
        }
    }

    public final void LJI(boolean z) {
        this.LJIIIIZZ = z;
        if (z && this.LIZIZ == null) {
            try {
                Class<?> clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName = GlobalProxyLancet.com_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName("android.view.WindowManagerGlobal");
                Intrinsics.checkNotNullExpressionValue(clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName, "forName(...)");
                this.LIZ = clsCom_ss_android_ugc_aweme_plugin_lancet_MiraReflectLancet_forName;
                LIZJ();
                LIZLLL();
                Iterator it = ((LinkedHashMap) this.LIZJ).values().iterator();
                while (it.hasNext()) {
                    Object obj = ((WeakReference) it.next()).get();
                    if (obj != null) {
                        try {
                            LIZ(obj);
                        } catch (Throwable th) {
                            CatcherTrace.reportThrowable(th, "c.b.a.hoo.wi.app22", "ovrooadd4tdis1", "java/lang/Throwable", ProfileManager.VERSION);
                            LJFF(false, "onViewRootAddedToDisplay", ErrorType.HookExceptionThrow, th);
                        }
                        InterfaceC833560WgB interfaceC833560WgB = this.LJII;
                        if (interfaceC833560WgB != null) {
                            interfaceC833560WgB.LIZJ(obj);
                        }
                    }
                }
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.hoo.wi.app22", "inhoifnee1", "java/lang/Throwable", ProfileManager.VERSION);
                th2.getMessage();
                LJFF(false, "initHookIfNeeded", ErrorType.HookExceptionThrow, th2);
            }
        }
    }

    public final void LIZ(Object obj) throws IllegalAccessException, NoSuchFieldException, SecurityException, IllegalArgumentException {
        View view;
        final Context context;
        Window window;
        Field declaredField = obj.getClass().getDeclaredField("mView");
        declaredField.setAccessible(true);
        Object obj2 = declaredField.get(obj);
        if ((obj2 instanceof View) && (view = (View) obj2) != null) {
            String name = view.getClass().getName();
            Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
            if (!StringsKt__StringsKt.contains$default((CharSequence) name, (CharSequence) "DecorView", false, 2, (Object) null)) {
                return;
            }
            try {
                Field declaredField2 = view.getClass().getDeclaredField("mWindow");
                declaredField2.setAccessible(true);
                Object obj3 = declaredField2.get(view);
                Intrinsics.checkNotNull(obj3, "null cannot be cast to non-null type android.view.Window");
                window = (Window) obj3;
                if (window == null) {
                    return;
                }
            } catch (NoSuchFieldException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.hoo.wi.app22", "gwifdec2v", "java/lang/NoSuchFieldException", ProfileManager.VERSION);
                String name2 = view.getClass().getName();
                Intrinsics.checkNotNullExpressionValue(name2, "getName(...)");
                if (StringsKt__StringsKt.contains$default((CharSequence) name2, (CharSequence) "PopupDecorView", false, 2, (Object) null)) {
                    try {
                        WeakReference<Context> weakReference = HookWindowHelper.LIZLLL;
                        if (weakReference != null && (context = weakReference.get()) != null) {
                            Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.widget.FrameLayout");
                            final FrameLayout frameLayout = (FrameLayout) view;
                            window = new C0WSZ(context, frameLayout) { // from class: X.0WSa
                                public final FrameLayout LIZ;

                                @Override // android.view.Window
                                public final View getDecorView() {
                                    return this.LIZ;
                                }

                                @Override // android.view.Window
                                public final View peekDecorView() {
                                    return this.LIZ;
                                }

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    new Window(context) { // from class: X.0WSZ
                                        @Override // android.view.Window
                                        public final void addContentView(View view2, ViewGroup.LayoutParams layoutParams) {
                                        }

                                        @Override // android.view.Window
                                        public final void closeAllPanels() {
                                        }

                                        @Override // android.view.Window
                                        public final void closePanel(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final View getCurrentFocus() {
                                            return null;
                                        }

                                        @Override // android.view.Window
                                        public final int getNavigationBarColor() {
                                            return 0;
                                        }

                                        @Override // android.view.Window
                                        public final int getStatusBarColor() {
                                            return 0;
                                        }

                                        @Override // android.view.Window
                                        public final int getVolumeControlStream() {
                                            return 0;
                                        }

                                        @Override // android.view.Window
                                        public final void invalidatePanelMenu(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final boolean isFloating() {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean isShortcutKey(int i, KeyEvent keyEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final void onActive() {
                                        }

                                        @Override // android.view.Window
                                        public final void onConfigurationChanged(Configuration configuration) {
                                        }

                                        @Override // android.view.Window
                                        public final void openPanel(int i, KeyEvent keyEvent) {
                                        }

                                        @Override // android.view.Window
                                        public final boolean performContextMenuIdentifierAction(int i, int i2) {
                                            return true;
                                        }

                                        @Override // android.view.Window
                                        public final boolean performPanelIdentifierAction(int i, int i2, int i3) {
                                            return true;
                                        }

                                        @Override // android.view.Window
                                        public final boolean performPanelShortcut(int i, int i2, KeyEvent keyEvent, int i3) {
                                            return true;
                                        }

                                        @Override // android.view.Window
                                        public final void restoreHierarchyState(Bundle bundle) {
                                        }

                                        @Override // android.view.Window
                                        public final void setBackgroundDrawable(Drawable drawable) {
                                        }

                                        @Override // android.view.Window
                                        public final void setChildDrawable(int i, Drawable drawable) {
                                        }

                                        @Override // android.view.Window
                                        public final void setChildInt(int i, int i2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setContentView(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setContentView(View view2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setContentView(View view2, ViewGroup.LayoutParams layoutParams) {
                                        }

                                        @Override // android.view.Window
                                        public final void setDecorCaptionShade(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureDrawable(int i, Drawable drawable) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureDrawableAlpha(int i, int i2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureDrawableResource(int i, int i2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureDrawableUri(int i, Uri uri) {
                                        }

                                        @Override // android.view.Window
                                        public final void setFeatureInt(int i, int i2) {
                                        }

                                        @Override // android.view.Window
                                        public final void setNavigationBarColor(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setResizingCaptionDrawable(Drawable drawable) {
                                        }

                                        @Override // android.view.Window
                                        public final void setStatusBarColor(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setTitle(CharSequence charSequence) {
                                        }

                                        @Override // android.view.Window
                                        public final void setTitleColor(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final void setVolumeControlStream(int i) {
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchGenericMotionEvent(MotionEvent motionEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchKeyEvent(KeyEvent keyEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchKeyShortcutEvent(KeyEvent keyEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchTouchEvent(MotionEvent motionEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final boolean superDispatchTrackballEvent(MotionEvent motionEvent) {
                                            return false;
                                        }

                                        @Override // android.view.Window
                                        public final void takeInputQueue(InputQueue.Callback callback) {
                                        }

                                        @Override // android.view.Window
                                        public final void takeKeyEvents(boolean z) {
                                        }

                                        @Override // android.view.Window
                                        public final void takeSurface(SurfaceHolder.Callback2 callback2) {
                                        }

                                        @Override // android.view.Window
                                        public final void togglePanel(int i, KeyEvent keyEvent) {
                                        }

                                        @Override // android.view.Window
                                        public final Bundle saveHierarchyState() {
                                            return new Bundle();
                                        }

                                        @Override // android.view.Window
                                        public final LayoutInflater getLayoutInflater() {
                                            LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
                                            Intrinsics.checkNotNullExpressionValue(layoutInflaterFrom, "from(...)");
                                            return layoutInflaterFrom;
                                        }

                                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                        {
                                            super(context);
                                            Intrinsics.checkNotNullParameter(context, "context");
                                        }
                                    };
                                    Intrinsics.checkNotNullParameter(context, "context");
                                    Intrinsics.checkNotNullParameter(frameLayout, "decorView");
                                    this.LIZ = frameLayout;
                                }
                            };
                        } else {
                            return;
                        }
                    } catch (ClassCastException e2) {
                        CatcherTrace.reportThrowable(e2, "c.b.a.hoo.wi.app22", "gwifdec2v", "java/lang/ClassCastException", ProfileManager.VERSION);
                        return;
                    }
                } else {
                    return;
                }
            }
            Window.Callback callback = window.getCallback();
            if (callback != null) {
                WindowCallbackC1907250zce windowCallbackC1907250zce = new WindowCallbackC1907250zce(this, callback, window, view);
                this.LIZLLL.put(Integer.valueOf(obj.hashCode()), new WeakReference<>(windowCallbackC1907250zce));
                window.setCallback(windowCallbackC1907250zce);
            }
            if (this.LJIIIIZZ) {
                Iterator<InterfaceC564100Lxd> it = this.LJI.iterator();
                while (it.hasNext()) {
                    it.next().LIZIZ(window, view, LIZIZ(window));
                }
                LJFF(true, "default", ErrorType.Unknow, null);
            }
            final ALambdaS139S0400000_20 aLambdaS139S0400000_20 = new ALambdaS139S0400000_20(view, window, this, obj, 0);
            if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
                aLambdaS139S0400000_20.invoke();
            } else {
                ((Handler) this.LJIIIZ.getValue()).post(new Runnable() { // from class: X.0JZb
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        aLambdaS139S0400000_20.invoke();
                    }
                });
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0OER] */
    public final void LJFF(final boolean z, final String str, final ErrorType errorType, final Throwable th) {
        ?? r1 = new Object(z, str, errorType, th) { // from class: X.0OER
            public boolean LIZ;
            public String LIZIZ;
            public ErrorType LIZJ;
            public Throwable LIZLLL;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C0OER)) {
                    return false;
                }
                C0OER c0oer = (C0OER) obj;
                return this.LIZ == c0oer.LIZ && Intrinsics.areEqual(this.LIZIZ, c0oer.LIZIZ) && this.LIZJ == c0oer.LIZJ && Intrinsics.areEqual(this.LIZLLL, c0oer.LIZLLL);
            }

            public final int hashCode() {
                int iHashCode = (((((this.LIZ ? 1231 : 1237) * 31) + this.LIZIZ.hashCode()) * 31) + this.LIZJ.hashCode()) * 31;
                Throwable th2 = this.LIZLLL;
                return iHashCode + (th2 == null ? 0 : th2.hashCode());
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("HookAppWindowsResult(hookSuccess=");
                sb.append(this.LIZ);
                sb.append(", methodName=");
                sb.append(this.LIZIZ);
                sb.append(", errorType=");
                sb.append(this.LIZJ);
                sb.append(", throwable=");
                sb.append(this.LIZLLL);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(str, "methodName");
                Intrinsics.checkNotNullParameter(errorType, "errorType");
                this.LIZ = z;
                this.LIZIZ = str;
                this.LIZJ = errorType;
                this.LIZLLL = th;
            }
        };
        C552601yr c552601yr = this.LJFF;
        if (c552601yr != 0) {
            c552601yr.LIZ(r1);
        }
    }
}
