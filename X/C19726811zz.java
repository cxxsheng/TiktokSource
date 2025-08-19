package X;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.reflect.Reflect;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.11zz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19726811zz extends View.AccessibilityDelegate {
    public final String LIZ = "GPViewClickObserver";
    public View.AccessibilityDelegate LIZIZ;
    public Function1<? super View, Unit> LIZJ;
    public WeakReference<View> LIZLLL;
    public boolean LJ;
    public int LJFF;
    public int LJI;
    public int LJII;
    public int LJIIIIZZ;

    public final void LIZIZ() {
        View view;
        WeakReference<View> weakReference = this.LIZLLL;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setAccessibilityDelegate(this.LIZIZ);
        }
        WeakReference<View> weakReference2 = this.LIZLLL;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.LIZLLL = null;
        this.LIZJ = null;
        this.LIZIZ = null;
        this.LJ = false;
    }

    public final void LIZ(int i) {
        if (i > 1 && !(this.LIZIZ instanceof C19726811zz)) {
            GameCPLogger.LJ(this.LIZ, "infinite loop method call in AccessibilityDelegate");
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View host) {
        AccessibilityNodeProvider accessibilityNodeProvider;
        Intrinsics.checkNotNullParameter(host, "host");
        int i = this.LJFF + 1;
        this.LJFF = i;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && i <= 1) {
            accessibilityNodeProvider = accessibilityDelegate.getAccessibilityNodeProvider(host);
        } else {
            accessibilityNodeProvider = super.getAccessibilityNodeProvider(host);
        }
        LIZ(this.LJFF);
        this.LJFF = 0;
        return accessibilityNodeProvider;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean dispatchPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
        boolean zDispatchPopulateAccessibilityEvent;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LJIIIIZZ + 1;
        this.LJIIIIZZ = i;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && i <= 1) {
            zDispatchPopulateAccessibilityEvent = accessibilityDelegate.dispatchPopulateAccessibilityEvent(host, event);
        } else {
            zDispatchPopulateAccessibilityEvent = super.dispatchPopulateAccessibilityEvent(host, event);
        }
        LIZ(this.LJIIIIZZ);
        this.LJIIIIZZ = 0;
        return zDispatchPopulateAccessibilityEvent;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LJI + 1;
        this.LJI = i;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && i <= 1) {
            accessibilityDelegate.onInitializeAccessibilityEvent(host, event);
        } else {
            super.onInitializeAccessibilityEvent(host, event);
        }
        LIZ(this.LJI);
        this.LJI = 0;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View host, AccessibilityNodeInfo info) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        int i = this.LJFF + 1;
        this.LJFF = i;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && i <= 1) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(host, info);
        } else {
            super.onInitializeAccessibilityNodeInfo(host, info);
        }
        LIZ(this.LJFF);
        this.LJFF = 0;
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LJFF + 1;
        this.LJFF = i;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && i <= 1) {
            accessibilityDelegate.onPopulateAccessibilityEvent(host, event);
        } else {
            super.onPopulateAccessibilityEvent(host, event);
        }
        LIZ(this.LJFF);
        this.LJFF = 0;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(View host, int i) {
        Function1<? super View, Unit> function1;
        View view;
        Intrinsics.checkNotNullParameter(host, "host");
        int i2 = this.LJFF + 1;
        this.LJFF = i2;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && i2 <= 1) {
            accessibilityDelegate.sendAccessibilityEvent(host, i);
        } else {
            super.sendAccessibilityEvent(host, i);
        }
        LIZ(this.LJFF);
        this.LJFF = 0;
        if (i == 1 && (function1 = this.LIZJ) != null) {
            WeakReference<View> weakReference = this.LIZLLL;
            if (weakReference != null && (view = weakReference.get()) != null) {
                host = view;
            }
            function1.invoke(host);
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEventUnchecked(View host, AccessibilityEvent event) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LJFF + 1;
        this.LJFF = i;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && i <= 1) {
            accessibilityDelegate.sendAccessibilityEventUnchecked(host, event);
        } else {
            super.sendAccessibilityEventUnchecked(host, event);
        }
        LIZ(this.LJFF);
        this.LJFF = 0;
    }

    public final void LIZJ(View view, Function1<? super View, Unit> observer) {
        View.AccessibilityDelegate accessibilityDelegate;
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(observer, "observer");
        if (Build.VERSION.SDK_INT >= 29) {
            accessibilityDelegate = view.getAccessibilityDelegate();
        } else {
            try {
                accessibilityDelegate = (View.AccessibilityDelegate) Reflect.on(view).get("mAccessibilityDelegate", View.AccessibilityDelegate.class);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.g.com.tr.mon.gpv1", "gvaccdel7", "java/lang/Throwable", ProfileManager.VERSION);
                String str = this.LIZ;
                String message = th.getMessage();
                if (message == null) {
                    message = "reflect error";
                }
                GameCPLogger.LIZIZ(str, message);
                accessibilityDelegate = null;
            }
        }
        this.LIZIZ = accessibilityDelegate;
        view.setAccessibilityDelegate(this);
        this.LIZLLL = new WeakReference<>(view);
        this.LIZJ = observer;
        this.LJ = true;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean onRequestSendAccessibilityEvent(ViewGroup host, View child, AccessibilityEvent event) {
        boolean zOnRequestSendAccessibilityEvent;
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(child, "child");
        Intrinsics.checkNotNullParameter(event, "event");
        int i = this.LJII + 1;
        this.LJII = i;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && i <= 1) {
            zOnRequestSendAccessibilityEvent = accessibilityDelegate.onRequestSendAccessibilityEvent(host, child, event);
        } else {
            zOnRequestSendAccessibilityEvent = super.onRequestSendAccessibilityEvent(host, child, event);
        }
        LIZ(this.LJII);
        this.LJII = 0;
        return zOnRequestSendAccessibilityEvent;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View host, int i, Bundle bundle) {
        boolean zPerformAccessibilityAction;
        Intrinsics.checkNotNullParameter(host, "host");
        int i2 = this.LJFF + 1;
        this.LJFF = i2;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && i2 <= 1) {
            zPerformAccessibilityAction = accessibilityDelegate.performAccessibilityAction(host, i, bundle);
        } else {
            zPerformAccessibilityAction = super.performAccessibilityAction(host, i, bundle);
        }
        LIZ(this.LJFF);
        this.LJFF = 0;
        return zPerformAccessibilityAction;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void addExtraDataToAccessibilityNodeInfo(View host, AccessibilityNodeInfo info, String extraDataKey, Bundle bundle) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(extraDataKey, "extraDataKey");
        int i = this.LJFF + 1;
        this.LJFF = i;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZIZ;
        if (accessibilityDelegate != null && Build.VERSION.SDK_INT >= 26 && i <= 1) {
            accessibilityDelegate.addExtraDataToAccessibilityNodeInfo(host, info, extraDataKey, bundle);
        } else {
            super.addExtraDataToAccessibilityNodeInfo(host, info, extraDataKey, bundle);
        }
        LIZ(this.LJFF);
        this.LJFF = 0;
    }
}
