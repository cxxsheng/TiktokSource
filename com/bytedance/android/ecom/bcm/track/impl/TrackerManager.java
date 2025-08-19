package com.bytedance.android.ecom.bcm.track.impl;

import X.AbstractC2303671Eza;
import X.C2303521EzL;
import X.C2303641EzX;
import X.InterfaceC2303681Ezb;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.BtmHostDependManager;
import com.bytedance.android.btm.api.inner.ALogger;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.ecom.bcm.track.api.p007const.AppendScene;
import com.bytedance.android.ecom.bcm.track.impl.live.ECLiveTracker;
import com.bytedance.android.ecom.bcm.track.impl.mall.VideoGuideMall;
import com.bytedance.android.ecom.bcm.track.impl.marketing.ECMarketingTracker;
import com.bytedance.android.ecom.bcm.track.impl.search.SearchTracker;
import com.bytedance.android.ecom.bcm.track.impl.sec.SecTracker;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.android.ecom.bcm.track.impl.type.TypeTracker;
import com.bytedance.android.ecom.bcm.track.impl.util.ChainUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS348S0000000_50;
import kotlin.jvm.internal.ALambdaS832S0100000_1;
import kotlin.text.StringsKt__StringsJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class TrackerManager {
    public static final List<InterfaceC2303681Ezb> LIZ;

    static {
        ArrayList arrayList = new ArrayList();
        LIZ = arrayList;
        arrayList.add(new SearchTracker());
        arrayList.add(new C2303521EzL());
        arrayList.add(new VideoGuideMall());
        arrayList.add(new SecTracker());
        arrayList.add(new TypeTracker());
        arrayList.add(new VideoGuideMall() { // from class: X.1EzM
            static {
                new Object() { // from class: X.0NCN
                };
            }

            @Override // com.bytedance.android.ecom.bcm.track.impl.mall.VideoGuideMall
            public final List<String> LJFF() {
                return CollectionsKt__CollectionsJVMKt.listOf("xtab_toast_info");
            }

            @Override // com.bytedance.android.ecom.bcm.track.impl.mall.VideoGuideMall, X.AbstractC2303671Eza, X.InterfaceC2303681Ezb
            public final void LIZ(IBtmModel iBtmModel, C2303641EzX c2303641EzX, AppendScene appendScene) {
                BcmParams page;
                if (Setting.LIZ.LJIILLIIL().LIZ() != 1) {
                    return;
                }
                ChainUtils chainUtils = ChainUtils.LIZ;
                List<String> listLJFF = LJFF();
                chainUtils.getClass();
                BcmRawChain bcmRawChainLIZ = ChainUtils.LIZ(iBtmModel, listLJFF, 20);
                if (bcmRawChainLIZ != null && bcmRawChainLIZ.getList().size() != 0) {
                    this.LIZIZ = ChainUtils.LJ(bcmRawChainLIZ);
                    try {
                        C0O6Q c0o6qLJI = VideoGuideMall.LJI(C0O6O.LIZ(this, bcmRawChainLIZ.getList()), LJ(bcmRawChainLIZ, this.LIZIZ));
                        if (c0o6qLJI.LIZ != null) {
                            BcmParams bcmParams = new BcmParams();
                            BcmRawChain.Item.Content content = c0o6qLJI.LIZ.getContent();
                            BcmParams unit = null;
                            if (content != null) {
                                page = content.getPage();
                            } else {
                                page = null;
                            }
                            bcmParams.merge(page);
                            BcmRawChain.Item.Content content2 = c0o6qLJI.LIZ.getContent();
                            if (content2 != null) {
                                unit = content2.getUnit();
                            }
                            bcmParams.merge(unit);
                            if (!bcmParams.toMap().isEmpty()) {
                                c2303641EzX.LIZIZ(bcmParams.toJSONObject().putOpt("chain_length", Integer.valueOf(c0o6qLJI.LIZIZ - 1)), "xtab_toast_info");
                            }
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.im.ma.XTabToastGuideMall", "appendEntranceInfo", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            }
        });
        arrayList.add(new ECMarketingTracker());
        arrayList.add(new AbstractC2303671Eza() { // from class: X.1EzK
            @Override // X.AbstractC2303671Eza, X.InterfaceC2303681Ezb
            public final void LIZ(IBtmModel iBtmModel, C2303641EzX c2303641EzX, AppendScene appendScene) throws JSONException {
                BcmParams page;
                String strOptString$default;
                if (Setting.LIZ.LJIIJJI().LIZ() != 1) {
                    return;
                }
                ChainUtils chainUtils = ChainUtils.LIZ;
                List listListOf = CollectionsKt__CollectionsJVMKt.listOf("ecom_entrance");
                chainUtils.getClass();
                BcmRawChain bcmRawChainLIZ = ChainUtils.LIZ(iBtmModel, listListOf, 20);
                if (bcmRawChainLIZ != null && !bcmRawChainLIZ.getList().isEmpty()) {
                    Iterator<BcmRawChain.Item> it = bcmRawChainLIZ.getList().iterator();
                    while (it.hasNext()) {
                        BcmRawChain.Item.Content content = it.next().getContent();
                        if (content != null && (page = content.getPage()) != null && (strOptString$default = BcmParams.optString$default(page, "mall_from_purchase_order_id", null, 2, null)) != null && strOptString$default.length() != 0) {
                            c2303641EzX.LIZIZ(strOptString$default, "mall_from_purchase_order_id");
                            return;
                        }
                    }
                }
            }
        });
        arrayList.add(new ECLiveTracker());
        arrayList.add(new InterfaceC2303681Ezb() { // from class: X.1EzN
            public static boolean LIZIZ(String str, List list, boolean z) {
                if (list.isEmpty()) {
                    return z;
                }
                if (!(list instanceof Collection) || !list.isEmpty()) {
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(str2);
                        sb.append('.');
                        if (StringsKt__StringsJVMKt.startsWith$default(str, StringBuilderCache.release(sb), false, 2, null)) {
                            return true;
                        }
                    }
                }
                return false;
            }

            @Override // X.InterfaceC2303681Ezb
            public final void LIZ(IBtmModel iBtmModel, C2303641EzX c2303641EzX, AppendScene appendScene) throws JSONException {
                BcmParams page;
                Object objOpt;
                boolean zIsEmpty;
                if (Setting.LIZ.LJI().LIZIZ() != 1) {
                    return;
                }
                ChainUtils chainUtils = ChainUtils.LIZ;
                List<String> list = C2300331EuC.LIZ;
                chainUtils.getClass();
                BcmRawChain bcmRawChainLIZ = ChainUtils.LIZ(iBtmModel, list, 20);
                if (bcmRawChainLIZ != null && !bcmRawChainLIZ.getList().isEmpty()) {
                    for (C2303631EzW c2303631EzW : Setting.LIZ.LJI().LIZ()) {
                        List<BcmRawChain.Item> list2 = bcmRawChainLIZ.getList();
                        final List<String> listLIZ = c2303631EzW.LIZ();
                        if (listLIZ.isEmpty()) {
                            ALogger.INSTANCE.bcm("EcomBcmTracker_GeneralTracker", false, AFLambdaS348S0000000_50.get$arr$(221));
                        } else {
                            for (BcmRawChain.Item item : list2) {
                                final String btm = item.getBtm();
                                if (btm != null) {
                                    BcmRawChain.Item.Content content = item.getContent();
                                    if (LIZIZ(btm, c2303631EzW.LIZLLL(), true)) {
                                        List<String> listLIZJ = c2303631EzW.LIZJ();
                                        if (content != null) {
                                            LinkedHashMap linkedHashMap = new LinkedHashMap();
                                            if (listLIZ.size() != listLIZJ.size()) {
                                                listLIZJ = listLIZ;
                                            }
                                            int size = listLIZ.size();
                                            for (int i = 0; i < size; i++) {
                                                String str = listLIZ.get(i);
                                                BcmParams unit = content.getUnit();
                                                if ((unit != null && (objOpt = unit.opt(str)) != null) || ((page = content.getPage()) != null && (objOpt = page.opt(str)) != null)) {
                                                    if (objOpt instanceof String) {
                                                        if (((String) objOpt).length() != 0) {
                                                            linkedHashMap.put(listLIZJ.get(i), objOpt);
                                                        }
                                                    } else {
                                                        if (objOpt instanceof List) {
                                                            zIsEmpty = ((List) objOpt).isEmpty();
                                                        } else if (objOpt instanceof Map) {
                                                            zIsEmpty = ((Map) objOpt).isEmpty();
                                                        } else if (!(objOpt instanceof JSONObject) || ((JSONObject) objOpt).length() != 0) {
                                                            linkedHashMap.put(listLIZJ.get(i), objOpt);
                                                        }
                                                        if (!zIsEmpty) {
                                                            linkedHashMap.put(listLIZJ.get(i), objOpt);
                                                        }
                                                    }
                                                }
                                            }
                                            for (Map.Entry entry : linkedHashMap.entrySet()) {
                                                c2303641EzX.LIZIZ(entry.getValue(), (String) entry.getKey());
                                            }
                                            ALogger.INSTANCE.bcm("EcomBcmTracker_GeneralTracker", false, new Function0<String>() { // from class: com.bytedance.android.ecom.bcm.track.impl.general.GeneralTracker$findAndSetBcm$3
                                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                                {
                                                    super(0);
                                                }

                                                @Override // kotlin.jvm.functions.Function0
                                                public /* bridge */ /* synthetic */ String invoke() {
                                                    StringBuilder sb = StringBuilderCache.get();
                                                    sb.append("Find ");
                                                    sb.append(CollectionsKt___CollectionsKt.joinToString$default(listLIZ, null, "[", "]", 0, null, null, 57, null));
                                                    sb.append(" success, from ");
                                                    sb.append(btm);
                                                    return StringBuilderCache.release(sb);
                                                }
                                            });
                                        }
                                    }
                                    if (LIZIZ(btm, c2303631EzW.LIZIZ(), false)) {
                                        break;
                                    }
                                }
                            }
                            ALogger.INSTANCE.bcm("EcomBcmTracker_GeneralTracker", false, new Function0<String>() { // from class: com.bytedance.android.ecom.bcm.track.impl.general.GeneralTracker$findAndSetBcm$4
                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                {
                                    super(0);
                                }

                                @Override // kotlin.jvm.functions.Function0
                                public /* bridge */ /* synthetic */ String invoke() {
                                    StringBuilder sb = StringBuilderCache.get();
                                    sb.append("Could not found ");
                                    sb.append(CollectionsKt___CollectionsKt.joinToString$default(listLIZ, null, "[", "]", 0, null, null, 57, null));
                                    sb.append('.');
                                    return StringBuilderCache.release(sb);
                                }
                            });
                        }
                    }
                }
            }
        });
    }

    public static C2303641EzX LIZ(IBtmModel iBtmModel, JSONObject jSONObject, AppendScene appendScene) throws JSONException {
        ALogger.INSTANCE.btm("EcomBcmTracker_TrackerManager_TrackerManager", false, new ALambdaS832S0100000_1(jSONObject, 7));
        JSONObject jSONObject2 = new JSONObject();
        ChainUtils.LIZ.getClass();
        jSONObject2.putOpt("btm_list", ChainUtils.LIZLLL(iBtmModel));
        BtmHostDependManager btmHostDependManager = BtmHostDependManager.INSTANCE;
        jSONObject2.putOpt(Constants.EXTRA_KEY_APP_VERSION, btmHostDependManager.getVersionName());
        jSONObject2.putOpt("update_version_code", btmHostDependManager.getUpdateVersionCode());
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        C2303641EzX c2303641EzX = new C2303641EzX(jSONObject, jSONObject2);
        Iterator it = ((ArrayList) LIZ).iterator();
        while (it.hasNext()) {
            try {
                ((InterfaceC2303681Ezb) it.next()).LIZ(iBtmModel, c2303641EzX, appendScene);
                Result.m1866constructorimpl(Unit.INSTANCE);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.eco.bc.tr.im.TrackerManager", "getEntranceModel", "java/lang/Throwable", ProfileManager.VERSION);
                Result.m1866constructorimpl(ResultKt.createFailure(th));
            }
        }
        List<String> listLJIIL = Setting.LIZ.LJIIL();
        if (listLJIIL != null && !listLJIIL.isEmpty()) {
            for (String str : Setting.LIZ.LJIIL()) {
                c2303641EzX.LIZ.remove(str);
                c2303641EzX.LIZIZ.remove(str);
            }
        }
        return c2303641EzX;
    }
}
