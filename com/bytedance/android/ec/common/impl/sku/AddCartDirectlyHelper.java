package com.bytedance.android.ec.common.impl.sku;

import com.bytedance.android.ec.core.hybrid.utils.ECLiveHybridUtil;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class AddCartDirectlyHelper {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(int i) {
        return i == 301;
    }

    public static boolean LIZIZ(int i) {
        return i == 101;
    }

    public static void LJ(String str, JSONObject jSONObject) {
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("sku_session_id", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("status_code", 2);
            jSONObject2.put("response", jSONObject3);
            ECLiveHybridUtil.enqueueEvent("ecom.sku.add.cart", jSONObject2);
            return;
        }
        jSONObject.put("status_msg", jSONObject.optString("msg"));
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("sku_session_id", str);
        jSONObject4.put("response", jSONObject);
        ECLiveHybridUtil.enqueueEvent("ecom.sku.add.cart", jSONObject4);
    }

    public static void LIZLLL(String str, Integer num, String str2, JSONObject jSONObject) {
        if (jSONObject == null) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("status_code", 2);
            jSONObject2.put("scene_type", num);
            jSONObject2.put("product_id", str2);
            jSONObject2.put("promotion_id", str);
            ECLiveHybridUtil.enqueueEvent("ecom.sku.add.cart", jSONObject2);
            return;
        }
        String strOptString = jSONObject.optString("msg");
        jSONObject.put("scene_type", num);
        jSONObject.put("product_id", str2);
        jSONObject.put("promotion_id", str);
        jSONObject.put("status_msg", strOptString);
        ECLiveHybridUtil.enqueueEvent("ecom.sku.add.cart", jSONObject);
    }

    public static void LJFF(Integer num, String str, String btmShowId, String str2, Map map) {
        String string;
        Intrinsics.checkNotNullParameter(btmShowId, "btmShowId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("btm_show_id", btmShowId);
            jSONObject.put("cart_id", str2);
            jSONObject.put("product_id", str);
            jSONObject.put("scene_type", num);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        String str3 = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            string = value.toString();
                        } else {
                            string = null;
                        }
                        jSONObject.put(str3, string);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.sk.add5", "senacar1fa", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ECEventService.INSTANCE.logV3("add_cart_fail", jSONObject);
    }

    public static void LJI(Integer num, String str, String btmShowId, String str2, Map map) {
        String string;
        Intrinsics.checkNotNullParameter(btmShowId, "btmShowId");
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("btm_show_id", btmShowId);
            jSONObject.put("cart_id", str2);
            jSONObject.put("product_id", str);
            jSONObject.put("scene_type", num);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    if (entry.getValue() != null) {
                        String str3 = (String) entry.getKey();
                        Object value = entry.getValue();
                        if (value != null) {
                            string = value.toString();
                        } else {
                            string = null;
                        }
                        jSONObject.put(str3, string);
                    }
                }
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.com.im.sk.add5", "senacar1su", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ECEventService.INSTANCE.logV3("add_cart_success", jSONObject);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:110:0x02b0 A[Catch: Exception -> 0x0301, LOOP:3: B:108:0x02aa->B:110:0x02b0, LOOP_END, TryCatch #6 {Exception -> 0x0301, blocks: (B:86:0x0242, B:87:0x024c, B:89:0x0254, B:90:0x0259, B:92:0x0261, B:93:0x0266, B:95:0x026e, B:96:0x0271, B:100:0x0286, B:103:0x0293, B:105:0x029b, B:107:0x02a1, B:108:0x02aa, B:110:0x02b0, B:111:0x02be, B:113:0x02c9, B:114:0x02da, B:117:0x02e1, B:99:0x0282), top: B:182:0x0242 }] */
    /* JADX WARN: Removed duplicated region for block: B:113:0x02c9 A[Catch: Exception -> 0x0301, TryCatch #6 {Exception -> 0x0301, blocks: (B:86:0x0242, B:87:0x024c, B:89:0x0254, B:90:0x0259, B:92:0x0261, B:93:0x0266, B:95:0x026e, B:96:0x0271, B:100:0x0286, B:103:0x0293, B:105:0x029b, B:107:0x02a1, B:108:0x02aa, B:110:0x02b0, B:111:0x02be, B:113:0x02c9, B:114:0x02da, B:117:0x02e1, B:99:0x0282), top: B:182:0x0242 }] */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x032a  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:161:0x042f  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0242 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0254 A[Catch: Exception -> 0x0301, TryCatch #6 {Exception -> 0x0301, blocks: (B:86:0x0242, B:87:0x024c, B:89:0x0254, B:90:0x0259, B:92:0x0261, B:93:0x0266, B:95:0x026e, B:96:0x0271, B:100:0x0286, B:103:0x0293, B:105:0x029b, B:107:0x02a1, B:108:0x02aa, B:110:0x02b0, B:111:0x02be, B:113:0x02c9, B:114:0x02da, B:117:0x02e1, B:99:0x0282), top: B:182:0x0242 }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0261 A[Catch: Exception -> 0x0301, TryCatch #6 {Exception -> 0x0301, blocks: (B:86:0x0242, B:87:0x024c, B:89:0x0254, B:90:0x0259, B:92:0x0261, B:93:0x0266, B:95:0x026e, B:96:0x0271, B:100:0x0286, B:103:0x0293, B:105:0x029b, B:107:0x02a1, B:108:0x02aa, B:110:0x02b0, B:111:0x02be, B:113:0x02c9, B:114:0x02da, B:117:0x02e1, B:99:0x0282), top: B:182:0x0242 }] */
    /* JADX WARN: Removed duplicated region for block: B:95:0x026e A[Catch: Exception -> 0x0301, TryCatch #6 {Exception -> 0x0301, blocks: (B:86:0x0242, B:87:0x024c, B:89:0x0254, B:90:0x0259, B:92:0x0261, B:93:0x0266, B:95:0x026e, B:96:0x0271, B:100:0x0286, B:103:0x0293, B:105:0x029b, B:107:0x02a1, B:108:0x02aa, B:110:0x02b0, B:111:0x02be, B:113:0x02c9, B:114:0x02da, B:117:0x02e1, B:99:0x0282), top: B:182:0x0242 }] */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0282 A[Catch: Exception -> 0x0301, TryCatch #6 {Exception -> 0x0301, blocks: (B:86:0x0242, B:87:0x024c, B:89:0x0254, B:90:0x0259, B:92:0x0261, B:93:0x0266, B:95:0x026e, B:96:0x0271, B:100:0x0286, B:103:0x0293, B:105:0x029b, B:107:0x02a1, B:108:0x02aa, B:110:0x02b0, B:111:0x02be, B:113:0x02c9, B:114:0x02da, B:117:0x02e1, B:99:0x0282), top: B:182:0x0242 }] */
    /* JADX WARN: Type inference failed for: r7v2 */
    /* JADX WARN: Type inference failed for: r7v5, types: [com.bytedance.android.ec.model.ECAddCartExtraParams] */
    /* JADX WARN: Type inference failed for: r7v7, types: [java.lang.StringBuilder] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(final int r61, final int r62, X.C348360DeR r63, java.util.List r64, final android.content.Context r65, final java.lang.String r66, final java.lang.String r67, final java.lang.String r68, final java.lang.String r69, final java.lang.String r70, java.lang.String r71, java.lang.String r72, java.lang.String r73, final java.lang.String r74, final java.lang.String r75, java.lang.String[] r76, java.lang.String r77, final boolean r78, java.lang.String r79, boolean r80, java.lang.String r81, com.bytedance.android.btm.api.model.IBtmModel r82, boolean r83, final java.lang.String r84, final com.bytedance.android.ec.common.api.AddCartListener r85, final kotlin.jvm.functions.Function1 r86, final java.lang.String r87, final java.lang.Integer r88, java.util.Map r89, final java.lang.String r90, final java.lang.String r91, java.lang.String r92, com.bytedance.android.ec.model.ECAddCartExtraParams r93) {
        /*
            Method dump skipped, instructions count: 1127
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.common.impl.sku.AddCartDirectlyHelper.LIZJ(int, int, X.0DeR, java.util.List, android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String[], java.lang.String, boolean, java.lang.String, boolean, java.lang.String, com.bytedance.android.btm.api.model.IBtmModel, boolean, java.lang.String, com.bytedance.android.ec.common.api.AddCartListener, kotlin.jvm.functions.Function1, java.lang.String, java.lang.Integer, java.util.Map, java.lang.String, java.lang.String, java.lang.String, com.bytedance.android.ec.model.ECAddCartExtraParams):void");
    }
}
