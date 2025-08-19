package com.bytedance.android.ecom.bcm.track.impl.sec;

import X.AbstractC2303671Eza;
import X.C2303641EzX;
import X.C593202Cx;
import X.C620170OEa;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.android.ecom.bcm.track.impl.util.ChainUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS873S0100000_42;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;

/* loaded from: classes47.dex */
public final class SecTracker extends AbstractC2303671Eza {
    public final String LIZ = "EcomBcmTracker_SecTracker";

    @Override // X.AbstractC2303671Eza, X.InterfaceC2303681Ezb
    public final void LIZ(IBtmModel iBtmModel, C2303641EzX c2303641EzX, AppendScene appendScene) throws JSONException {
        int i;
        BcmParams page;
        BcmParams unit;
        String pageId;
        String strOptString$default;
        BcmParams unit2;
        if (Setting.LIZ.LJ().LIZIZ() != 1) {
            return;
        }
        ChainUtils chainUtils = ChainUtils.LIZ;
        List listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"ecom_sec", "page_show"});
        chainUtils.getClass();
        BcmRawChain bcmRawChainLIZ = ChainUtils.LIZ(iBtmModel, listListOf, 20);
        if (bcmRawChainLIZ == null) {
            c2303641EzX.LIZIZ(-1, "in_sec_graph");
            c2303641EzX.LIZIZ("", "ecom_sec");
            return;
        }
        C620170OEa c620170OEa = C620170OEa.LIZIZ;
        String btm = null;
        BcmRawChain bcmRawChainLIZ2 = c620170OEa.LIZ(bcmRawChainLIZ, null);
        boolean z = false;
        if (bcmRawChainLIZ2 != null && bcmRawChainLIZ2.getList().size() != 0) {
            if (Setting.LIZ.LJ().LIZ() == 1) {
                ALogger.INSTANCE.bcm(this.LIZ, false, new ALambdaS873S0100000_42(bcmRawChainLIZ2, 4));
            }
            BcmParams bcmParams = new BcmParams();
            C593202Cx c593202Cx = (C593202Cx) ((LinkedHashMap) c620170OEa.LIZ).get("商详页");
            BcmRawChain.Item item = null;
            boolean z2 = false;
            for (BcmRawChain.Item item2 : CollectionsKt___CollectionsKt.reversed(bcmRawChainLIZ2.getList())) {
                String btm2 = item2.getBtm();
                if (btm2 == null || !StringsKt__StringsKt.contains$default(btm2, "a1.b7635.c3546", z, 2, (Object) null)) {
                    String btm3 = item2.getBtm();
                    if (btm3 != null && (StringsKt__StringsKt.contains$default(btm3, "a1.b6388", z, 2, (Object) null) || StringsKt__StringsKt.contains$default(btm3, "a1.b1693", z, 2, (Object) null) || StringsKt__StringsKt.contains$default(btm3, "a1.b1923", z, 2, (Object) null))) {
                        BcmRawChain.Item.Content content = item2.getContent();
                        if (content != null && (unit2 = content.getUnit()) != null) {
                            strOptString$default = BcmParams.optString$default(unit2, "need_back_tracking", null, 2, null);
                        } else {
                            strOptString$default = null;
                        }
                        if ((!Intrinsics.areEqual(strOptString$default, ProfileManager.VERSION)) && !StringsKt__StringsKt.contains$default((CharSequence) btm3, (CharSequence) "c366460.d75972", false, 2, (Object) null)) {
                        }
                    }
                    BcmRawChain.Item.Content content2 = item2.getContent();
                    if (content2 != null) {
                        page = content2.getPage();
                    } else {
                        page = null;
                    }
                    bcmParams.merge(page);
                    BcmRawChain.Item.Content content3 = item2.getContent();
                    if (content3 != null) {
                        unit = content3.getUnit();
                    } else {
                        unit = null;
                    }
                    bcmParams.merge(unit);
                    if (!z2 && c593202Cx != null) {
                        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIIZ() == 1) {
                            pageId = BtmExtKt.getBtmABC0D0(item2.getBtm());
                        } else {
                            pageId = item2.getPageId();
                        }
                        if (c593202Cx.LIZJ(pageId)) {
                            z2 = true;
                        }
                    }
                    if (item == null) {
                        item = item2;
                    }
                    z = false;
                }
                c2303641EzX.LIZIZ(0, "in_sec_graph");
                c2303641EzX.LIZIZ("", "ecom_sec");
                return;
            }
            if (item != null) {
                btm = item.getBtm();
            }
            bcmParams.put("start_btm", btm);
            List<String> listLIZLLL = Setting.LIZ.LJ().LIZLLL();
            if (!listLIZLLL.isEmpty()) {
                Iterator<Map.Entry<String, Object>> it = bcmParams.toMap().entrySet().iterator();
                while (it.hasNext()) {
                    if (!listLIZLLL.contains(it.next().getKey())) {
                        it.remove();
                    }
                }
            }
            if (z2) {
                i = 1;
            } else {
                i = 2;
            }
            c2303641EzX.LIZIZ(Integer.valueOf(i), "in_sec_graph");
            c2303641EzX.LIZIZ(bcmParams.toJSONObject(), "ecom_sec");
            return;
        }
        c2303641EzX.LIZIZ(0, "in_sec_graph");
        c2303641EzX.LIZIZ("", "ecom_sec");
    }
}
