package X;

import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityEvent;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.lang.reflect.Field;
import java.util.HashMap;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1200, reason: invalid class name */
/* loaded from: classes35.dex */
public final class AnonymousClass1200 extends View.AccessibilityDelegate {
    public View.AccessibilityDelegate LIZ;
    public WeakReference<View> LIZIZ;
    public boolean LIZJ;
    public C12KP LIZLLL;

    public final void LIZ() {
        View view;
        WeakReference<View> weakReference = this.LIZIZ;
        if (weakReference != null && (view = weakReference.get()) != null) {
            view.setAccessibilityDelegate(this.LIZ);
        }
        WeakReference<View> weakReference2 = this.LIZIZ;
        if (weakReference2 != null) {
            weakReference2.clear();
        }
        this.LIZIZ = null;
        this.LIZ = null;
        this.LIZLLL = null;
        this.LIZJ = false;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final AccessibilityNodeProvider getAccessibilityNodeProvider(View view) {
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            return accessibilityDelegate.getAccessibilityNodeProvider(view);
        }
        return super.getAccessibilityNodeProvider(view);
    }

    public static View.AccessibilityDelegate LIZIZ(View view) throws SecurityException {
        Object objCreateFailure;
        try {
            objCreateFailure = View.class.getDeclaredField("mAccessibilityDelegate");
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.auto_tracker.co.ViewClickObserver", "getAccessibilityDelegateByReflection", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = null;
        }
        Field field = (Field) objCreateFailure;
        if (field != null) {
            field.setAccessible(true);
            try {
                Object obj = field.get(view);
                if (!(obj instanceof View.AccessibilityDelegate)) {
                    obj = null;
                }
                return (View.AccessibilityDelegate) obj;
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.auto_tracker.co.ViewClickObserver", "getAccessibilityDelegateByReflection", "java/lang/Throwable", ProfileManager.VERSION);
            }
        }
        return null;
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean dispatchPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            return accessibilityDelegate.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
        }
        return super.dispatchPopulateAccessibilityEvent(view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onInitializeAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.onInitializeAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onInitializeAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void onInitializeAccessibilityNodeInfo(View view, AccessibilityNodeInfo accessibilityNodeInfo) {
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        } else {
            super.onInitializeAccessibilityNodeInfo(view, accessibilityNodeInfo);
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public void onPopulateAccessibilityEvent(View view, AccessibilityEvent accessibilityEvent) {
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.onPopulateAccessibilityEvent(view, accessibilityEvent);
        } else {
            super.onPopulateAccessibilityEvent(view, accessibilityEvent);
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEventUnchecked(View view, AccessibilityEvent accessibilityEvent) {
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        } else {
            super.sendAccessibilityEventUnchecked(view, accessibilityEvent);
        }
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void sendAccessibilityEvent(View view, int i) {
        Map<String, Object> map;
        Map<String, Object> mapEmptyMap;
        Function0<Map<String, Object>> function0;
        Function0<Boolean> function02;
        Function0<Unit> function03;
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            accessibilityDelegate.sendAccessibilityEvent(view, i);
        } else {
            super.sendAccessibilityEvent(view, i);
        }
        if (i == 1) {
            C12KP c12kp = this.LIZLLL;
            if (c12kp != null && (function03 = c12kp.LJIIJ) != null) {
                function03.invoke();
            }
            C12KP c12kp2 = this.LIZLLL;
            if (c12kp2 != null && (map = c12kp2.LJI) != null) {
                HashMap map2 = new HashMap();
                map2.putAll(map);
                C12KP c12kp3 = this.LIZLLL;
                if (c12kp3 == null || (function02 = c12kp3.LJIIIIZZ) == null || !function02.invoke().booleanValue()) {
                    C12KP c12kp4 = this.LIZLLL;
                    if (c12kp4 == null || (function0 = c12kp4.LJIIL) == null || (mapEmptyMap = function0.invoke()) == null) {
                        mapEmptyMap = MapsKt__MapsKt.emptyMap();
                    }
                    if (true ^ mapEmptyMap.isEmpty()) {
                        map2.putAll(mapEmptyMap);
                    }
                    map2.put("auto_track_type", "click");
                    map2.put("auto_track_version", "v2");
                    C01XS.LIZ(map2);
                }
            }
        }
        super.sendAccessibilityEvent(view, i);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean onRequestSendAccessibilityEvent(ViewGroup viewGroup, View view, AccessibilityEvent accessibilityEvent) {
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            return accessibilityDelegate.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
        }
        return super.onRequestSendAccessibilityEvent(viewGroup, view, accessibilityEvent);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final boolean performAccessibilityAction(View view, int i, Bundle bundle) {
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null) {
            return accessibilityDelegate.performAccessibilityAction(view, i, bundle);
        }
        return super.performAccessibilityAction(view, i, bundle);
    }

    @Override // android.view.View.AccessibilityDelegate
    public final void addExtraDataToAccessibilityNodeInfo(View host, AccessibilityNodeInfo info, String extraDataKey, Bundle bundle) {
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(info, "info");
        Intrinsics.checkNotNullParameter(extraDataKey, "extraDataKey");
        View.AccessibilityDelegate accessibilityDelegate = this.LIZ;
        if (accessibilityDelegate != null && Build.VERSION.SDK_INT >= 26) {
            accessibilityDelegate.addExtraDataToAccessibilityNodeInfo(host, info, extraDataKey, bundle);
        } else {
            super.addExtraDataToAccessibilityNodeInfo(host, info, extraDataKey, bundle);
        }
    }
}
