package X;

import android.content.Context;
import android.view.View;
import com.bytedance.android.ec.core.utils.ECUrlUtil;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.shopping.anchorv4.bottom.EnterShopMeta;
import com.bytedance.android.shopping.anchorv4.dto.base.Action;
import com.bytedance.android.shopping.anchorv4.dto.meta.CommonMeta;
import com.bytedance.android.shopping.anchorv4.log.AdLogUtils;
import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.android.shopping.anchorv4.voavhs.shop.AnchorV4ShopAndStoreMeta;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.google.gson.internal.LinkedTreeMap;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0CgV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C324160CgV implements InterfaceC319430CXi {
    public static final C324110CgQ d = new C324110CgQ();
    public final AnchorV4VM a;
    public final Context b;
    public final AnchorV4ShopAndStoreMeta c;

    @Override // X.InterfaceC319430CXi
    public final void G(Action action, Object obj) {
    }

    @Override // X.InterfaceC319430CXi
    public final Function0<Unit> I(Action action) {
        return null;
    }

    public static String LIZIZ(String str) {
        if (str != null) {
            return ECUrlUtil.INSTANCE.replaceOrAppendUriParameter(str, "entrance_location", "product_detail_card");
        }
        return str;
    }

    public C324160CgV(AnchorV4VM viewModel, Context context, AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = viewModel;
        this.b = context;
        this.c = anchorV4ShopAndStoreMeta;
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0220  */
    @Override // X.InterfaceC319430CXi
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void h0(android.view.View r25, com.bytedance.android.shopping.anchorv4.dto.base.Action r26, java.lang.Object r27) throws org.json.JSONException, java.lang.NumberFormatException {
        /*
            Method dump skipped, instructions count: 978
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C324160CgV.h0(android.view.View, com.bytedance.android.shopping.anchorv4.dto.base.Action, java.lang.Object):void");
    }

    public static void LIZ(C324160CgV c324160CgV, View view, String str, Boolean bool, String str2, boolean z, String str3, int i) {
        String str4;
        Object obj;
        boolean zBooleanValue;
        LinkedTreeMap<String, Object> trackMeta;
        String str5;
        String strOptString;
        Map<String, ? extends Object> mapLIZ;
        String strLIZIZ;
        String str6;
        String entranceInfo;
        JSONObject jSONObjectOrNull;
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta;
        LinkedTreeMap<String, Object> trackMeta2;
        Boolean bool2;
        LinkedTreeMap<String, Object> trackMeta3;
        String str7 = str2;
        if ((i & 8) != 0) {
            str7 = "product_detail_card";
        }
        if ((i & 16) != 0) {
            str4 = "click_store_entrance";
        } else {
            str4 = null;
        }
        if ((i & 32) != 0) {
            z = false;
        }
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta2 = c324160CgV.c;
        if (anchorV4ShopAndStoreMeta2 != null && (trackMeta3 = anchorV4ShopAndStoreMeta2.getTrackMeta()) != null) {
            obj = trackMeta3.get("is_exist_follow");
        } else {
            obj = null;
        }
        if ((obj instanceof Boolean) && (bool2 = (Boolean) obj) != null) {
            zBooleanValue = bool2.booleanValue();
        } else {
            zBooleanValue = false;
        }
        if (str3 != null && (anchorV4ShopAndStoreMeta = c324160CgV.c) != null && (trackMeta2 = anchorV4ShopAndStoreMeta.getTrackMeta()) != null) {
            trackMeta2.put("click_area", str3);
        }
        AnchorV4ShopAndStoreMeta anchorV4ShopAndStoreMeta3 = c324160CgV.c;
        if (anchorV4ShopAndStoreMeta3 != null) {
            trackMeta = anchorV4ShopAndStoreMeta3.getTrackMeta();
        } else {
            trackMeta = null;
        }
        EnterShopMeta enterShopMeta = new EnterShopMeta(str, trackMeta, false, null, null, null, null);
        enterShopMeta.fillCommonMeta(c324160CgV.a.bl1());
        C334960Cxv c334960Cxv = new C334960Cxv(enterShopMeta, c324160CgV.a);
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            str5 = "shop";
        } else {
            str5 = "window";
        }
        c334960Cxv.LIZ(view, "a1.b8094.c4307.d3324", str7, str5, str4, zBooleanValue);
        CommonMeta commonMetaBl1 = c324160CgV.a.bl1();
        if (commonMetaBl1 != null && (entranceInfo = commonMetaBl1.getEntranceInfo()) != null && (jSONObjectOrNull = StringExtensionsKt.toJSONObjectOrNull(entranceInfo)) != null) {
            strOptString = jSONObjectOrNull.optString("log_extra");
        } else {
            strOptString = null;
        }
        CommonMeta commonMetaBl12 = c324160CgV.a.bl1();
        if (commonMetaBl12 != null && (mapLIZ = C328180Cmz.LIZ(commonMetaBl12)) != null) {
            if (z) {
                mapLIZ.put("module", "店铺推荐");
            }
        } else {
            mapLIZ = null;
        }
        CommonMeta commonMetaBl13 = c324160CgV.a.bl1();
        if (commonMetaBl13 != null && (strLIZIZ = C328180Cmz.LIZIZ(commonMetaBl13)) != null) {
            AdLogUtils.LIZ.getClass();
            if (strLIZIZ.length() != 0) {
                ECAppInfoService eCAppInfoService = ECAppInfoService.INSTANCE;
                if (!eCAppInfoService.isSaas() && !eCAppInfoService.isTobSaas()) {
                    IEShoppingHostService iEShoppingHostService = AdLogUtils.LIZIZ;
                    if (iEShoppingHostService != null) {
                        if (z) {
                            str6 = "button";
                        } else {
                            str6 = "shop_card";
                        }
                        iEShoppingHostService.postAdEvent("product_detail_ad", "otherclick", str6, strLIZIZ, strOptString, mapLIZ, null, "umeng");
                        return;
                    }
                    return;
                }
                AdLogUtils.LIZ().logAdTrack("otherclick", null, Long.valueOf(Long.parseLong(strLIZIZ)), strOptString);
            }
        }
    }
}
