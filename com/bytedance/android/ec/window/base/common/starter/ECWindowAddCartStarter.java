package com.bytedance.android.ec.window.base.common.starter;

import X.C337620D5h;
import X.C601050Nb2;
import X.C608240Nmd;
import X.C608470Nn0;
import X.C608540Nn7;
import X.C609010Nns;
import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.android.ec.common.api.IECCommonService;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.model.sku.SkuActionType;
import com.bytedance.android.ec.model.sku.SkuParams;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.window.base.repository.vo.WindowV2ProductItemVO;
import com.bytedance.android.ui.ec.widget.toast.ECToast;
import com.bytedance.android.window.shop.router.WindowEntranceInfoExtKt;
import com.bytedance.android.window.shop.router.WindowEntranceInfoScene;
import com.bytedance.commerce.base.json.JSONObjectEnvPair;
import com.bytedance.commerce.base.json.JsonDslUtilKt;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class ECWindowAddCartStarter {
    public static void LIZ(Activity activity, WindowV2ProductItemVO currentItem, C608540Nn7 require, String btmPageId, Function1 function1, Function3 function3, BtmModel btmModel, WindowEntranceInfoScene entranceInfoScene) throws JSONException {
        boolean zAreEqual;
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        String str;
        JSONObject jSONObject;
        String strLJIIIIZZ;
        String str2;
        IECCommonService iECCommonService;
        String str3;
        String strLJIIIIZZ2;
        String str4;
        Intrinsics.checkNotNullParameter(currentItem, "currentItem");
        Intrinsics.checkNotNullParameter(require, "require");
        Intrinsics.checkNotNullParameter(btmPageId, "btmPageId");
        Intrinsics.checkNotNullParameter(entranceInfoScene, "entranceInfoScene");
        if (activity == null) {
            return;
        }
        C609010Nns c609010Nns = currentItem.z;
        if (c609010Nns != null) {
            zAreEqual = Intrinsics.areEqual(c609010Nns.LIZ, Boolean.TRUE);
        } else {
            zAreEqual = false;
        }
        if (zAreEqual) {
            C609010Nns c609010Nns2 = currentItem.z;
            if (c609010Nns2 != null) {
                str4 = c609010Nns2.LIZIZ;
            } else {
                str4 = null;
            }
            ECToast.INSTANCE.showToast(activity, str4, null);
            return;
        }
        Integer num = currentItem.u;
        if (num != null) {
            int iIntValue = num.intValue();
            Activity currentActivity = ECAppInfoService.INSTANCE.getCurrentActivity();
            if ((currentActivity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) currentActivity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
                String str5 = require.LJFF;
                String str6 = require.LJI;
                String str7 = currentItem.b;
                String str8 = currentItem.a;
                JSONObjectEnvPair[] jSONObjectEnvPairArr = new JSONObjectEnvPair[10];
                jSONObjectEnvPairArr[0] = JsonDslUtilKt.objto("carrier_source", "store_page");
                jSONObjectEnvPairArr[1] = JsonDslUtilKt.objto("source_method", require.LIZIZ.getDes());
                jSONObjectEnvPairArr[2] = JsonDslUtilKt.objto("store_type", require.LIZ.getDes());
                jSONObjectEnvPairArr[3] = JsonDslUtilKt.objto("product_form", require.LJ.getDes());
                jSONObjectEnvPairArr[4] = JsonDslUtilKt.objto("ecom_group_type", require.LIZLLL);
                jSONObjectEnvPairArr[5] = JsonDslUtilKt.objto("page_name", require.LIZJ);
                JSONObject jSONObjectLIZJ = C608470Nn0.LIZJ(activity);
                if (jSONObjectLIZJ == null) {
                    jSONObjectLIZJ = new JSONObject();
                }
                String strOptString = jSONObjectLIZJ.optString("author_id");
                String str9 = "";
                if (strOptString == null) {
                    strOptString = "";
                }
                jSONObjectEnvPairArr[6] = JsonDslUtilKt.objto("anchor_id", strOptString);
                if (str7 != null && str7.length() > 0) {
                    str = str7;
                } else {
                    str = str8;
                    if (str == null) {
                        str = "";
                    }
                }
                jSONObjectEnvPairArr[7] = JsonDslUtilKt.objto("promotion_id", str);
                if ((str7 == null || str7.length() <= 0) && (str7 = str8) == null) {
                    str7 = "";
                }
                jSONObjectEnvPairArr[8] = JsonDslUtilKt.objto("commodity_id", str7);
                if (str8 == null) {
                    str8 = "";
                }
                jSONObjectEnvPairArr[9] = JsonDslUtilKt.objto("product_id", str8);
                JSONObject jSONObjectJsonObj = JsonDslUtilKt.jsonObj(jSONObjectEnvPairArr);
                Map<String, String> map = require.LJII;
                if (map != null) {
                    jSONObject = BtmExtKt.toJSONObject(map);
                } else {
                    jSONObject = null;
                }
                C608470Nn0.LIZ(jSONObjectJsonObj, jSONObject);
                C608470Nn0.LIZIZ(ECUIExtensionsKt.findActivity(activity), jSONObjectJsonObj);
                JSONObject jSONObjectLIZ = WindowEntranceInfoExtKt.LIZ(jSONObjectJsonObj, entranceInfoScene, null);
                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectLIZ);
                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
                if (iIntValue != 0) {
                    if (iIntValue == 1 && (iECCommonService = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class)) != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str5);
                        sb.append('_');
                        sb.append(currentItem.a);
                        String strRelease = StringBuilderCache.release(sb);
                        String str10 = currentItem.b;
                        if (str10 == null) {
                            str10 = "";
                        }
                        String str11 = currentItem.a;
                        C601050Nb2 c601050Nb2 = currentItem.w;
                        if (c601050Nb2 != null && (strLJIIIIZZ2 = c601050Nb2.LJIIIIZZ()) != null) {
                            str9 = strLJIIIIZZ2;
                        }
                        JSONObject jsonObject = JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("cart_track", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                        Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
                        Object objLIZ = currentItem.C.LIZ(C608240Nmd.LJIJJLI);
                        if (objLIZ != null) {
                            jsonObject.put("c_biz_combo", objLIZ);
                        }
                        Object objLIZ2 = currentItem.C.LIZ(C608240Nmd.LJIL);
                        if (objLIZ2 != null) {
                            jsonObject.put("buyin_track", objLIZ2);
                        }
                        C609010Nns c609010Nns3 = currentItem.z;
                        if (c609010Nns3 != null && (str3 = c609010Nns3.LIZJ) != null) {
                            StringExtensionsKt.putJSONString(jsonObject, str3);
                        }
                        if (C337620D5h.LIZJ(str5)) {
                            jsonObject.accumulate("ecom_scene_id", require.LIZ.getSceneId());
                        }
                        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jsonObject);
                        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, "toString(...)");
                        IECCommonService.DefaultImpls.addCartDirectly$default(iECCommonService, activity, 201, 0, "3003002002", strRelease, str10, str11, str5, str6, str9, "", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString2, false, null, null, true, null, null, false, btmPageId, btmModel, false, null, null, null, null, null, null, null, null, null, null, null, function1, -1638400, 1, null);
                        return;
                    }
                    return;
                }
                IECCommonService iECCommonService2 = (IECCommonService) ECSdk.INSTANCE.getService(IECCommonService.class);
                if (iECCommonService2 != null) {
                    String str12 = currentItem.b;
                    if (str12 != null) {
                        str9 = str12;
                    }
                    String str13 = currentItem.a;
                    int actionType = SkuActionType.INSTANCE.getActionType(0L, true, null);
                    HashMap<String, String> mapLJ = C608470Nn0.LJ(jSONObjectLIZ);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(str5);
                    sb2.append('_');
                    sb2.append(currentItem.a);
                    String strRelease2 = StringBuilderCache.release(sb2);
                    C601050Nb2 c601050Nb22 = currentItem.w;
                    if (c601050Nb22 != null) {
                        strLJIIIIZZ = c601050Nb22.LJIIIIZZ();
                    } else {
                        strLJIIIIZZ = null;
                    }
                    JSONObject jSONObjectJsonObj2 = JsonDslUtilKt.jsonObj(JsonDslUtilKt.objto("cart_track", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString));
                    Object objLIZ3 = currentItem.C.LIZ(C608240Nmd.LJIJJLI);
                    if (objLIZ3 != null) {
                        jSONObjectJsonObj2.put("c_biz_combo", objLIZ3);
                    }
                    Object objLIZ4 = currentItem.C.LIZ(C608240Nmd.LJIL);
                    if (objLIZ4 != null) {
                        jSONObjectJsonObj2.put("buyin_track", objLIZ4);
                    }
                    C609010Nns c609010Nns4 = currentItem.z;
                    if (c609010Nns4 != null && (str2 = c609010Nns4.LIZJ) != null) {
                        StringExtensionsKt.putJSONString(jSONObjectJsonObj2, str2);
                    }
                    if (C337620D5h.LIZJ(str5)) {
                        jSONObjectJsonObj2.accumulate("ecom_scene_id", require.LIZ.getSceneId());
                    }
                    IECCommonService.DefaultImpls.showSkuPanel$default(iECCommonService2, supportFragmentManager, new SkuParams(null, null, null, Boolean.FALSE, null, -1, null, null, null, false, false, "", 0, false, str13, str9, null, true, null, null, str5, str6, "", null, strLJIIIIZZ, false, actionType, 304, null, null, 0, null, null, null, null, null, 0, null, null, null, null, 0, null, null, null, null, false, 0, null, null, 0, null, 0, null, 0.5f, null, null, null, null, null, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectJsonObj2), strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, mapLJ, null, "", null, 0L, "ECShopAddCartStarter-addToCart", null, null, null, null, null, true, null, null, null, null, null, null, MapsKt__MapsKt.emptyMap(), 0, 0, false, null, "3003002002", strRelease2, false, null, null, null, null, null, null, null, null), null, btmModel, null, null, null, null, null, new ALambdaS891S0100000_7(function3, (Function3<? super String, ? super String, ? super Long, Unit>) 37), null, 0, null, null, 14336, null);
                }
            }
        }
    }
}
