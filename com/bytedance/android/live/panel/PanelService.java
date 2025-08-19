package com.bytedance.android.live.panel;

import X.C04YG;
import X.C07YI;
import X.C1593950rTK;
import X.C1596640rXf;
import X.C1627510sLS;
import X.InterfaceC1596650rXg;
import X.InterfaceC1702406ep;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.SettingKey;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.core.utils.screen.FoldScreenUtils;
import com.bytedance.android.live.panel.panelobserver.PanelCoverObserver;
import com.bytedance.android.live.panel.panelobserver.PanelObserverType;
import com.bytedance.android.live.room.api.panel.IPanelService;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.livesdk.chatroom.MiddlewareRoomContext;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Action;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public class PanelService implements IPanelService {
    @Override // com.bytedance.android.live.room.api.panel.IPanelService
    public C07YI getPanelManager(C1627510sLS roomContext) {
        C1627510sLS value;
        MiddlewareRoomContext middlewareRoomContext;
        InterfaceC1702406ep<C1627510sLS> interfaceC1702406epPm1;
        Intrinsics.checkNotNullParameter(roomContext, "roomContext");
        if ((roomContext instanceof RoomContext) && (middlewareRoomContext = (MiddlewareRoomContext) roomContext) != null && (interfaceC1702406epPm1 = middlewareRoomContext.pm1()) != null) {
            value = interfaceC1702406epPm1.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof C07YI)) {
            return null;
        }
        return (C07YI) value;
    }

    @Override // com.bytedance.android.live.room.api.panel.IPanelService
    public C1627510sLS createPanelManager(C1627510sLS dataContext) {
        Integer value;
        Intrinsics.checkNotNullParameter(dataContext, "dataContext");
        Lazy lazy = PanelSetting.LIZ;
        C1593950rTK c1593950rTK = new SettingKey<Integer>() { // from class: X.0rTK
        };
        Integer value2 = c1593950rTK.getValue();
        boolean z = true;
        if ((value2 == null || value2.intValue() != 1) && ((value = c1593950rTK.getValue()) == null || value.intValue() != 2)) {
            z = false;
        }
        if (z && !PadConfigUtils.LIZJ() && !FoldScreenUtils.LJFF()) {
            final C1596640rXf c1596640rXf = new C1596640rXf();
            RxUtilKt.LIZIZ(c1596640rXf.Yk1().subscribe(new Action() { // from class: X.0rXd
                @Override // io.reactivex.functions.Action
                public final void run() {
                    C1596640rXf c1596640rXf2 = c1596640rXf;
                    C1596680rXj c1596680rXj = c1596640rXf2.c;
                    Map<PanelName, Map<Integer, InterfaceC1484970odY>> map = c1596680rXj.LIZ;
                    if (map != null) {
                        ((LinkedHashMap) map).clear();
                    }
                    c1596680rXj.LIZ = null;
                    Map<PanelObserverType, InterfaceC1596650rXg> map2 = c1596640rXf2.d;
                    if (map2 != null) {
                        Iterator it = ((LinkedHashMap) map2).entrySet().iterator();
                        while (it.hasNext()) {
                            ((InterfaceC1596650rXg) ((Map.Entry) it.next()).getValue()).destroy();
                        }
                    }
                    Map<PanelObserverType, InterfaceC1596650rXg> map3 = c1596640rXf2.d;
                    if (map3 != null) {
                        ((LinkedHashMap) map3).clear();
                    }
                    c1596640rXf2.d = null;
                    c1596640rXf.b.clear();
                }
            }), c1596640rXf.b);
            PanelCoverObserver panelCoverObserver = new PanelCoverObserver();
            if (c1596640rXf.d == null) {
                c1596640rXf.d = new LinkedHashMap();
            }
            PanelObserverType panelObserverType = PanelObserverType.CoverObserver;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("registerPanelObserver, type = ");
            sb.append(panelObserverType);
            ALogger.i("PanelManager", StringBuilderCache.release(sb));
            Map<PanelObserverType, InterfaceC1596650rXg> map = c1596640rXf.d;
            if (map != null) {
                map.put(panelObserverType, panelCoverObserver);
            }
            return c1596640rXf;
        }
        ALogger.i("PanelManager", "disable PanelManager");
        return null;
    }

    @Override // com.bytedance.android.live.room.api.panel.IPanelService
    public C07YI getPanelManager(DataCenter dataCenter, long j) {
        C1627510sLS value;
        InterfaceC1702406ep<C1627510sLS> interfaceC1702406epPm1;
        RoomContext.R9.getClass();
        RoomContext roomContextLIZ = C04YG.LIZ(j, dataCenter);
        if (roomContextLIZ != null && (interfaceC1702406epPm1 = roomContextLIZ.pm1()) != null) {
            value = interfaceC1702406epPm1.getValue();
        } else {
            value = null;
        }
        if (!(value instanceof C07YI)) {
            return null;
        }
        return (C07YI) value;
    }
}
