package X;

import com.GlobalProxyLancet;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.json.JSONObject;

/* renamed from: X.0Czm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C336110Czm {
    public static final List<String> LIZ;

    static {
        Object shopSetting;
        Object arrayList = new ArrayList();
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("iesec_sku_api_entrance_info_keys", List.class, arrayList, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    arrayList = OptSettingManager.getShopSetting("iesec_sku_api_entrance_info_keys", obj, arrayList);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("iesec_sku_api_entrance_info_keys", List.class, arrayList, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    arrayList = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.ab.ece", "get2yasku1api1ent7inf2key5", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("iesec_sku_api_entrance_info_keys");
                if (shopSetting == null || !TypeIntrinsics.isMutableList(shopSetting)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("iesec_sku_api_entrance_info_keys", List.class, arrayList, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("iesec_sku_api_entrance_info_keys", obj2, arrayList);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("iesec_sku_api_entrance_info_keys", List.class, arrayList, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.ab.ece", "get2yasku1api1ent7inf2key5", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = arrayList;
                    }
                    C336040Czf.LIZLLL.put("iesec_sku_api_entrance_info_keys", shopSetting);
                }
                arrayList = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ab.ece", "get2yasku1api1ent7inf2key5", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        LIZ = (List) arrayList;
    }

    public static final int LIZIZ(Number number) {
        float f = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getSystem().getDisplayMetrics().density;
        if (f == 0.0f) {
            return 0;
        }
        return (int) (number.floatValue() / f);
    }

    public static final String LIZ(String str) {
        JSONObject jSONObject;
        Intrinsics.checkNotNullParameter(str, "<this>");
        if (LIZ.isEmpty()) {
            return str;
        }
        JSONObject jSONObject2 = new JSONObject();
        if (!Intrinsics.areEqual(str, "null")) {
            jSONObject = C337620D5h.LJIIZILJ(str);
        } else {
            jSONObject = new JSONObject();
        }
        Iterator<String> itKeys = jSONObject.keys();
        Intrinsics.checkNotNullExpressionValue(itKeys, "keys(...)");
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            String strOptString = jSONObject.optString(next);
            Intrinsics.checkNotNull(strOptString);
            if (strOptString.length() > 0 && LIZ.contains(next)) {
                jSONObject2.put(next, strOptString);
            }
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject2);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }
}
