package com.bytedance.android.livesdk.arch.plugin.handler;

import X.C1621880sCN;
import X.C1622230sCw;
import X.C1622240sCx;
import X.InterfaceC1621890sCO;
import X.InterfaceC1622660sDd;
import com.bytedance.android.live.room.api.base.alog.SimpleAlogArgsBuilder;
import com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler;
import com.bytedance.android.livesdk.arch.plugin.Identity;
import com.bytedance.android.livesdk.arch.plugin.biz.PreloadContentPlugin;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PreloadContentPluginHandler extends AbsTbPluginHandler<PreloadContentPlugin> {
    @Override // X.InterfaceC1622440sDH
    public final void onRegister() {
        LJFF(AFLambdaS390S0000000_32.get$arr$(86), new ALambdaS916S0100000_32(this, 136));
    }

    @Override // com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler, X.InterfaceC1622440sDH
    public final void LIZJ() {
        InterfaceC1621890sCO.LIZ.getClass();
        InterfaceC1621890sCO interfaceC1621890sCOLIZ = C1621880sCN.LIZ();
        if (interfaceC1621890sCOLIZ != null) {
            SimpleAlogArgsBuilder simpleAlogArgsBuilder = new SimpleAlogArgsBuilder();
            simpleAlogArgsBuilder.LIZJ("PreloadContentPluginHandler onUnregister");
            interfaceC1621890sCOLIZ.LIZ(simpleAlogArgsBuilder.LIZIZ());
            interfaceC1621890sCOLIZ.LIZJ(new C1622240sCx(new C1622230sCw("PreloadContentPluginHandler onUnregister")));
        }
        super.LIZJ();
    }

    @Override // X.InterfaceC1622440sDH
    public final boolean LIZIZ(InterfaceC1622660sDd plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (plugin.getId() == Identity.PreloadContent) {
            return true;
        }
        return false;
    }
}
