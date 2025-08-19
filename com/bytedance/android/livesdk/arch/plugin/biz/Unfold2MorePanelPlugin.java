package com.bytedance.android.livesdk.arch.plugin.biz;

import X.AbstractC1622330sD6;
import X.AbstractC1622360sD9;
import X.AbstractC1941107cE;
import X.C078W;
import X.C079C;
import X.C1623080sEJ;
import X.C1888507Lc;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.arch.plugin.Identity;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.ToolbarButton;
import com.bytedance.android.livesdkapi.toolbar.ToolbarBehaviorData;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class Unfold2MorePanelPlugin extends AbstractC1622360sD9 {
    public C078W LIZIZ;
    public final Lazy LIZJ;

    public Unfold2MorePanelPlugin() {
        super(Identity.Unfold2MorePanel);
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(56));
    }

    public static void LIZ(String info) {
        Intrinsics.checkNotNullParameter(info, "info");
        String strLIZJ = C1623080sEJ.LIZIZ.LIZJ();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("behavior ");
        sb.append(info);
        ALogger.i(strLIZJ, StringBuilderCache.release(sb));
    }

    public final void LIZIZ(C1888507Lc c1888507Lc, boolean z, AbstractC1622330sD6 abstractC1622330sD6) {
        String str;
        AbstractC1941107cE abstractC1941107cELIZJ = abstractC1622330sD6.LIZJ();
        DataCenter dataCenter = abstractC1622330sD6.LIZ.getDataCenter();
        boolean zLIZ = C079C.LIZ(dataCenter, false);
        if (abstractC1941107cELIZJ != null) {
            if (z) {
                str = "cmd_specific_behavior_loaded";
            } else {
                str = "cmd_specific_behavior_un_loaded";
            }
            String strLJIIIIZZ = abstractC1941107cELIZJ.LJIIIIZZ(true, zLIZ);
            if (strLJIIIIZZ == null) {
                strLJIIIIZZ = "null";
            }
            if (dataCenter != null) {
                dataCenter.lambda$put$1(str, new ToolbarBehaviorData(strLJIIIIZZ, true, c1888507Lc.LJIIJJI.LIZIZ, c1888507Lc.LIZ, c1888507Lc.LIZLLL));
            }
            LIZ("notify to component config.");
            ToolbarButton toolbarButtonLJIIJJI = abstractC1941107cELIZJ.LJIIJJI(zLIZ, true);
            if (z) {
                abstractC1941107cELIZJ.LIZ(toolbarButtonLJIIJJI);
            } else {
                abstractC1941107cELIZJ.LIZIZ(toolbarButtonLJIIJJI);
            }
            abstractC1941107cELIZJ.LJIILIIL(z);
            return;
        }
        LIZ("configManager is null when notify");
    }
}
