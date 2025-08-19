package com.bytedance.android.livesdk.arch.plugin.handler;

import X.C1622220sCv;
import X.InterfaceC1622060sCf;
import X.InterfaceC1622660sDd;
import com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TracePluginHandler extends AbsTbPluginHandler<C1622220sCv> {
    public final C1622220sCv LIZJ = C1622220sCv.LIZIZ;

    @Override // X.InterfaceC1622440sDH
    public final void onRegister() {
        LJFF(AFLambdaS390S0000000_32.get$arr$(87), new ALambdaS916S0100000_32(this, 137));
        LJFF(AFLambdaS390S0000000_32.get$arr$(88), new ALambdaS916S0100000_32(this, 138));
        LJFF(AFLambdaS390S0000000_32.get$arr$(89), new ALambdaS916S0100000_32(this, 139));
    }

    @Override // com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler, X.InterfaceC1622440sDH
    public final void LIZLLL(InterfaceC1622060sCf tbContext) {
        Intrinsics.checkNotNullParameter(tbContext, "tbContext");
        this.LIZ = tbContext;
    }

    @Override // X.InterfaceC1622440sDH
    public final boolean LIZIZ(InterfaceC1622660sDd plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (plugin.getId() == C1622220sCv.LIZIZ.LIZ) {
            return true;
        }
        return false;
    }
}
