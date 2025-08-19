package X;

import android.app.Activity;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper;
import com.bytedance.android.live.feature.api.IFeatureService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.setting.AnchorPerformanceConfig;
import com.bytedance.android.livesdkapi.service.IPerformanceManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0AgR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C273160AgR {
    public LifecycleOwner LIZIZ;
    public Activity LIZJ;
    public long LIZ = -1;
    public int LIZLLL = -1;

    public final void LIZ() {
        IPerformanceManager iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager != null) {
            iPerformanceManager.setIsAnchor(false);
        }
        IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager2 != null) {
            iPerformanceManager2.setIsLive(false);
        }
        IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager3 != null) {
            iPerformanceManager3.startTimerMonitor(this.LIZLLL);
        }
        IPerformanceManager iPerformanceManager4 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
        if (iPerformanceManager4 != null) {
            iPerformanceManager4.onEnterRoom(null);
        }
        C21694319oY.LJI().LIZ(this.LIZJ);
    }

    public final void LIZIZ() {
        IPerformanceManager iPerformanceManager;
        if (this.LIZ >= 0 && this.LIZIZ != null && this.LIZJ != null) {
            IFeatureService iFeatureService = (IFeatureService) ServiceManager.getService(IFeatureService.class);
            if (iFeatureService != null) {
                iFeatureService.onLiveRoomFragmentCreate(null);
            }
            IPerformanceManager iPerformanceManager2 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager2 != null) {
                iPerformanceManager2.startLoadStallMonitor(this.LIZ);
            }
            IPerformanceManager iPerformanceManager3 = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class);
            if (iPerformanceManager3 != null) {
                iPerformanceManager3.startMkStallMonitor(this.LIZ);
            }
            C1132004Od c1132004Od = C1132004Od.LIZ;
            LifecycleOwner lifecycleOwner = this.LIZIZ;
            Intrinsics.checkNotNull(this.LIZJ);
            c1132004Od.getClass();
            lifecycleOwner.getLifecycle();
            LifecycleOwner lifecycleOwner2 = this.LIZIZ;
            Intrinsics.checkNotNull(this.LIZJ);
            lifecycleOwner2.getLifecycle();
            if (AnchorPerformanceConfig.open() && ServiceManager.getService(IPerformanceManager.class) != null && (iPerformanceManager = (IPerformanceManager) ServiceManager.getService(IPerformanceManager.class)) != null) {
                iPerformanceManager.setIsAnchor(false);
            }
            C273240AgZ.LIZ(C273240AgZ.LIZ.LIZIZ, this.LIZJ);
            int strategy = WidgetFrameworkOptHelper.getStrategy();
            if (strategy != 0) {
                if (strategy != 1) {
                    if (strategy != 2) {
                        if (strategy == 3) {
                            WidgetFrameworkOptHelper.LJFF();
                            return;
                        }
                        return;
                    }
                    C274470AiY.LIZ();
                    return;
                }
                WidgetFrameworkOptHelper.LJFF();
                return;
            }
            WidgetFrameworkOptHelper.LJFF();
        }
    }
}
