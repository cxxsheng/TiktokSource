package com.bytedance.android.livesdk.arch.plugin.handler;

import X.InterfaceC1622660sDd;
import com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler;
import com.bytedance.android.livesdk.arch.plugin.Identity;
import com.bytedance.android.livesdk.arch.plugin.biz.Unfold2MorePanelPlugin;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class Unfold2MorePanelPluginHandler extends AbsTbPluginHandler<Unfold2MorePanelPlugin> {
    public final Lazy LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(57));

    @Override // com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler, X.InterfaceC1622440sDH
    public final void LIZJ() {
        super.LIZJ();
        ((List) this.LIZJ.getValue()).clear();
    }

    @Override // X.InterfaceC1622440sDH
    public final void onRegister() {
        LJFF(AFLambdaS390S0000000_32.get$arr$(90), new ALambdaS916S0100000_32(this, 140));
        LJFF(AFLambdaS390S0000000_32.get$arr$(91), new ALambdaS916S0100000_32(this, 143));
    }

    @Override // X.InterfaceC1622440sDH
    public final boolean LIZIZ(InterfaceC1622660sDd plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (plugin.getId() == Identity.Unfold2MorePanel) {
            return true;
        }
        return false;
    }
}
