package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.v2.scene.StartLiveScene;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.foundation.IHostApp;
import com.bytedance.android.livesdk.HostAppMonitorService;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.monitor.LiveBroadcastLifecycleMonitor;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nek, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1447270nek extends AbsPreviewWidget {
    public final String p = "BroadcastLifecycleMonitorWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        LiveBroadcastLifecycleMonitor liveBroadcastLifecycleMonitor = LiveBroadcastLifecycleMonitor.LIZ;
        if (!LiveBroadcastLifecycleMonitor.LIZLLL && LiveBroadcastLifecycleMonitor.LJFF) {
            LiveBroadcastLifecycleMonitor.LJFF = false;
            Lazy<HostAppMonitorService> lazy = HostAppMonitorService.LIZLLL;
            C1887107Ko.LIZ().LIZIZ(LiveBroadcastLifecycleMonitor.LIZIZ);
            Disposable disposable = LiveBroadcastLifecycleMonitor.LJ;
            if (disposable != null) {
                disposable.dispose();
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        C1444870nas c1444870nas;
        super.onResume();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        C0QJJ initData = null;
        if (interfaceC1445080nbD != null) {
            initData = interfaceC1445080nbD.getInitData();
        }
        if ((initData instanceof C1444870nas) && (c1444870nas = (C1444870nas) initData) != null && c1444870nas.LJI && c1444870nas.LJII && C1559805wv.LIZ.getValue().booleanValue()) {
            return;
        }
        C672690QKa.LIZIZ();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String str;
        IHostApp iHostApp;
        Class hostActivity;
        IHostApp iHostApp2;
        List<Activity> allActivity;
        StartLiveScene startLiveScene;
        C1444870nas c1444870nasLJ;
        super.onCreate();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (!(interfaceC1445080nbD instanceof StartLiveScene) || (startLiveScene = (StartLiveScene) interfaceC1445080nbD) == null || (c1444870nasLJ = startLiveScene.LJ()) == null || (str = c1444870nasLJ.LIZ) == null) {
            str = "";
        }
        LiveBroadcastLifecycleMonitor liveBroadcastLifecycleMonitor = LiveBroadcastLifecycleMonitor.LIZ;
        LiveBroadcastLifecycleMonitor.LIZ();
        if (new SSettingKey<Boolean>() { // from class: X.0OqP
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue() && (iHostApp = (IHostApp) ServiceManager.getService(IHostApp.class)) != null && (hostActivity = iHostApp.getHostActivity(5)) != null && (iHostApp2 = (IHostApp) ServiceManager.getService(IHostApp.class)) != null && (allActivity = iHostApp2.getAllActivity()) != null) {
            Iterator<T> it = allActivity.iterator();
            int i = 0;
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next().getClass(), hostActivity)) {
                    i++;
                }
            }
            if (i > 0) {
                HashMap map = new HashMap();
                map.put("count", String.valueOf(i));
                map.put("shootway", str);
                C2359291HGy.LIZLLL().sendLog("livesdk_multi_broadcast_act_instance", map, C274780Aj3.class);
            }
        }
    }
}
