package com.bytedance.android.live.openplatform.impl.miniappanchor.choose.page;

import X.AbstractC1472860oK1;
import X.C1333790khi;
import X.C1461930o2O;
import X.C1462200o2p;
import X.C1468990oDm;
import X.C1469180oE5;
import X.C1469280oEF;
import X.C1472830oJy;
import X.C1472840oJz;
import X.C1472850oK0;
import X.C2359291HGy;
import X.InterfaceC1162204Zt;
import X.InterfaceC1462190o2o;
import X.InterfaceC1469000oDn;
import X.InterfaceC1469380oEP;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.openplatform.api.constant.LaunchParamConstant$Scene;
import com.bytedance.android.live.openplatform.impl.base.OpenPlatformAnchorServiceImpl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.model.MiniAppEntranceCell;
import com.bytedance.android.live.openplatform.impl.miniappanchor.choose.scope.MiniAppChooseScope;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public final class MiniAppEntranceClickHandler {
    public InterfaceC1469380oEP LIZ;

    public MiniAppEntranceClickHandler() {
        OpenPlatformAnchorServiceImpl.Companion.getClass();
        InterfaceC1469380oEP interfaceC1469380oEP = ((C1469280oEF) OpenPlatformAnchorServiceImpl.diComponent).LIZ().LIZ.LIZIZ.get();
        Intrinsics.checkNotNullParameter(interfaceC1469380oEP, "<set-?>");
        this.LIZ = interfaceC1469380oEP;
    }

    public static final class CheckToolbarConflictNode extends AbstractC1472860oK1 {
        public final MiniAppChooseScope LIZ;

        @Override // X.AbstractC1472860oK1
        public final void LIZ(C1472830oJy chains) {
            InterfaceC1469000oDn root;
            C1333790khi startParameter;
            InterfaceC1462190o2o interfaceC1462190o2o;
            Intrinsics.checkNotNullParameter(chains, "chains");
            MiniAppChooseScope miniAppChooseScope = this.LIZ;
            if (miniAppChooseScope != null && (root = miniAppChooseScope.getRoot()) != null && (startParameter = root.getStartParameter()) != null && (interfaceC1462190o2o = startParameter.LIZLLL) != null) {
                interfaceC1462190o2o.LIZ(new ALambdaS555S0200000_30(interfaceC1462190o2o, chains, 78), AFLambdaS328S0000000_30.get$arr$(332));
            } else {
                chains.LIZ();
            }
        }

        public CheckToolbarConflictNode(MiniAppChooseScope miniAppChooseScope, MiniAppEntranceCell item) {
            Intrinsics.checkNotNullParameter(item, "item");
            this.LIZ = miniAppChooseScope;
        }
    }

    public static void LIZ(final MiniAppChooseScope miniAppChooseScope, final MiniAppEntranceCell item, int i) {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtBl1;
        Intrinsics.checkNotNullParameter(item, "item");
        if (C1468990oDm.LIZLLL(miniAppChooseScope)) {
            C1462200o2p.o.getClass();
            C1462200o2p c1462200o2pLIZ = C1461930o2O.LIZ();
            if (c1462200o2pLIZ != null && (interfaceC1162204ZtBl1 = c1462200o2pLIZ.bl1()) != null && interfaceC1162204ZtBl1.getValue().booleanValue()) {
                ToastUtil.centerToast(R.string.__res_0x7f11a676);
                return;
            }
        }
        if (C1468990oDm.LIZ(miniAppChooseScope) != null) {
            String str = item.e;
            if (str == null) {
                str = "";
            }
            String enterPosition = C1472850oK0.LIZ(item.d);
            boolean zLIZLLL = C1468990oDm.LIZLLL(miniAppChooseScope);
            String recommendReason = item.getRecommendReason();
            Integer numValueOf = Integer.valueOf(i);
            Intrinsics.checkNotNullParameter(enterPosition, "enterPosition");
            C2359291HGy.LIZLLL().sendLogWithPrefixCheck("mp_click", false, C1469180oE5.LIZ(str, enterPosition, zLIZLLL, numValueOf, recommendReason), new Object[0]);
        }
        C1472840oJz c1472840oJz = new C1472840oJz();
        if (C1468990oDm.LIZLLL(miniAppChooseScope)) {
            ((ArrayList) c1472840oJz.LIZ).add(new CheckToolbarConflictNode(miniAppChooseScope, item));
        }
        ((ArrayList) c1472840oJz.LIZ).add(new AbstractC1472860oK1(miniAppChooseScope, item) { // from class: X.0oJu
            public final MiniAppChooseScope LIZ;
            public final MiniAppEntranceCell LIZIZ;

            @Override // X.AbstractC1472860oK1
            public final void LIZ(C1472830oJy chain) {
                InterfaceC1469380oEP miniAppAnchorService;
                OpenPlatformContext openPlatformContextLIZ;
                DataCenter dataCenter;
                Intrinsics.checkNotNullParameter(chain, "chain");
                MiniAppChooseScope miniAppChooseScope2 = this.LIZ;
                InterfaceC1469380oEP interfaceC1469380oEP = null;
                if (miniAppChooseScope2 != null && (miniAppAnchorService = miniAppChooseScope2.getMiniAppAnchorService()) != null && (openPlatformContextLIZ = miniAppAnchorService.LIZ()) != null && (dataCenter = openPlatformContextLIZ.c) != null) {
                    dataCenter.lambda$put$1("cmd_live_toolbarmore_dialog_dismiss", 0);
                }
                MiniAppEntranceCell miniAppEntranceCell = this.LIZIZ;
                String strLIZ = C1472850oK0.LIZ(miniAppEntranceCell.d);
                if (C1468990oDm.LIZLLL(this.LIZ)) {
                    InterfaceC1469380oEP interfaceC1469380oEP2 = C1472870oK2.LIZ.LIZ;
                    if (interfaceC1469380oEP2 != null) {
                        interfaceC1469380oEP = interfaceC1469380oEP2;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
                    }
                    String str2 = miniAppEntranceCell.f;
                    if (str2 == null) {
                        str2 = "";
                    }
                    String str3 = LaunchParamConstant$Scene.LIZ;
                    List arrayList = miniAppEntranceCell.g;
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                    }
                    interfaceC1469380oEP.openMiniApp(str2, new C1469600oEl(str3, "live", "preview", "solid_entrance", "live_take_page", strLIZ, null, null, null, false, false, arrayList, 8128));
                    return;
                }
                InterfaceC1469380oEP interfaceC1469380oEP3 = C1472870oK2.LIZ.LIZ;
                if (interfaceC1469380oEP3 != null) {
                    interfaceC1469380oEP = interfaceC1469380oEP3;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("miniAppAnchorService");
                }
                String str4 = miniAppEntranceCell.f;
                if (str4 == null) {
                    str4 = "";
                }
                String str5 = LaunchParamConstant$Scene.LIZ;
                List arrayList2 = miniAppEntranceCell.g;
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                interfaceC1469380oEP.LJI(str4, new C1469600oEl(str5, "live", "preview", "solid_entrance", "live_take_page", strLIZ, null, null, null, false, false, arrayList2, 8128));
            }

            {
                Intrinsics.checkNotNullParameter(item, "item");
                this.LIZ = miniAppChooseScope;
                this.LIZIZ = item;
            }
        });
        C1472830oJy c1472830oJy = new C1472830oJy();
        Iterator it = ((ArrayList) c1472840oJz.LIZ).iterator();
        while (it.hasNext()) {
            ((ArrayList) c1472830oJy.LIZ).add(it.next());
        }
        c1472830oJy.LIZIZ = 0;
        c1472830oJy.LIZ();
    }
}
