package com.bytedance.android.ecom.bcm.track.impl.live;

import X.AbstractC2303671Eza;
import X.C2303641EzX;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.android.ecom.bcm.track.impl.util.ChainUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.ALambdaS881S0100000_50;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class ECLiveTracker extends AbstractC2303671Eza {
    @Override // X.AbstractC2303671Eza, X.InterfaceC2303681Ezb
    public final void LIZ(IBtmModel iBtmModel, C2303641EzX c2303641EzX, AppendScene appendScene) throws JSONException {
        BcmParams page;
        String strOptString$default;
        if (Setting.LIZ.LJIIIIZZ().LIZ() != 1) {
            return;
        }
        ChainUtils chainUtils = ChainUtils.LIZ;
        List listListOf = CollectionsKt__CollectionsJVMKt.listOf("ecom_entrance");
        chainUtils.getClass();
        BcmRawChain bcmRawChainLIZ = ChainUtils.LIZ(iBtmModel, listListOf, 20);
        if (bcmRawChainLIZ != null && !bcmRawChainLIZ.getList().isEmpty()) {
            List<BcmRawChain.Item> list = bcmRawChainLIZ.getList();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                String btm = ((BcmRawChain.Item) obj).getBtm();
                if (btm != null && StringsKt__StringsKt.contains$default((CharSequence) btm, (CharSequence) "a1128.b0438", false, 2, (Object) null)) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                BcmRawChain.Item item = (BcmRawChain.Item) it.next();
                BcmRawChain.Item.Content content = item.getContent();
                if (content != null && (page = content.getPage()) != null && (strOptString$default = BcmParams.optString$default(page, "resp_from", null, 2, null)) != null) {
                    if (strOptString$default.length() > 0) {
                        c2303641EzX.LIZIZ(strOptString$default, "resp_from");
                        return;
                    } else {
                        ALogger.INSTANCE.devtool("ecom_live_btm_error", false, new ALambdaS881S0100000_50(item, 59));
                        return;
                    }
                }
            }
        }
    }
}
