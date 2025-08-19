package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.core.utils.DataCenterExtensionsKt;
import com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05tE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1536905tE extends MiddlewareRoomWidget implements Observer<KVData> {
    public InterfaceC1540405tn a;

    @Override // com.bytedance.android.livesdk.chatroom.widget.MiddlewareRoomWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        C1633706Lc.LIZLLL(this);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.a = null;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        super.onCreate();
        C1633706Lc.LIZJ(this);
        this.a = C1572805z1.LIZIZ(getComponentContext());
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null) {
            dataCenter.observeForever("cmd_send_priority_widget_load_track", this);
        }
        DataCenter dataCenter2 = this.dataCenter;
        if (dataCenter2 != null) {
            dataCenter2.observeForever("cmd_widget_loaded", this);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00c7  */
    @Override // androidx.lifecycle.Observer
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void onChanged(java.lang.Object r10) {
        /*
            r9 = this;
            com.bytedance.ies.sdk.widgets.KVData r10 = (com.bytedance.ies.sdk.widgets.KVData) r10
            X.05tn r0 = r9.a
            r6 = 1
            if (r0 == 0) goto L61
            boolean r0 = r0.Qj0()
            if (r0 != r6) goto L61
            r3 = 0
            if (r10 == 0) goto L61
            java.lang.String r2 = r10.getKey()
            if (r2 == 0) goto L61
            int r1 = r2.hashCode()
            r0 = -1836833765(0xffffffff9284241b, float:-8.339272E-28)
            java.lang.String r4 = "get(...)"
            java.lang.String r5 = "widget_load_start_time"
            r7 = 0
            if (r1 == r0) goto L62
            r0 = 2125823940(0x7eb57fc4, float:1.2062683E38)
            if (r1 != r0) goto L61
            java.lang.String r0 = "cmd_send_priority_widget_load_track"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L61
            java.lang.Object r0 = r10.getData(r3)
            java.lang.Integer r0 = (java.lang.Integer) r0
            if (r0 == 0) goto L61
            int r6 = r0.intValue()
            boolean r0 = X.C284470Ayg.LIZLLL()
            if (r0 == 0) goto L61
            long r1 = android.os.SystemClock.elapsedRealtime()
            com.bytedance.ies.sdk.widgets.DataCenter r3 = r9.dataCenter
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            java.lang.Object r0 = r3.get(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.lang.Number r0 = (java.lang.Number) r0
            long r3 = r0.longValue()
            long r1 = r1 - r3
            java.lang.String r0 = "livesdk_framework_loading_duration"
            r9.Ig(r6, r1, r0)
        L61:
            return
        L62:
            java.lang.String r0 = "cmd_widget_loaded"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L61
            boolean r0 = X.C1536305t8.LIZ(r10)
            if (r0 == 0) goto L61
            int r1 = com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper.getStrategy()
            if (r1 == r6) goto Lc7
            r0 = 2
            if (r1 == r0) goto Lc3
            r0 = 3
            if (r1 == r0) goto Lc7
        L7c:
            java.lang.Class<com.bytedance.android.livesdkapi.service.IPerformanceManager> r0 = com.bytedance.android.livesdkapi.service.IPerformanceManager.class
            com.bytedance.android.live.base.IService r2 = com.bytedance.android.live.utility.ServiceManager.getService(r0)
            com.bytedance.android.livesdkapi.service.IPerformanceManager r2 = (com.bytedance.android.livesdkapi.service.IPerformanceManager) r2
            if (r2 == 0) goto L9c
            com.bytedance.ies.sdk.widgets.DataCenter r0 = r9.dataCenter
            if (r0 == 0) goto Lc0
            com.bytedance.android.livesdkapi.depend.model.live.Room r0 = com.bytedance.android.live.core.utils.DataCenterExtensionsKt.room(r0)
            if (r0 == 0) goto Lc0
            long r0 = r0.getId()
        L94:
            r2.forceStopLoadStallMonitor(r0)
            java.lang.String r0 = "live_enter_room"
            r2.onModuleStop(r0)
        L9c:
            long r2 = android.os.SystemClock.elapsedRealtime()
            com.bytedance.ies.sdk.widgets.DataCenter r1 = r9.dataCenter
            java.lang.Long r0 = java.lang.Long.valueOf(r7)
            java.lang.Object r0 = r1.get(r5, r0)
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r0, r4)
            java.lang.Number r0 = (java.lang.Number) r0
            long r0 = r0.longValue()
            long r2 = r2 - r0
            r1 = -1
            java.lang.String r0 = "livesdk_all_components_loading_duration"
            r9.Ig(r1, r2, r0)
            X.04Od r0 = X.C1132004Od.LIZ
            r0.getClass()
            return
        Lc0:
            r0 = 0
            goto L94
        Lc3:
            X.C274470AiY.LIZIZ()
            goto L7c
        Lc7:
            com.bytedance.android.live.core.performance.fwatchdog.WidgetFrameworkOptHelper.stopFWatchDog()
            goto L7c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1536905tE.onChanged(java.lang.Object):void");
    }

    public final void Ig(int i, long j, String str) {
        String str2;
        String str3;
        String str4;
        Room room;
        HashMap map = new HashMap();
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C274780Aj3.class);
        if (filter == null || !(filter instanceof C274770Aj2)) {
            str2 = "";
            str3 = "";
        } else {
            AbstractC1816306xC abstractC1816306xC = (AbstractC1816306xC) filter;
            if (!abstractC1816306xC.LIZ.containsKey("enter_from_merge") || (str3 = abstractC1816306xC.LIZ.get("enter_from_merge")) == null) {
                str3 = "";
            }
            if (!abstractC1816306xC.LIZ.containsKey("enter_method") || (str2 = abstractC1816306xC.LIZ.get("enter_method")) == null) {
                str2 = "";
            }
        }
        map.put("enter_from_merge", str3);
        map.put("enter_method", str2);
        DataCenter dataCenter = this.dataCenter;
        if (dataCenter != null && (room = DataCenterExtensionsKt.room(dataCenter)) != null) {
            if (room.getOwner() != null) {
                String idStr = room.getOwner().getIdStr();
                Intrinsics.checkNotNullExpressionValue(idStr, "getIdStr(...)");
                map.put("anchor_id", idStr);
            }
            String strValueOf = String.valueOf(room.getId());
            String strLIZ = C0C7G.LIZ(room.getStreamType());
            map.put("room_id", strValueOf);
            map.put("live_type", strLIZ);
        }
        map.put("duration", String.valueOf(j));
        map.put("action_type", this.dataCenter.get("log_action_type", ""));
        if (i != -1) {
            map.put("level", String.valueOf(i));
        }
        InterfaceC1540405tn interfaceC1540405tnLIZIZ = C1572805z1.LIZIZ(getComponentContext());
        if (interfaceC1540405tnLIZIZ != null && interfaceC1540405tnLIZIZ.LP0()) {
            str4 = ProfileManager.VERSION;
        } else {
            str4 = "0";
        }
        map.put("is_anchor", str4);
        C2359291HGy.LIZLLL().sendLog(str, map, new Object[0]);
    }
}
