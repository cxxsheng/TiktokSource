package com.bytedance.android.bcm.impl.chain;

import X.C2300331EuC;
import X.C2303131Eyi;
import X.InterfaceC2303191Eyo;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS353S0000000_1;
import kotlin.jvm.internal.AFLambdaS410S0000000_50;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BcmChainEventParamAppender implements InterfaceC2303191Eyo {
    public final int LIZ;
    public final boolean LIZIZ;
    public final List<String> LIZJ;
    public final List<String> LIZLLL;
    public final Lazy LJ;

    public BcmChainEventParamAppender() {
        BtmSetting btmSetting = BtmSetting.LIZLLL;
        int iLJIIIIZZ = btmSetting.LIZIZ().LIZJ().LJJIIZI().LJIIIIZZ();
        this.LIZ = iLJIIIIZZ;
        boolean z = true;
        if (iLJIIIIZZ != 1 && iLJIIIIZZ != 2) {
            z = false;
        }
        this.LIZIZ = z;
        this.LIZJ = btmSetting.LIZIZ().LIZJ().LJJIIZI().LJI();
        this.LIZLLL = btmSetting.LIZIZ().LIZJ().LJJIIZI().LJII();
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS881S0100000_50(this, 5));
    }

    @Override // X.InterfaceC2303191Eyo
    public final void LIZLLL(String str, String str2, Map map, JSONObject jSONObject) {
        if (str != null && str2.length() != 0) {
            int i = this.LIZ;
            if (i == 1) {
                LIZ(str, jSONObject, map, str2, "bcm_chain", AFLambdaS410S0000000_50.get$arr$(0));
            } else {
                if (i != 2) {
                    return;
                }
                LIZ(str, jSONObject, map, str2, "btm_list", AFLambdaS353S0000000_1.get$arr$(3));
            }
        }
    }

    public final void LIZ(String str, JSONObject jSONObject, Map<String, Object> map, String str2, String str3, Function1<? super BcmRawChain, ? extends Object> function1) {
        C2303131Eyi c2303131Eyi;
        boolean z;
        Object objInvoke;
        if ((jSONObject == null || !jSONObject.has(str3)) && (c2303131Eyi = (C2303131Eyi) ((Map) this.LJ.getValue()).get(str)) != null) {
            if (c2303131Eyi.LIZLLL() == 1) {
                z = true;
            } else {
                z = false;
            }
            List<String> listLIZ = c2303131Eyi.LIZ();
            if (listLIZ == null) {
                listLIZ = this.LIZJ;
            }
            List<String> listLIZIZ = c2303131Eyi.LIZIZ();
            if (listLIZIZ == null) {
                listLIZIZ = this.LIZLLL;
            }
            if (ChainUtilsKt.LIZIZ(str2, z, listLIZ, listLIZIZ)) {
                BcmRawChain bcmRawChainLIZLLL = BcmChainProvider.LIZ.LIZLLL(c2303131Eyi.LIZJ(), str2, C2300331EuC.LIZ, true);
                if (bcmRawChainLIZLLL != null) {
                    if (Intrinsics.areEqual(str3, "bcm_chain") && c2303131Eyi.LJFF() == 1) {
                        objInvoke = bcmRawChainLIZLLL.toJSON();
                    } else {
                        objInvoke = function1.invoke(bcmRawChainLIZLLL);
                    }
                    if (objInvoke != null) {
                        map.put(str3, objInvoke);
                    }
                }
            }
        }
    }
}
