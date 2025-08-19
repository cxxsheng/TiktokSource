package com.bytedance.android.hook.window;

import O.O;
import X.C552601yr;
import X.C564070Lxa;
import X.InterfaceC564100Lxd;
import android.content.Context;
import android.os.Build;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.ALambdaS886S0100000_2;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class HookWindowHelper implements InterfaceC564100Lxd {
    public static WeakReference<Context> LIZLLL;
    public static final HookWindowHelper LIZ = new HookWindowHelper();
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(16));
    public static final List<WeakReference<InterfaceC564100Lxd>> LIZJ = new ArrayList();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(17));

    public static AppWindows LIZJ() {
        return (AppWindows) LIZIZ.getValue();
    }

    public static void LIZLLL(WeakReference weakRefEventListener) {
        Intrinsics.checkNotNullParameter(weakRefEventListener, "weakRefEventListener");
        try {
            if (Build.VERSION.SDK_INT >= 24) {
                List<WeakReference<InterfaceC564100Lxd>> list = LIZJ;
                final ALambdaS886S0100000_2 aLambdaS886S0100000_2 = new ALambdaS886S0100000_2(weakRefEventListener, (WeakReference<InterfaceC564100Lxd>) 16);
                ((ArrayList) list).removeIf(new Predicate(aLambdaS886S0100000_2) { // from class: X.0Lxe
                    public final /* synthetic */ Function1 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(aLambdaS886S0100000_2, "function");
                        this.LIZ = aLambdaS886S0100000_2;
                    }

                    @Override // java.util.function.Predicate
                    public final /* synthetic */ boolean test(Object obj) {
                        return ((Boolean) this.LIZ.invoke(obj)).booleanValue();
                    }
                });
                return;
            }
            CollectionsKt__MutableCollectionsKt.removeAll((List) LIZJ, (Function1) new ALambdaS886S0100000_2(weakRefEventListener, (WeakReference<InterfaceC564100Lxd>) 17));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.hoo.wi.hoo4", "remelis", "java/lang/Exception", ProfileManager.VERSION);
            String message = O.C("Try exception occur ", e.getMessage());
            Intrinsics.checkNotNullParameter(message, "message");
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }

    public static void LJ(Context context) {
        HookWindowHelper listener;
        Intrinsics.checkNotNullParameter(context, "context");
        LIZLLL = new WeakReference<>(context);
        if (LIZJ().LJIIIIZZ) {
            return;
        }
        synchronized (LIZJ()) {
            listener = LIZ;
            AppWindows appWindowsLIZJ = LIZJ();
            C552601yr reporterCenter = (C552601yr) LJ.getValue();
            Intrinsics.checkNotNullParameter(reporterCenter, "reporterCenter");
            appWindowsLIZJ.LJFF = reporterCenter;
            LIZJ().LJI(true);
        }
        try {
            AppWindows appWindowsLIZJ2 = LIZJ();
            Intrinsics.checkNotNullParameter(listener, "listener");
            appWindowsLIZJ2.LJI.remove(listener);
            LIZJ().LJI.add(listener);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.hoo.wi.hoo4", "stmowimanonc", "java/lang/Exception", ProfileManager.VERSION);
            String message = O.C("Try exception occur ", e.getMessage());
            Intrinsics.checkNotNullParameter(message, "message");
        }
    }

    @Override // X.InterfaceC564100Lxd
    public final void LIZ(Window window, View rootView, String pageName) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Iterator it = ((ArrayList) LIZJ).iterator();
        while (it.hasNext()) {
            InterfaceC564100Lxd interfaceC564100Lxd = (InterfaceC564100Lxd) ((Reference) it.next()).get();
            if (interfaceC564100Lxd != null) {
                interfaceC564100Lxd.LIZ(window, rootView, pageName);
            }
        }
    }

    @Override // X.InterfaceC564100Lxd
    public final void LIZIZ(Window window, View rootView, String pageName) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        C564070Lxa.LIZ(window, rootView, pageName);
        Iterator it = ((ArrayList) LIZJ).iterator();
        while (it.hasNext()) {
            InterfaceC564100Lxd interfaceC564100Lxd = (InterfaceC564100Lxd) ((Reference) it.next()).get();
            if (interfaceC564100Lxd != null) {
                interfaceC564100Lxd.LIZIZ(window, rootView, pageName);
            }
        }
    }

    @Override // X.InterfaceC564100Lxd
    public void onKeyEvent(Window window, View rootView, KeyEvent event) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(event, "event");
        C564070Lxa.onKeyEvent(this, window, rootView, event);
        Iterator<WeakReference<InterfaceC564100Lxd>> it = LIZJ.iterator();
        while (it.hasNext()) {
            InterfaceC564100Lxd interfaceC564100Lxd = it.next().get();
            if (interfaceC564100Lxd != null) {
                interfaceC564100Lxd.onKeyEvent(window, rootView, event);
            }
        }
    }

    @Override // X.InterfaceC564100Lxd
    public void onTouchEvent(Window window, View rootView, MotionEvent event) {
        Intrinsics.checkNotNullParameter(window, "window");
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(event, "event");
        C564070Lxa.onTouchEvent(this, window, rootView, event);
        Iterator<WeakReference<InterfaceC564100Lxd>> it = LIZJ.iterator();
        while (it.hasNext()) {
            InterfaceC564100Lxd interfaceC564100Lxd = it.next().get();
            if (interfaceC564100Lxd != null) {
                interfaceC564100Lxd.onTouchEvent(window, rootView, event);
            }
        }
    }
}
