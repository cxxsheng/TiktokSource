package com.bytedance.android.livesdk.arch.plugin.handler;

import X.AbstractC1621970sCW;
import X.C078W;
import X.InterfaceC1622660sDd;
import android.util.SparseArray;
import com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler;
import com.bytedance.android.livesdk.arch.plugin.Identity;
import com.bytedance.android.livesdk.arch.plugin.biz.BehaviorPlugin;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class BehaviorPluginHandler extends AbsTbPluginHandler<BehaviorPlugin> {
    public final Map<AbstractC1621970sCW, SparseArray<C078W>> LIZJ = new LinkedHashMap();

    @Override // com.bytedance.android.livesdk.arch.plugin.AbsTbPluginHandler, X.InterfaceC1622440sDH
    public final void LIZ() {
        ((LinkedHashMap) this.LIZJ).clear();
    }

    @Override // X.InterfaceC1622440sDH
    public final void onRegister() {
        LJFF(AFLambdaS390S0000000_32.get$arr$(84), new ALambdaS916S0100000_32(this, 134));
    }

    @Override // X.InterfaceC1622440sDH
    public final boolean LIZIZ(InterfaceC1622660sDd plugin) {
        Intrinsics.checkNotNullParameter(plugin, "plugin");
        if (plugin.getId() == Identity.HandleBehavior) {
            return true;
        }
        return false;
    }

    public final SparseArray<C078W> LJI(AbstractC1621970sCW abstractC1621970sCW) {
        SparseArray<C078W> sparseArray = (SparseArray) ((LinkedHashMap) this.LIZJ).get(abstractC1621970sCW);
        if (sparseArray == null) {
            SparseArray<C078W> sparseArray2 = new SparseArray<>();
            this.LIZJ.put(abstractC1621970sCW, sparseArray2);
            return sparseArray2;
        }
        return sparseArray;
    }
}
