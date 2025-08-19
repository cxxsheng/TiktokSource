package com.bytedance.android.accessibilityLib_Core.processor;

import android.view.View;
import com.bytedance.android.accessibilityLib_Core.tool.AccessibilityCommonToolExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS310S0000000_13;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;

/* loaded from: classes6.dex */
public final class ViewTraverseProcessor {
    public static final Lazy LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(12));
    public static final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(13));
    public static boolean LIZJ = true;
    public static final WeakHashMap<View, WeakHashMap<View, Boolean>> LIZLLL = new WeakHashMap<>();
    public static final Lazy LJ = LazyKt__LazyJVMKt.lazy(AFLambdaS310S0000000_13.get$arr$(14));

    public static void LIZ(View activityRootView) {
        Intrinsics.checkNotNullParameter(activityRootView, "activityRootView");
        BuildersKt__Builders_commonKt.async$default((CoroutineScope) LJ.getValue(), null, null, new ViewTraverseProcessor$rootViewOut$1(activityRootView, null), 3, null);
    }

    public static void LIZIZ(View activityRootView, int i, TraverseFromType traverseFromType) {
        Intrinsics.checkNotNullParameter(activityRootView, "activityRootView");
        Intrinsics.checkNotNullParameter(traverseFromType, "traverseFromType");
        if (!LIZJ) {
            return;
        }
        try {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("traverseView rootView = ");
            sb.append(activityRootView);
            sb.append(", traverseFromType = ");
            sb.append(traverseFromType.name());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb));
            if ((traverseFromType == TraverseFromType.InternalVisitViewGlobalLayoutChange || traverseFromType == TraverseFromType.FragmentGlobalLayoutChange || traverseFromType == TraverseFromType.ActivityGlobalLayoutChange) && activityRootView.getWidth() == 0 && activityRootView.getHeight() == 0) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("width or height not valid,traverseFromType = ");
                sb2.append(traverseFromType.name());
                AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb2));
                return;
            }
            BuildersKt__Builders_commonKt.async$default((CoroutineScope) LJ.getValue(), null, null, new ViewTraverseProcessor$traverseView$1$1(new WeakReference(activityRootView), traverseFromType, i, null), 3, null);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.acc.pro13.vie18", "tra33v", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("Try exception occur ");
            sb3.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb3));
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("TraverseProcessor >>> visit view  exception = ");
            sb4.append(e.getMessage());
            AccessibilityCommonToolExtKt.LJ(StringBuilderCache.release(sb4));
        }
    }
}
