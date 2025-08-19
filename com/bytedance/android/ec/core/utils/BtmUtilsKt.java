package com.bytedance.android.ec.core.utils;

import android.util.AndroidRuntimeException;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.bst.api.BstItem;
import com.bytedance.android.bst.api.BstItemBuilder;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS368S0000000_14;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class BtmUtilsKt {
    public static final List<String> LJI(BcmRawChain bcmRawChain) {
        List<BcmRawChain.Item> list;
        if (bcmRawChain != null && (list = bcmRawChain.getList()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                String btm = ((BcmRawChain.Item) it.next()).getBtm();
                if (btm == null) {
                    btm = "";
                }
                arrayList.add(btm);
            }
            return arrayList;
        }
        return null;
    }

    public static final BstItem LJII(BstItemBuilder bstItemBuilder) {
        Intrinsics.checkNotNullParameter(bstItemBuilder, "<this>");
        try {
            return bstItemBuilder.build();
        } catch (AndroidRuntimeException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.btm5", "safbu", "android/util/AndroidRuntimeException", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(e);
            bstItemBuilder.setBtm("c0.d0");
            return bstItemBuilder.build();
        }
    }

    public static final JSONObject LJFF(BcmRawChain bcmRawChain) throws JSONException {
        String btm;
        String btm2;
        String btmShowId;
        String btm3 = null;
        if (bcmRawChain == null || bcmRawChain.getList().size() <= 0) {
            return null;
        }
        BcmRawChain.Item item = (BcmRawChain.Item) CollectionsKt___CollectionsKt.getOrNull(bcmRawChain.getList(), 0);
        BcmRawChain.Item item2 = (BcmRawChain.Item) CollectionsKt___CollectionsKt.getOrNull(bcmRawChain.getList(), 1);
        BcmRawChain.Item item3 = (BcmRawChain.Item) CollectionsKt___CollectionsKt.getOrNull(bcmRawChain.getList(), 2);
        List listReversed = CollectionsKt___CollectionsKt.reversed(bcmRawChain.getList());
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("btm", CollectionsKt___CollectionsKt.joinToString$default(listReversed, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS368S0000000_14.get$arr$(2), 30, null));
        jSONObject.put("btm_show_id", CollectionsKt___CollectionsKt.joinToString$default(listReversed, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, AFLambdaS368S0000000_14.get$arr$(3), 30, null));
        JSONObject jSONObject2 = new JSONObject();
        if (item != null) {
            btm3 = item.getBtm();
        }
        String str = "";
        if (btm3 == null) {
            btm3 = "";
        }
        jSONObject2.put("btm", btm3);
        jSONObject2.put("btm_chain", jSONObject);
        if (item3 == null || (btm = item3.getBtm()) == null) {
            btm = "";
        }
        jSONObject2.put("btm_ppre", btm);
        if (item2 == null || (btm2 = item2.getBtm()) == null) {
            btm2 = "";
        }
        jSONObject2.put("btm_pre", btm2);
        if (item != null && (btmShowId = item.getBtmShowId()) != null) {
            str = btmShowId;
        }
        jSONObject2.put("btm_show_id", str);
        return jSONObject2;
    }

    public static final String LIZIZ(String str, BtmModel btmModel) {
        String strCreateJumpSourceBtmToken;
        Intrinsics.checkNotNullParameter(str, "<this>");
        UrlBuilderV2 urlBuilderV2 = new UrlBuilderV2(str);
        if (btmModel != null && (strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken(btmModel)) != null) {
            urlBuilderV2.addOrReplaceParam("source_btm_token", strCreateJumpSourceBtmToken);
            return urlBuilderV2.build();
        }
        return str;
    }

    public static final void LIZJ(UrlBuilderV2 urlBuilderV2, BtmModel btmModel) {
        String strCreateJumpSourceBtmToken;
        Intrinsics.checkNotNullParameter(urlBuilderV2, "<this>");
        if (btmModel != null && (strCreateJumpSourceBtmToken = BtmSDK.INSTANCE.createJumpSourceBtmToken(btmModel)) != null) {
            urlBuilderV2.addOrReplaceParam("source_btm_token", strCreateJumpSourceBtmToken);
        }
    }

    public static final BtmModel LIZLLL(PageFinder pageFinder, String str) {
        BtmModel btmModel = new BtmModel();
        if (str != null) {
            btmModel.setBtm(str);
        }
        if (pageFinder != null) {
            PageFinder pageFinderVia = PageFinder.via(BtmSDK.INSTANCE.getPageId(pageFinder));
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
        }
        return btmModel;
    }

    public static final BtmModel LIZ(BtmModel btmModel, Map<String, ? extends Object> map) {
        if (btmModel == null || map == null) {
            return btmModel;
        }
        if (btmModel.getBcm() == null) {
            btmModel.setBcm(new BcmParams());
        }
        BcmParams bcm = btmModel.getBcm();
        if (bcm != null) {
            bcm.merge(map);
        } else {
            bcm = null;
        }
        btmModel.setBcm(bcm);
        return btmModel;
    }

    public static final BtmModel LJ(PageFinder pageFinder, String str, BcmParams bcmParams) {
        BtmModel btmModel = new BtmModel();
        if (str != null) {
            btmModel.setBtm(str);
        }
        if (pageFinder != null) {
            PageFinder pageFinderVia = PageFinder.via(BtmSDK.INSTANCE.getPageId(pageFinder));
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            btmModel.setPageFinder(pageFinderVia);
        }
        if (bcmParams != null) {
            btmModel.setBcm(bcmParams);
        }
        return btmModel;
    }
}
