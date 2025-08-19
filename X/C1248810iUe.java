package X;

import androidx.lifecycle.DefaultLifecycleObserver;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.timon.douyin.config.UITrackerConfig;
import com.bytedance.timon_monitor_api.pipeline.UIActionData;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iUe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1248810iUe implements DefaultLifecycleObserver, ByteXGenericLifecycleObserver {
    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onDestroy(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStart(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final /* synthetic */ void onStop(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "owner");
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onCreate(LifecycleOwner lifecycleOwner) {
        if (UITrackerConfig.LJ && UITrackerConfig.LIZ) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("life_cycle_phase", "app_start");
            C1248770iUa.LIZ(new UIActionData("App_LifeCycle", System.currentTimeMillis(), linkedHashMap));
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onPause(LifecycleOwner lifecycleOwner) {
        if (UITrackerConfig.LJ && UITrackerConfig.LIZ) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("life_cycle_phase", "app_background");
            C1248770iUa.LIZ(new UIActionData("App_LifeCycle", System.currentTimeMillis(), linkedHashMap));
        }
    }

    @Override // androidx.lifecycle.DefaultLifecycleObserver
    public final void onResume(LifecycleOwner lifecycleOwner) {
        if (UITrackerConfig.LJ && UITrackerConfig.LIZ) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("life_cycle_phase", "app_foreground");
            C1248770iUa.LIZ(new UIActionData("App_LifeCycle", System.currentTimeMillis(), linkedHashMap));
        }
    }
}
