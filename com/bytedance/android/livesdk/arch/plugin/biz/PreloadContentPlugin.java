package com.bytedance.android.livesdk.arch.plugin.biz;

import X.AbstractC1622330sD6;
import X.AbstractC1622360sD9;
import X.C1621880sCN;
import X.C1622070sCg;
import X.C1622230sCw;
import X.C1622240sCx;
import X.C1888507Lc;
import X.InterfaceC1621890sCO;
import X.InterfaceC1622060sCf;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.livesdk.arch.plugin.Identity;
import com.bytedance.android.livesdk.chatroom.viewmodule.toolbar.dynamic.container.ToolbarQuickLoader;
import com.bytedance.android.livesdkapi.room.handler.toolbar.ToolbarMatchInterface;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.jvm.internal.ALambdaS255S0300000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PreloadContentPlugin extends AbstractC1622360sD9 {
    public ViewGroup LIZIZ;

    public PreloadContentPlugin() {
        super(Identity.PreloadContent);
    }

    public final void LIZIZ(AbstractC1622330sD6 absTbComp) {
        View next;
        String strLIZIZ;
        C1888507Lc c1888507Lc;
        Intrinsics.checkNotNullParameter(absTbComp, "absTbComp");
        ViewGroup viewGroup = this.LIZIZ;
        if (viewGroup != null) {
            Set<Integer> set = ToolbarQuickLoader.LIZ;
            Iterator<View> it = UtilityKotlinExtentionsKt.LJII(viewGroup).iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    if (Intrinsics.areEqual(next.getTag(), Integer.valueOf(((Number) ToolbarQuickLoader.LIZIZ.getValue()).intValue()))) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            View view = next;
            if (view != null) {
                UtilityKotlinExtentionsKt.removeFromParent(view);
            }
            InterfaceC1621890sCO.LIZ.getClass();
            InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
            if (interfaceC1621890sCOLIZ != null) {
                ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = absTbComp.LIZLLL();
                if ((toolbarMatchInterfaceLIZLLL instanceof C1888507Lc) && (c1888507Lc = (C1888507Lc) toolbarMatchInterfaceLIZLLL) != null) {
                    strLIZIZ = c1888507Lc.LIZIZ();
                } else {
                    strLIZIZ = null;
                }
                Map mapMapOf = MapsKt__MapsJVMKt.mapOf(TuplesKt.to("comp", String.valueOf(strLIZIZ)));
                SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
                simpleAlogArgsBuilder.LIZJ("移除预加载的toolbar view");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry : mapMapOf.entrySet()) {
                        simpleAlogArgsBuilder.LIZ(String.valueOf(entry.getValue()), (String) entry.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
                C1622230sCw c1622230sCw = new C1622230sCw("移除预加载的toolbar view");
                if (mapMapOf != null && (!mapMapOf.isEmpty())) {
                    for (Map.Entry entry2 : mapMapOf.entrySet()) {
                        c1622230sCw.LIZ(String.valueOf(entry2.getValue()), (String) entry2.getKey());
                    }
                }
                interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(c1622230sCw));
            }
        }
        this.LIZIZ = null;
    }

    public final void LIZ(InterfaceC1622060sCf interfaceC1622060sCf, AbstractC1622330sD6 tbComp) {
        C1888507Lc c1888507Lc;
        Intrinsics.checkNotNullParameter(tbComp, "tbComp");
        ToolbarMatchInterface toolbarMatchInterfaceLIZLLL = tbComp.LIZLLL();
        if (toolbarMatchInterfaceLIZLLL != null && (toolbarMatchInterfaceLIZLLL instanceof C1888507Lc) && (c1888507Lc = (C1888507Lc) toolbarMatchInterfaceLIZLLL) != null) {
            c1888507Lc.LJIIL = false;
            if (this.LIZIZ != null && interfaceC1622060sCf != null) {
                interfaceC1622060sCf.TX(((C1622070sCg) tbComp).LJIILL(), new ALambdaS255S0300000_32(tbComp, this, c1888507Lc, 7));
            }
        }
    }
}
