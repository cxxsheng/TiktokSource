package X;

import com.bytedance.android.btm.api.util.BtmExtKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.commerce.sdk.anchorv3.share.jsbpanel.EcomActivityLynxQrCodeParams;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: X.15mB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20660415mB {
    public static final /* synthetic */ int LIZ = 0;

    public static Map LIZIZ(JSONArray actionList) {
        Intrinsics.checkNotNullParameter(actionList, "actionList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Object> list = BtmExtKt.toList(actionList);
        if (list != null) {
            for (Object obj : list) {
                if (obj instanceof String) {
                    if (Intrinsics.areEqual(obj, "copy")) {
                        linkedHashMap.put("copy", ProfileManager.VERSION);
                    } else if (Intrinsics.areEqual(obj, "qr_code")) {
                        linkedHashMap.put("qr_code", ProfileManager.VERSION);
                    }
                }
            }
        }
        return linkedHashMap;
    }

    public static C20661215mJ LIZ(JSONObject configInfo) {
        Intrinsics.checkNotNullParameter(configInfo, "configInfo");
        String strOptString = configInfo.optString("panelType");
        C20662315mU c20662315mU = new C20662315mU();
        c20662315mU.LIZ = true;
        c20662315mU.LIZIZ = true;
        C20662415mV c20662415mV = new C20662415mV(c20662315mU);
        JSONArray jSONArray = JSONObjectProtectorUtils.getJSONArray(configInfo, "channelList");
        Intrinsics.checkNotNullExpressionValue(jSONArray, "getJSONArray(...)");
        Map mapLIZJ = LIZJ(jSONArray);
        JSONArray jSONArray2 = JSONObjectProtectorUtils.getJSONArray(configInfo, "actionList");
        Intrinsics.checkNotNullExpressionValue(jSONArray2, "getJSONArray(...)");
        Map mapLIZIZ = LIZIZ(jSONArray2);
        if (Intrinsics.areEqual(strOptString, "0")) {
            C20660715mE c20660715mE = new C20660715mE();
            c20660715mE.LIZ(mapLIZIZ);
            c20660715mE.LIZIZ(mapLIZJ);
            c20660715mE.LIZJ(EcomActivityLynxQrCodeParams.INSTANCE);
            c20660715mE.LIZ = 1;
            return new C20661215mJ(c20660715mE);
        }
        if (Intrinsics.areEqual(strOptString, ProfileManager.VERSION)) {
            C20660715mE c20660715mE2 = new C20660715mE();
            c20660715mE2.LIZ(mapLIZIZ);
            c20660715mE2.LIZIZ(mapLIZJ);
            c20660715mE2.LIZ = 1;
            c20660715mE2.LIZJ(EcomActivityLynxQrCodeParams.INSTANCE);
            c20660715mE2.LJII = c20662415mV;
            return new C20661215mJ(c20660715mE2);
        }
        C20660715mE c20660715mE3 = new C20660715mE();
        c20660715mE3.LIZ(mapLIZIZ);
        c20660715mE3.LIZIZ(mapLIZJ);
        c20660715mE3.LIZ = 1;
        c20660715mE3.LIZJ(EcomActivityLynxQrCodeParams.INSTANCE);
        return new C20661215mJ(c20660715mE3);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    public static Map LIZJ(JSONArray channelList) {
        Intrinsics.checkNotNullParameter(channelList, "channelList");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        List<Object> list = BtmExtKt.toList(channelList);
        if (list != null) {
            for (Object obj : list) {
                if (obj instanceof String) {
                    String str = (String) obj;
                    switch (str.hashCode()) {
                        case -929929834:
                            if (str.equals("weixin_moments")) {
                                linkedHashMap.put("weixin_moments", ProfileManager.VERSION);
                                break;
                            } else {
                                break;
                            }
                        case -791575966:
                            if (str.equals("weixin")) {
                                linkedHashMap.put("weixin", ProfileManager.VERSION);
                                break;
                            } else {
                                break;
                            }
                        case 3616:
                            if (str.equals("qq")) {
                                linkedHashMap.put("qq", ProfileManager.VERSION);
                                break;
                            } else {
                                break;
                            }
                        case 108102557:
                            if (str.equals("qzone")) {
                                linkedHashMap.put("qzone", ProfileManager.VERSION);
                                break;
                            } else {
                                break;
                            }
                        case 113011944:
                            if (str.equals("weibo")) {
                                linkedHashMap.put("weibo", ProfileManager.VERSION);
                                break;
                            } else {
                                break;
                            }
                    }
                }
            }
        }
        return linkedHashMap;
    }
}
