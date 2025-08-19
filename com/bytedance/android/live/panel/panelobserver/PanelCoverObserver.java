package com.bytedance.android.live.panel.panelobserver;

import X.C1596660rXh;
import X.C1596670rXi;
import X.InterfaceC1484970odY;
import X.InterfaceC1596650rXg;
import X.InterfaceC1596740rXp;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.panel.ActionType;
import com.bytedance.android.live.room.api.panel.PanelName;
import com.bytedance.android.live.room.api.panel.RemoveReason;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PanelCoverObserver implements InterfaceC1596650rXg {
    public Map<String, InterfaceC1596740rXp> LIZ;
    public Map<PanelName, C1596670rXi> LIZIZ;

    @Override // X.InterfaceC1596650rXg
    public final void destroy() {
        Map<String, InterfaceC1596740rXp> map = this.LIZ;
        if (map != null) {
            for (Map.Entry<String, InterfaceC1596740rXp> entry : map.entrySet()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("destroy, clear listener ");
                sb.append(entry.getKey());
                ALogger.i("PanelCoverObserver", StringBuilderCache.release(sb));
                entry.getValue().LIZ(RemoveReason.Destroy);
            }
        }
        Map<String, InterfaceC1596740rXp> map2 = this.LIZ;
        if (map2 != null) {
            map2.clear();
        }
        this.LIZ = null;
        Map<PanelName, C1596670rXi> map3 = this.LIZIZ;
        if (map3 != null) {
            map3.clear();
        }
        this.LIZIZ = null;
    }

    @Override // X.InterfaceC1596650rXg
    public final void LIZIZ(final InterfaceC1484970odY panelInfoProvider) {
        Intrinsics.checkNotNullParameter(panelInfoProvider, "panelInfoProvider");
        panelInfoProvider.LIZ(new Function1<Integer, Unit>() { // from class: com.bytedance.android.live.panel.panelobserver.PanelCoverObserver$onPanelOpen$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                C1596670rXi c1596670rXiLIZ = C1596660rXh.LIZ(panelInfoProvider, ActionType.Open, num.intValue());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onPanelOpen, panelInfo: ");
                sb.append(c1596670rXiLIZ);
                ALogger.i("PanelCoverObserver", StringBuilderCache.release(sb));
                Map<String, InterfaceC1596740rXp> map = this.LIZ;
                if (map != null) {
                    for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("onPanelOpen, listener name = ");
                        sb2.append(((InterfaceC1596740rXp) entry.getValue()).getName());
                        sb2.append(", panel name = ");
                        sb2.append(c1596670rXiLIZ.LIZ);
                        sb2.append(", panel id = ");
                        sb2.append(c1596670rXiLIZ.LIZIZ);
                        ALogger.i("PanelCoverObserver", StringBuilderCache.release(sb2));
                        ((InterfaceC1596740rXp) entry.getValue()).LJ(c1596670rXiLIZ);
                    }
                }
                PanelCoverObserver panelCoverObserver = this;
                if (panelCoverObserver.LIZIZ == null) {
                    panelCoverObserver.LIZIZ = new LinkedHashMap();
                }
                Map<PanelName, C1596670rXi> map2 = this.LIZIZ;
                if (map2 != null) {
                    map2.put(panelInfoProvider.LIZIZ(), c1596670rXiLIZ);
                }
                return Unit.INSTANCE;
            }
        }, new ALambdaS914S0100000_30(panelInfoProvider, 995));
    }

    @Override // X.InterfaceC1596650rXg
    public final void LIZ(List<? extends InterfaceC1484970odY> panelInfoProviders) {
        Intrinsics.checkNotNullParameter(panelInfoProviders, "panelInfoProviders");
        for (InterfaceC1484970odY interfaceC1484970odY : panelInfoProviders) {
            C1596670rXi c1596670rXiLIZ = C1596660rXh.LIZ(interfaceC1484970odY, ActionType.Close, -1);
            Map<String, InterfaceC1596740rXp> map = this.LIZ;
            if (map != null) {
                for (Map.Entry entry : ((LinkedHashMap) map).entrySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("onPanelClose, listener name = ");
                    sb.append(((InterfaceC1596740rXp) entry.getValue()).getName());
                    sb.append(", panel name = ");
                    sb.append(c1596670rXiLIZ.LIZ);
                    sb.append(", panel id - ");
                    sb.append(c1596670rXiLIZ.LIZIZ);
                    ALogger.i("PanelCoverObserver", StringBuilderCache.release(sb));
                    ((InterfaceC1596740rXp) entry.getValue()).LIZLLL(c1596670rXiLIZ);
                }
            }
            Map<PanelName, C1596670rXi> map2 = this.LIZIZ;
            if (map2 != null) {
                map2.remove(interfaceC1484970odY.LIZIZ());
            }
        }
    }
}
