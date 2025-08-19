package com.bytedance.android.ec.core.address;

import X.C2339531GbE;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.ThreadUtilKt;
import com.bytedance.android.shopping.api.address.AddressResultItem;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.ALambdaS216S1100000_40;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes48.dex */
public final class AddressEventReporter {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZJ(JSONObject item) throws JSONException {
        Intrinsics.checkNotNullParameter(item, "item");
        String strLJFF = C2339531GbE.LJFF();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("address_strategy_type", C2339531GbE.LIZLLL(item));
        jSONObject.put("btm", strLJFF);
        jSONObject.put("enable_location_stub", true);
        jSONObject.put("receive_address_id", C2339531GbE.LIZIZ(item));
        jSONObject.put("address_type", C2339531GbE.LJ(item));
        LIZLLL("ec_sdk_select_address", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void LIZ(JSONObject item) throws JSONException {
        List<BcmRawChain.Item> list;
        String pageId;
        String btm;
        Intrinsics.checkNotNullParameter(item, "item");
        BcmRawChain.Item item2 = null;
        BcmRawChain bcmChainByFinder = BtmSDK.INSTANCE.getBcmChainByFinder((PageFinder) null, 3, false);
        String pageId2 = null;
        if (bcmChainByFinder != null && (list = bcmChainByFinder.getList()) != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                BcmRawChain.Item item3 = (BcmRawChain.Item) next;
                if (BtmSDK.INSTANCE.removeBcmChainPageId()) {
                    if (item3 != null) {
                        btm = item3.getBtm();
                    } else {
                        btm = null;
                    }
                    pageId = BtmExtKt.getBtmABC0D0(btm);
                } else if (item3 != null) {
                    pageId = item3.getPageId();
                } else {
                    pageId = null;
                }
                if (!Intrinsics.areEqual(pageId, "a1.b0440.c0.d0")) {
                    item2 = next;
                    break;
                }
            }
            item2 = item2;
        }
        if (BtmSDK.INSTANCE.removeBcmChainPageId()) {
            if (item2 != null) {
                pageId2 = item2.getBtm();
            }
            pageId2 = BtmExtKt.getBtmABC0D0(pageId2);
        } else if (item2 != null) {
            pageId2 = item2.getPageId();
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("address_strategy_type", C2339531GbE.LIZLLL(item));
        jSONObject.put("btm", pageId2);
        jSONObject.put("enable_location_stub", true);
        jSONObject.put("receive_address_id", C2339531GbE.LIZIZ(item));
        jSONObject.put("address_type", C2339531GbE.LJ(item));
        LIZLLL("ec_sdk_change_address", jSONObject);
    }

    public static void LIZLLL(String name, JSONObject params) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(params, "params");
        ThreadUtilKt.LIZ(new ALambdaS216S1100000_40(params, name, 0));
    }

    public static void LIZIZ(String str, String str2, AddressResultItem item) {
        int i;
        String strLIZLLL;
        String strLIZIZ;
        JSONObject jSONObjectOptJSONObject;
        Intrinsics.checkNotNullParameter(item, "item");
        JSONObject jSONObject = new JSONObject();
        if (item.isMainPage()) {
            i = 1;
        } else {
            i = 2;
        }
        jSONObject.put("source_address_type", i);
        jSONObject.put("sdk_address_type", item.getAddressType());
        JSONObject address = item.getAddress();
        if (address == null || (strLIZLLL = C2339531GbE.LIZLLL(address)) == null) {
            strLIZLLL = "no_address";
        }
        jSONObject.put("address_strategy_type", strLIZLLL);
        jSONObject.put("btm", str);
        jSONObject.put("enable_location_stub", true);
        JSONObject address2 = item.getAddress();
        if (address2 != null && (jSONObjectOptJSONObject = address2.optJSONObject("log_extra")) != null) {
            StringExtensionsKt.LIZIZ(jSONObject, jSONObjectOptJSONObject);
        }
        JSONObject address3 = item.getAddress();
        Integer numLJ = null;
        if (address3 != null) {
            strLIZIZ = C2339531GbE.LIZIZ(address3);
        } else {
            strLIZIZ = null;
        }
        jSONObject.put("receive_address_id", strLIZIZ);
        JSONObject address4 = item.getAddress();
        if (address4 != null) {
            numLJ = C2339531GbE.LJ(address4);
        }
        jSONObject.put("address_type", numLJ);
        jSONObject.put("request_time", C2339531GbE.LJIIIZ());
        jSONObject.put("pre_main_btm", str2);
        LIZLLL("ec_sdk_get_address", jSONObject);
    }
}
