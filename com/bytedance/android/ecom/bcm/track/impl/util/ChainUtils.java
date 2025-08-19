package com.bytedance.android.ecom.bcm.track.impl.util;

import X.C2300331EuC;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.BcmSDK;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.bcm.api.model.BcmRawChain;
import com.bytedance.android.btm.api.model.BtmModel;
import com.bytedance.android.btm.api.model.IBtmModel;
import com.bytedance.android.btm.api.model.TokenModel;
import com.bytedance.android.ecom.bcm.track.impl.setting.Setting;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class ChainUtils {
    public static final ChainUtils LIZ = new ChainUtils();

    public static boolean LJFF(BcmRawChain.Item item) {
        BcmParams page;
        JSONObject jSONObject;
        BcmRawChain.Item.Content content = item.getContent();
        if (content != null && (page = content.getPage()) != null && (jSONObject = page.toJSONObject()) != null && jSONObject.length() != 0) {
            return true;
        }
        return false;
    }

    public static boolean LJI(BcmRawChain.Item item) {
        BcmParams unit;
        JSONObject jSONObject;
        BcmRawChain.Item.Content content = item.getContent();
        if (content != null && (unit = content.getUnit()) != null && (jSONObject = unit.toJSONObject()) != null && jSONObject.length() != 0) {
            return true;
        }
        return false;
    }

    public static String LIZLLL(IBtmModel iBtmModel) {
        BcmRawChain bcmRawChainLIZ = LIZ(iBtmModel, CollectionsKt__CollectionsJVMKt.listOf("page_show"), Setting.LIZ.LJIILJJIL().LIZIZ());
        if (bcmRawChainLIZ != null) {
            JSONArray jSONArray = new JSONArray();
            Iterator<T> it = bcmRawChainLIZ.getList().iterator();
            while (it.hasNext()) {
                jSONArray.put(((BcmRawChain.Item) it.next()).getBtm());
            }
            return jSONArray.toString();
        }
        return null;
    }

    public static String LJ(BcmRawChain bcmRawChain) {
        if (bcmRawChain.getList().size() == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (BcmRawChain.Item item : bcmRawChain.getList()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(item.getBtm());
            sb2.append(',');
            sb.append(StringBuilderCache.release(sb2));
        }
        String strSubstring = sb.substring(0, sb.length() - 1);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "sb.substring(0, sb.length - 1)");
        return strSubstring;
    }

    public static String LIZJ(IBtmModel iBtmModel, Function1 function1) {
        List<String> listListOf;
        BcmRawChain bcmChainByFinder;
        if (Setting.LIZ.LJIIJ().LIZJ() != 1) {
            return null;
        }
        if (Setting.LIZ.LJFF() == 1) {
            listListOf = C2300331EuC.LIZ;
        } else {
            listListOf = CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"page_show", "ecom_entrance", "ecom_sec"});
        }
        int iLIZ = Setting.LIZ.LJIIJ().LIZ();
        if (Setting.LIZ.LJIIJ().LIZIZ() == 1 && (iBtmModel instanceof TokenModel)) {
            bcmChainByFinder = BcmSDK.LIZ.getBcmChainByToken(((TokenModel) iBtmModel).getSourceBtmToken(), listListOf, iLIZ, true);
        } else if (iBtmModel instanceof BtmModel) {
            bcmChainByFinder = BcmSDK.LIZ.getBcmChainByBtmModel((BtmModel) iBtmModel, listListOf, iLIZ, true);
        } else {
            bcmChainByFinder = BcmSDK.LIZ.getBcmChainByFinder(null, listListOf, iLIZ, true);
        }
        if (bcmChainByFinder == null) {
            return null;
        }
        if (function1 != null) {
            function1.invoke(bcmChainByFinder);
        }
        JSONObject json = bcmChainByFinder.toJSON();
        if (json == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(json);
    }

    /* JADX WARN: Removed duplicated region for block: B:69:0x01a5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.bytedance.android.bcm.api.model.BcmRawChain LIZ(com.bytedance.android.btm.api.model.IBtmModel r18, java.util.List r19, int r20) {
        /*
            Method dump skipped, instructions count: 425
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ecom.bcm.track.impl.util.ChainUtils.LIZ(com.bytedance.android.btm.api.model.IBtmModel, java.util.List, int):com.bytedance.android.bcm.api.model.BcmRawChain");
    }
}
