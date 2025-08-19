package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.livesdk.TTLiveSDKContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.apm.ApmAgent;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.crash.Npth;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0aaL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C944820aaL extends AbsPreviewWidget {
    public final String p = "ApmAgentWidget";

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C930600aDP c930600aDPM6;
        super.onCreate();
        C04QB hostService = TTLiveSDKContext.getHostService();
        if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && (c930600aDPM6 = interfaceC1485280oe3LJIIIIZZ.m6()) != null && c930600aDPM6.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        ApmAgent.addPerfTag("anchor_top_flag", str);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C930600aDP c930600aDPM6;
        super.onDestroy();
        C04QB hostService = TTLiveSDKContext.getHostService();
        if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && (c930600aDPM6 = interfaceC1485280oe3LJIIIIZZ.m6()) != null && c930600aDPM6.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        ApmAgent.removePerfTag("anchor_top_flag", str);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        String str;
        InterfaceC1485280oe3 interfaceC1485280oe3LJIIIIZZ;
        C930600aDP c930600aDPM6;
        Map mapMutableMapOf = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("live_room_type", C0C7G.LIZ(liveMode)));
        C04QB hostService = TTLiveSDKContext.getHostService();
        if (hostService != null && (interfaceC1485280oe3LJIIIIZZ = ((C1486070ofK) hostService).LJIIIIZZ()) != null && (c930600aDPM6 = interfaceC1485280oe3LJIIIIZZ.m6()) != null && c930600aDPM6.LIZ) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        mapMutableMapOf.put("anchor_top_flag", str);
        Npth.addTags(mapMutableMapOf);
    }
}
