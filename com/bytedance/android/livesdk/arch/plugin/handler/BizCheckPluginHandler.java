package com.bytedance.android.livesdk.arch.plugin.handler;

import X.C1622370sDA;
import X.InterfaceC1622660sDd;
import com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler;
import com.bytedance.android.livesdk.arch.plugin.Identity;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BizCheckPluginHandler extends AbsTbPluginHandler<C1622370sDA> {
    @Override // X.InterfaceC1622440sDH
    public final void onRegister() {
        LJFF(AFLambdaS390S0000000_32.get$arr$(85), new ALambdaS916S0100000_32(this, 135));
    }

    @Override // X.InterfaceC1622440sDH
    public final boolean LIZIZ(InterfaceC1622660sDd plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (plugin.getId() == Identity.BizCheckCallback) {
            return true;
        }
        return false;
    }
}
