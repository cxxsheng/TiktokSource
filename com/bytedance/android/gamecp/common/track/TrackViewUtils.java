package com.bytedance.android.gamecp.common.track;

import X.C19696311v4;
import android.view.View;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class TrackViewUtils {
    public static final TrackViewUtils LIZ = new TrackViewUtils();
    public static final WeakHashMap<View, WeakReference<View>> LIZIZ = new WeakHashMap<>();
    public static final WeakHashMap<View, WeakReference<View>> LIZJ = new WeakHashMap<>();

    public static String LIZ(Object obj) {
        Intrinsics.checkNotNullParameter(obj, "obj");
        return String.valueOf(obj.hashCode());
    }

    public static View LIZLLL(View view) {
        return LIZJ(LIZJ, view, new TrackViewUtils$getShowSetRootView$1(LIZ));
    }

    public static View LIZIZ(View view) {
        if (view == null) {
            return null;
        }
        try {
            return LIZJ(LIZIZ, view, new TrackViewUtils$getPageParamNodeRootView$1(LIZ));
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.com.tr.tra52", "gpagparnodroov", "java/lang/Exception", ProfileManager.VERSION);
            String message = e.getMessage();
            if (message == null) {
                message = "getPageParamNodeRootView failure";
            }
            GameCPLogger.LIZIZ("TrackViewUtils", message);
            return null;
        }
    }

    public static View LIZJ(WeakHashMap weakHashMap, View view, Function1 function1) {
        View view2;
        Reference reference = (Reference) weakHashMap.get(view);
        if (reference != null && (view2 = (View) reference.get()) != null) {
            return view2;
        }
        if (!view.isAttachedToWindow() && view.getParent() == null && !C19696311v4.LIZIZ(view)) {
            GameCPLogger.LJ("TrackViewUtils", "view not add to view tree, cannot find rootView");
        }
        View view3 = view;
        while (!((Boolean) function1.invoke(view3)).booleanValue()) {
            Object parent = view3.getParent();
            if (!(parent instanceof View)) {
                return null;
            }
            view3 = (View) parent;
            if (view3 == null) {
                return view3;
            }
        }
        weakHashMap.put(view, new WeakReference(view3));
        return view3;
    }
}
