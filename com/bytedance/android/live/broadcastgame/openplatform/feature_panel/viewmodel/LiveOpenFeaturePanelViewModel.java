package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel;

import X.C1461930o2O;
import X.C1462200o2p;
import X.C1462500o3J;
import X.C1463150o4M;
import X.InterfaceC1162704Zy;
import X.InterfaceC1462480o3H;
import X.InterfaceC1463240o4V;
import X.InterfaceC1464620o6j;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.openplatform.api.model.shelf.ShelfInfo;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class LiveOpenFeaturePanelViewModel extends AbsOpenFeaturePanelViewModel implements Observer<KVData> {
    public InterfaceC1462480o3H B;
    public final Lazy C = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 429));
    public final Lazy D = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(243));
    public boolean E;

    @Override // X.InterfaceC1463870o5W
    public final boolean isInLive() {
        return true;
    }

    @Override // com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel
    public final InterfaceC1463240o4V Yk1() {
        return (InterfaceC1463240o4V) this.C.getValue();
    }

    @Override // com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel
    public final InterfaceC1464620o6j<InteractEntranceCell, ?> dl1() {
        return (InterfaceC1464620o6j) this.D.getValue();
    }

    @Override // X.InterfaceC1463870o5W
    public final boolean Xt() {
        InterfaceC1162704Zy<ShelfInfo> interfaceC1162704ZyZk1;
        ShelfInfo value;
        C1462200o2p.o.getClass();
        C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
        if (c1462200o2pLIZ != null && (interfaceC1162704ZyZk1 = c1462200o2pLIZ.Zk1()) != null && (value = interfaceC1162704ZyZk1.getValue()) != null && value.f == 1) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel
    public final void fl1(C1463150o4M data) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1462480o3H interfaceC1462480o3H = this.B;
        if (interfaceC1462480o3H != null) {
            interfaceC1462480o3H.LIZJ();
        }
        super.fl1(data);
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        String key2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (!Intrinsics.areEqual(key, "data_link_state")) {
            if (kVData != null) {
                key2 = kVData.getKey();
            }
            if (!Intrinsics.areEqual(key2, "data_join_channel_finished")) {
                return;
            }
        }
        bl1().LIZJ();
    }

    @Override // com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel
    public final void gl1(List<List<C1462500o3J>> groupIconList, List<String> groupNameList, List<List<C1462500o3J>> tabIconList, List<String> tabNameList, boolean z) {
        Intrinsics.checkNotNullParameter(groupIconList, "groupIconList");
        Intrinsics.checkNotNullParameter(groupNameList, "groupNameList");
        Intrinsics.checkNotNullParameter(tabIconList, "tabIconList");
        Intrinsics.checkNotNullParameter(tabNameList, "tabNameList");
        InterfaceC1462480o3H interfaceC1462480o3H = this.B;
        if (interfaceC1462480o3H != null) {
            interfaceC1462480o3H.LIZJ();
        }
        super.gl1(groupIconList, groupNameList, tabIconList, tabNameList, z);
    }
}
