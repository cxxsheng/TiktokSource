package com.bytedance.android.ecom.bcm.track.impl.marketing;

import X.AbstractC2303671Eza;
import X.C2303641EzX;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.android.ecom.bcm.track.impl.util.ChainUtils;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class ECMarketingTracker extends AbstractC2303671Eza {
    @Override // X.AbstractC2303671Eza, X.InterfaceC2303681Ezb
    public final void LIZ(IBtmModel iBtmModel, C2303641EzX c2303641EzX, AppendScene appendScene) throws JSONException {
        BcmParams unit;
        if (Setting.LIZ.LIZLLL().LIZ() != 1) {
            return;
        }
        ChainUtils chainUtils = ChainUtils.LIZ;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("ecom_entrance");
        chainUtils.getClass();
        BcmRawChain bcmRawChainLIZ = ChainUtils.LIZ(iBtmModel, listListOf, 20);
        if (bcmRawChainLIZ != null && !bcmRawChainLIZ.getList().isEmpty()) {
            for (BcmRawChain.Item item : bcmRawChainLIZ.getList()) {
                BcmRawChain.Item.Content content = item.getContent();
                if (content != null && (unit = content.getUnit()) != null) {
                    String strOptString$default = BcmParams.optString$default(unit, "bcm_em", null, 2, null);
                    String strOptString$default2 = BcmParams.optString$default(unit, "bcm_em_id", null, 2, null);
                    if (strOptString$default != null && strOptString$default2 != null) {
                        if (strOptString$default.length() > 0 && strOptString$default2.length() > 0) {
                            c2303641EzX.LIZIZ(strOptString$default, "bcm_em");
                            c2303641EzX.LIZIZ(strOptString$default2, "bcm_em_id");
                            return;
                        } else {
                            ALogger.INSTANCE.devtool("ecom_marketing_btm_error", false, new ALambdaS881S0100000_50(item, 60));
                            return;
                        }
                    }
                }
            }
        }
    }
}
