package com.bytedance.android.ecom.bcm.track.impl.spi;

import X.C2303371Ez6;
import com.bytedance.android.btm.api.model.ErrInfo;
import com.bytedance.android.btm.api.model.Event2CheckModel;
import com.bytedance.android.btm.api.model.EventChecker;
import com.bytedance.android.btm.impl.provider.IBtmConfigFromEcom;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.ecom.bcm.track.api.provider.EcomDefaultConfigProvider;
import com.bytedance.android.ecom.bcm.track.impl.BstGroupTypeChecker;
import com.bytedance.android.ecom.bcm.track.impl.monitor.BtmEventChecker;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import java.util.ArrayList;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class EcomConfigForBtmImpl implements IBtmConfigFromEcom {
    public static final EcomConfigForBtmImpl LIZ = new EcomConfigForBtmImpl();

    public static EcomConfigForBtmImpl LIZJ() {
        return new EcomConfigForBtmImpl();
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromEcom
    public final boolean isLazyOpt() {
        return EcomDefaultConfigProvider.LIZ();
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromEcom
    public final BstGroupTypeChecker LIZ() {
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJJIZ() == 1) {
            return BstGroupTypeChecker.LIZ;
        }
        return null;
    }

    @Override // com.bytedance.android.btm.impl.provider.IBtmConfigFromEcom
    public final ArrayList<EventChecker> LIZIZ() {
        C2303371Ez6 c2303371Ez6 = Setting.LIZ;
        if (Setting.LIZ.LIZ().LIZJ() == 1) {
            ArrayList<EventChecker> arrayList = new ArrayList<>();
            arrayList.add(new EventChecker() { // from class: X.1EzU
                public final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("enter_product_detail", "commodity_duration", "click_wish_button", "pd_no_action");

                @Override // com.bytedance.android.btm.api.model.EventChecker
                public final ErrInfo check(Event2CheckModel event2CheckModel) {
                    C2303591EzS.LIZ.getClass();
                    return C2303591EzS.LIZ(event2CheckModel);
                }

                @Override // com.bytedance.android.btm.api.model.EventChecker
                public final boolean shouldCheck(Event2CheckModel event2CheckModel) {
                    return this.LIZ.contains(event2CheckModel.getEvent());
                }
            });
            arrayList.add(new EventChecker() { // from class: X.1EzT
                public final ArrayList<String> LIZ = CollectionsKt__CollectionsKt.arrayListOf("show_product_params_detail", "confirm_product_params", "click_add_to_cart", "confirm_add_to_cart", "show_add_to_cart");

                @Override // com.bytedance.android.btm.api.model.EventChecker
                public final ErrInfo check(Event2CheckModel event2CheckModel) {
                    C2303591EzS.LIZ.getClass();
                    return C2303591EzS.LIZ(event2CheckModel);
                }

                @Override // com.bytedance.android.btm.api.model.EventChecker
                public final boolean shouldCheck(Event2CheckModel event2CheckModel) {
                    return this.LIZ.contains(event2CheckModel.getEvent());
                }
            });
            arrayList.add(new EventChecker() { // from class: X.1EzR
                @Override // com.bytedance.android.btm.api.model.EventChecker
                public final ErrInfo check(Event2CheckModel event2CheckModel) {
                    C2303591EzS.LIZ.getClass();
                    return C2303591EzS.LIZ(event2CheckModel);
                }

                @Override // com.bytedance.android.btm.api.model.EventChecker
                public final boolean shouldCheck(Event2CheckModel event2CheckModel) {
                    String strOptString;
                    if (Intrinsics.areEqual(event2CheckModel.getEvent(), "page_view")) {
                        C967490bAu c967490bAu = C967490bAu.LIZ;
                        C2303591EzS.LIZ.getClass();
                        JSONObject ext_json = event2CheckModel.getExt_json();
                        if (ext_json != null) {
                            strOptString = ext_json.optString("btm");
                            Intrinsics.checkExpressionValueIsNotNull(strOptString, "it.optString(\"btm\")");
                        } else {
                            strOptString = "";
                        }
                        c967490bAu.getClass();
                        if (Intrinsics.areEqual(C967490bAu.LIZ(C967490bAu.LIZIZ(strOptString)), "a1.b7411")) {
                            return true;
                        }
                        return false;
                    }
                    if (Intrinsics.areEqual(event2CheckModel.getEvent(), "order_submit") || Intrinsics.areEqual(event2CheckModel.getEvent(), "order_submit_success")) {
                        return true;
                    }
                    return false;
                }
            });
            arrayList.add(new BtmEventChecker());
            return arrayList;
        }
        return null;
    }
}
