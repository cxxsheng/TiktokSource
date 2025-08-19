package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.ies.popviewmanager.PopViewManagerDelegate;
import com.bytedance.ies.popviewmanager.triggerbarrier.PopViewShowingManager;
import com.ss.android.ugc.aweme.GoldBoosterKtxKt;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.ab.DialogPopViewErrorMonitorGapTimeExp;
import com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.MonitorScene;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Collection;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XbW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C856150XbW {
    public static final int LIZ = ((Number) DialogPopViewErrorMonitorGapTimeExp.LIZ.getValue()).intValue() * 1000;
    public static final Set<String> LIZIZ = new LinkedHashSet();

    public static void LIZ(final MonitorScene monitorScene) {
        PopViewManagerDelegate popViewManagerDelegate = PopViewManagerDelegate.LIZ;
        if (!PopViewShowingManager.LJ()) {
            return;
        }
        GoldBoosterKtxKt.getMainThreadHandler().postDelayed(new Runnable() { // from class: X.0XbX
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C112J c112j;
                LifecycleOwner lifecycleOwner;
                Lifecycle lifecycle;
                Lifecycle.State currentState;
                PopViewManagerDelegate popViewManagerDelegate2 = PopViewManagerDelegate.LIZ;
                Collection collectionValues = PopViewShowingManager.LIZIZ().values();
                Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
                List<C856290Xbk> list = CollectionsKt___CollectionsKt.toList(collectionValues);
                if (list.isEmpty()) {
                    return;
                }
                MonitorScene monitorScene2 = monitorScene;
                for (C856290Xbk c856290Xbk : list) {
                    Set<String> set = C856150XbW.LIZIZ;
                    if (!set.contains(c856290Xbk.LIZIZ) && (c112j = c856290Xbk.LJ.get()) != null && (lifecycleOwner = c112j.LIZIZ) != null && (lifecycle = lifecycleOwner.getLifecycle()) != null && (currentState = lifecycle.getCurrentState()) != null && currentState.isAtLeast(Lifecycle.State.RESUMED)) {
                        long jCurrentTimeMillis = System.currentTimeMillis() - c856290Xbk.LIZ;
                        if (jCurrentTimeMillis > C856150XbW.LIZ) {
                            set.add(c856290Xbk.LIZIZ);
                            TrackerAttributionWrapper.mobClickHelperOnEventV3("popview_block", (Map<String, String>) MapsKt__MapsKt.mapOf(TuplesKt.to("block_task_id", c856290Xbk.LIZIZ), TuplesKt.to("block_time", String.valueOf(jCurrentTimeMillis)), TuplesKt.to("mob_scene", monitorScene2.getValue())), "com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.PopViewErrorMonitorHelper", "com.ss.android.ugc.aweme.homepage.dialog_monitor.manager.PopViewErrorMonitorHelper", "mobBlock", "(Ljava/lang/String;JLcom/ss/android/ugc/aweme/homepage/dialog_monitor/manager/MonitorScene;)V", "0");
                        }
                    }
                }
            }
        }, 50L);
    }
}
