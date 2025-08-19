package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.monitor.NewMonitorDepend;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.livesdk.config.setting.NewStartLiveFragmentConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0ncz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1446180ncz extends AbsPreviewWidget {
    public final String p = "PreviewTraceMonitorWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        NewBroadcastMonitor.LJIIIZ(NewBroadcastMonitor.SERVICE.SERVICE_START_LIVE_FRAGMENT_RESUME);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onPause() {
        super.onPause();
        Boolean bool = NewBroadcastMonitor.LIZ;
        NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_START_LIVE_FRAGMENT_PAUSE, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("start_live_page_mode", "single_page")));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() throws IllegalAccessException, IllegalArgumentException {
        C0QJJ initData;
        C1444870nas c1444870nas;
        String str;
        C0QJJ initData2;
        String str2;
        String str3;
        C1444870nas c1444870nas2;
        super.onCreate();
        Boolean bool = NewBroadcastMonitor.LIZ;
        NewBroadcastMonitor.LIZIZ = NewMonitorDepend.LIZ;
        NewBroadcastMonitor.LJII();
        Pair[] pairArr = new Pair[4];
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null) {
            initData = interfaceC1445080nbD.getInitData();
        } else {
            initData = null;
        }
        if (initData instanceof C1444870nas) {
            c1444870nas = (C1444870nas) initData;
        } else {
            c1444870nas = null;
        }
        if (c1444870nas != null && c1444870nas.LJI) {
            str = "single_page";
        } else {
            str = "take_page";
        }
        pairArr[0] = TuplesKt.to("start_live_page_mode", str);
        InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
        if (interfaceC1445080nbD2 != null) {
            initData2 = interfaceC1445080nbD2.getInitData();
        } else {
            initData2 = null;
        }
        if ((initData2 instanceof C1444870nas) && (c1444870nas2 = (C1444870nas) initData2) != null && c1444870nas2.LJIIIIZZ) {
            str2 = "quick_start";
        } else {
            str2 = "";
        }
        pairArr[1] = TuplesKt.to("quick_start_mode", str2);
        pairArr[2] = TuplesKt.to("is_new_page", ProfileManager.VERSION);
        Lazy lazy = NewStartLiveFragmentConfig.LIZ;
        if (NewStartLiveFragmentConfig.LIZ(null)) {
            str3 = "stream_reuse";
        } else {
            str3 = "none";
        }
        pairArr[3] = TuplesKt.to("special_mode", str3);
        NewBroadcastMonitor.LJIIJ(NewBroadcastMonitor.SERVICE.SERVICE_START_LIVE_FRAGMENT_CREATE, MapsKt__MapsKt.mapOf(pairArr));
    }
}
