package com.bytedance.android.ec.core.monitor;

import X.C0D0J;
import X.C0D0S;
import X.C0D0T;
import X.C280700Asb;
import X.C335480Cyl;
import X.C335990Cza;
import X.C336040Czf;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.ktextension.KtSafeMethodExtensionKt;
import com.bytedance.android.ec.ab.opt.OptSettingManager;
import com.bytedance.android.ec.core.monitor.listener.ActionRateListener;
import com.bytedance.android.ec.core.utils.StringExtensionsKt;
import com.bytedance.android.ec.core.utils.StringUtilsKt;
import com.bytedance.android.ec.host.api.core.api.IECMonitorService;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.sdk.log.ECLogService;
import com.bytedance.android.ec.sdk.log.ILogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.dataplatform.config.ExperimentEntityUtiilKt;
import com.bytedance.dataplatform.config.Setting;
import com.bytedance.dataplatform.config.SettingPanel;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS37S2000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.random.Random;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class ECProcessMonitor {
    public static final ECProcessMonitor LIZ = new ECProcessMonitor();
    public static final Set<String> LIZIZ = new LinkedHashSet();
    public static final HashMap<String, ActionRateListener> LIZJ = new HashMap<>();
    public static PdpMonitorSetting LIZLLL;

    public static boolean LIZ() {
        if (LIZLLL == null) {
            LIZLLL = LJI();
        }
        PdpMonitorSetting pdpMonitorSetting = LIZLLL;
        if (pdpMonitorSetting != null) {
            return pdpMonitorSetting.getALogSwitch();
        }
        return false;
    }

    public static C335480Cyl LJIILIIL() {
        C335480Cyl c335480Cyl;
        HashMap<String, ActionRateListener> map = LIZJ;
        ActionRateListener actionRateListener = map.get(LJFF("ec_product_detail", "enter_page"));
        if ((actionRateListener instanceof C335480Cyl) && (c335480Cyl = (C335480Cyl) actionRateListener) != null) {
            return c335480Cyl;
        }
        C335480Cyl c335480Cyl2 = new C335480Cyl((ECProcessMonitor$openPdpListener$2$1) new Function0<Unit>() { // from class: com.bytedance.android.ec.core.monitor.ECProcessMonitor$openPdpListener$2$1
            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                HashMap<String, ActionRateListener> map2 = ECProcessMonitor.LIZJ;
                ECProcessMonitor.LIZ.getClass();
                map2.remove(ECProcessMonitor.LJFF("ec_product_detail", "enter_page"));
                return Unit.INSTANCE;
            }
        });
        LIZ.getClass();
        map.put(LJFF("ec_product_detail", "enter_page"), c335480Cyl2);
        return c335480Cyl2;
    }

    public static C0D0S LJIILJJIL() {
        C0D0S c0d0s;
        HashMap<String, ActionRateListener> map = LIZJ;
        ActionRateListener actionRateListener = map.get(LJFF("ec_sku", "enter_page"));
        if ((actionRateListener instanceof C0D0S) && (c0d0s = (C0D0S) actionRateListener) != null) {
            return c0d0s;
        }
        C0D0S c0d0s2 = new C0D0S(AFLambdaS303S0000000_7.get$arr$(153));
        LIZ.getClass();
        map.put(LJFF("ec_sku", "enter_page"), c0d0s2);
        return c0d0s2;
    }

    @SettingPanel("商详监控配置")
    public static final PdpMonitorSetting LJI() {
        Object shopSetting;
        Object pdpMonitorSetting = new PdpMonitorSetting(null, false, false, null, Float.valueOf(0.0f), null, null, null);
        if (!C336040Czf.LIZ()) {
            try {
                if (OptSettingManager.autoAnalysisChangedConfig()) {
                    Object obj = ExperimentEntityUtiilKt.setting("pdp_monitor_setting", PdpMonitorSetting.class, pdpMonitorSetting, Setting.INSTANCE.isSticky());
                    if (obj == null) {
                        Intrinsics.throwNpe();
                    }
                    pdpMonitorSetting = OptSettingManager.getShopSetting("pdp_monitor_setting", obj, pdpMonitorSetting);
                } else {
                    shopSetting = ExperimentEntityUtiilKt.setting("pdp_monitor_setting", PdpMonitorSetting.class, pdpMonitorSetting, Setting.INSTANCE.isSticky());
                    if (shopSetting == null) {
                        Intrinsics.throwNpe();
                    }
                    pdpMonitorSetting = shopSetting;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.e.co.mon.ecp", "get4monset4", "java/lang/Throwable", ProfileManager.VERSION);
            }
        } else {
            try {
                shopSetting = C336040Czf.LIZLLL.get("pdp_monitor_setting");
                if (shopSetting == null || !(shopSetting instanceof PdpMonitorSetting)) {
                    try {
                        if (OptSettingManager.autoAnalysisChangedConfig()) {
                            Object obj2 = ExperimentEntityUtiilKt.setting("pdp_monitor_setting", PdpMonitorSetting.class, pdpMonitorSetting, Setting.INSTANCE.isSticky());
                            if (obj2 == null) {
                                Intrinsics.throwNpe();
                            }
                            shopSetting = OptSettingManager.getShopSetting("pdp_monitor_setting", obj2, pdpMonitorSetting);
                        } else {
                            shopSetting = ExperimentEntityUtiilKt.setting("pdp_monitor_setting", PdpMonitorSetting.class, pdpMonitorSetting, Setting.INSTANCE.isSticky());
                            if (shopSetting == null) {
                                Intrinsics.throwNpe();
                            }
                        }
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.b.a.e.co.mon.ecp", "get4monset4", "java/lang/Throwable", ProfileManager.VERSION);
                        shopSetting = pdpMonitorSetting;
                    }
                    C336040Czf.LIZLLL.put("pdp_monitor_setting", shopSetting);
                }
                pdpMonitorSetting = shopSetting;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.mon.ecp", "get4monset4", "java/lang/Exception", ProfileManager.VERSION);
            }
        }
        return (PdpMonitorSetting) pdpMonitorSetting;
    }

    public static C0D0T LIZJ(String pageName) {
        C0D0T c0d0t;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        HashMap<String, ActionRateListener> map = LIZJ;
        ActionRateListener actionRateListener = map.get(LJFF(pageName, "add_2_cart"));
        if ((actionRateListener instanceof C0D0T) && (c0d0t = (C0D0T) actionRateListener) != null) {
            return c0d0t;
        }
        C0D0T c0d0t2 = new C0D0T(pageName, new ALambdaS105S1000000_7(pageName, 34));
        LIZ.getClass();
        map.put(LJFF(pageName, "add_2_cart"), c0d0t2);
        return c0d0t2;
    }

    public static C0D0J LIZLLL(String pageName) {
        C0D0J c0d0j;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        HashMap<String, ActionRateListener> map = LIZJ;
        ActionRateListener actionRateListener = map.get(LJFF(pageName, "buy_now"));
        if ((actionRateListener instanceof C0D0J) && (c0d0j = (C0D0J) actionRateListener) != null) {
            return c0d0j;
        }
        C0D0J c0d0j2 = new C0D0J(pageName, new ALambdaS105S1000000_7(pageName, 35));
        LIZ.getClass();
        map.put(LJFF(pageName, "buy_now"), c0d0j2);
        return c0d0j2;
    }

    public static boolean LJIILL(String eventType) {
        int iIntValue;
        Map<String, Integer> sampleConfigMap;
        Integer num;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        if (LIZLLL == null) {
            LIZLLL = LJI();
        }
        PdpMonitorSetting pdpMonitorSetting = LIZLLL;
        if (pdpMonitorSetting != null && (sampleConfigMap = pdpMonitorSetting.getSampleConfigMap()) != null && (num = sampleConfigMap.get(eventType)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 100;
        }
        if (Random.Default.nextFloat() < iIntValue / 100.0f) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0014  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LJ(java.lang.String r9) {
        /*
            java.lang.String r6 = "1"
            java.lang.String r5 = "com3wgz"
            java.lang.String r4 = "c.b.a.e.co.mon.ecp"
            java.lang.String r1 = "UTF-8"
            r8 = 0
            r7 = 0
            if (r9 == 0) goto L14
            int r0 = r9.length()     // Catch: java.lang.Throwable -> L5c
            if (r0 == 0) goto L14
            r0 = 0
            goto L15
        L14:
            r0 = 1
        L15:
            if (r0 == 0) goto L18
            return r8
        L18:
            java.io.ByteArrayOutputStream r3 = new java.io.ByteArrayOutputStream     // Catch: java.lang.Throwable -> L5c
            r3.<init>()     // Catch: java.lang.Throwable -> L5c
            java.util.zip.GZIPOutputStream r2 = new java.util.zip.GZIPOutputStream     // Catch: java.io.IOException -> L3a java.lang.Throwable -> L54
            r2.<init>(r3)     // Catch: java.io.IOException -> L3a java.lang.Throwable -> L54
            java.nio.charset.Charset r1 = java.nio.charset.Charset.forName(r1)     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L52
            java.lang.String r0 = "forName(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L52
            byte[] r1 = r9.getBytes(r1)     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L52
            java.lang.String r0 = "getBytes(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L52
            r2.write(r1)     // Catch: java.io.IOException -> L38 java.lang.Throwable -> L52
            goto L46
        L38:
            r1 = move-exception
            goto L3c
        L3a:
            r1 = move-exception
            r2 = r8
        L3c:
            java.lang.String r0 = "java/io/IOException"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)     // Catch: java.lang.Throwable -> L52
            r1.getMessage()     // Catch: java.lang.Throwable -> L52
            if (r2 == 0) goto L49
        L46:
            r2.close()     // Catch: java.lang.Throwable -> L5c
        L49:
            byte[] r0 = r3.toByteArray()     // Catch: java.lang.Throwable -> L5c
            java.lang.String r0 = android.util.Base64.encodeToString(r0, r7)     // Catch: java.lang.Throwable -> L5c
            return r0
        L52:
            r0 = move-exception
            goto L56
        L54:
            r0 = move-exception
            r2 = r8
        L56:
            if (r2 == 0) goto L5b
            r2.close()     // Catch: java.lang.Throwable -> L5c
        L5b:
            throw r0     // Catch: java.lang.Throwable -> L5c
        L5c:
            r1 = move-exception
            java.lang.String r0 = "java/lang/Throwable"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r4, r5, r0, r6)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r1)
            kotlin.Result.m1866constructorimpl(r0)
            java.lang.Throwable r0 = kotlin.Result.m1869exceptionOrNullimpl(r0)
            if (r0 == 0) goto L72
            com.bytedance.android.ec.core.monitor.ECExceptionMonitor.ensureNotReachHere(r0)
        L72:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.ec.core.monitor.ECProcessMonitor.LJ(java.lang.String):java.lang.String");
    }

    public static String LJFF(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append('_');
        sb.append(str2);
        return StringBuilderCache.release(sb);
    }

    public static C335990Cza LIZIZ(String pageName, String actionName) {
        C335990Cza c335990Cza;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        HashMap<String, ActionRateListener> map = LIZJ;
        ActionRateListener actionRateListener = map.get(LJFF(pageName, actionName));
        if ((actionRateListener instanceof C335990Cza) && (c335990Cza = (C335990Cza) actionRateListener) != null) {
            return c335990Cza;
        }
        C335990Cza c335990Cza2 = new C335990Cza(pageName, actionName, new ALambdaS37S2000000_7(pageName, actionName, 1));
        LIZ.getClass();
        map.put(LJFF(pageName, actionName), c335990Cza2);
        return c335990Cza2;
    }

    public static String LJIILLIIL(String pageName, String suffix) {
        String str;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(suffix, "suffix");
        if (Intrinsics.areEqual(pageName, "ec_product_detail")) {
            str = "Detail";
        } else if (Intrinsics.areEqual(pageName, "ec_sku")) {
            str = "Sku";
        } else {
            str = "Trade";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(suffix);
        return StringBuilderCache.release(sb);
    }

    public static void LJIIZILJ(long j, String str) {
        float fFloatValue;
        Float uploadSample;
        if (str != null) {
            Set<String> set = LIZIZ;
            if (set.contains(str)) {
                if (LIZLLL == null) {
                    LIZLLL = LJI();
                }
                PdpMonitorSetting pdpMonitorSetting = LIZLLL;
                if (pdpMonitorSetting != null && (uploadSample = pdpMonitorSetting.getUploadSample()) != null) {
                    fFloatValue = uploadSample.floatValue();
                } else {
                    fFloatValue = 0.0f;
                }
                PdpMonitorSetting pdpMonitorSetting2 = LIZLLL;
                if (pdpMonitorSetting2 != null && pdpMonitorSetting2.getUploadSwitch() && Random.Default.nextFloat() < fFloatValue / 100.0f) {
                    ECEventService.INSTANCE.uploadExceptionInfo(j - 5000, System.currentTimeMillis(), "ECFullTradeMonitor");
                }
                set.remove(str);
            }
        }
    }

    public static void LJIIIIZZ(String pageName, String actionName, long j, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3;
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        boolean zLJIILL = LJIILL("duration");
        if (jSONObject != null) {
            jSONObject3 = C280700Asb.LIZ(jSONObject);
        } else {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("event_type", "duration");
        jSONObject3.put("page_name", pageName);
        jSONObject3.put("action_name", actionName);
        JSONObject jSONObject4 = new JSONObject();
        jSONObject4.put("duration", j);
        LJII(zLJIILL, 0, "ec_full_trade_process_monitor", jSONObject3, jSONObject4, jSONObject2, LJIILLIIL(pageName, ""));
    }

    public static void LJII(boolean z, int i, String serviceName, JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3, String tag) {
        IECMonitorService iECMonitorService;
        Intrinsics.checkNotNullParameter(serviceName, "serviceName");
        Intrinsics.checkNotNullParameter(tag, "tag");
        if (z && (iECMonitorService = (IECMonitorService) ECSdk.INSTANCE.getService(IECMonitorService.class)) != null) {
            jSONObject.put("data_type", "commerce_data");
            iECMonitorService.monitorEvent(serviceName, jSONObject, jSONObject2, jSONObject3);
        }
        if (LIZ()) {
            JSONObject jSONObject4 = new JSONObject();
            StringExtensionsKt.LIZIZ(jSONObject4, jSONObject);
            String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject4);
            Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
            ECLogService.ECLogger eCLoggerTag = ECLogService.INSTANCE.tag(tag);
            if (i != 0) {
                if (i == 1) {
                    ILogger.DefaultImpls.e$default(eCLoggerTag, strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, null, 2, null);
                    return;
                }
                return;
            }
            eCLoggerTag.i(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        }
    }

    public static void LJIIJJI(ActionRateListener listener, String pageName, String actionName, Integer num, String message, JSONObject jSONObject, JSONObject jSONObject2) throws JSONException {
        JSONObject jSONObject3;
        JSONObject jSONObject4;
        Intrinsics.checkNotNullParameter(listener, "listener");
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(message, "message");
        boolean z = listener.LIZLLL;
        if (jSONObject != null) {
            jSONObject3 = C280700Asb.LIZ(jSONObject);
        } else {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("event_type", "rate");
        jSONObject3.put("page_name", pageName);
        jSONObject3.put("action_name", actionName);
        if (num != null) {
            jSONObject3.put("action_code", num.intValue());
        }
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(message);
        if (strTakeIfNotEmpty != null) {
            jSONObject3.put("message", strTakeIfNotEmpty);
        }
        jSONObject3.put("rate_type", "failed");
        LJII(z, 1, "ec_full_trade_process_monitor", jSONObject3, null, jSONObject2, LJIILLIIL(pageName, ""));
        if (jSONObject != null) {
            jSONObject4 = C280700Asb.LIZ(jSONObject);
        } else {
            jSONObject4 = new JSONObject();
        }
        jSONObject4.put("event_type", "rate");
        jSONObject4.put("page_name", pageName);
        jSONObject4.put("action_name", actionName);
        if (num != null) {
            jSONObject4.put("action_code", num.intValue());
        }
        String strTakeIfNotEmpty2 = StringUtilsKt.takeIfNotEmpty(message);
        if (strTakeIfNotEmpty2 != null) {
            jSONObject4.put("message", strTakeIfNotEmpty2);
        }
        jSONObject4.put("rate_type", "failed");
        LJII(true, 1, "ec_full_trade_error", jSONObject4, null, jSONObject2, LJIILLIIL(pageName, ""));
    }

    public static void LJIIJ(ECProcessMonitor eCProcessMonitor, String pageName, String actionName, String str, JSONObject jSONObject, JSONObject jSONObject2, String logTag, String str2, int i) {
        JSONObject jSONObject3;
        String strOptString;
        JSONObject jSONObject4 = jSONObject2;
        String str3 = null;
        if ((i & 8) != 0) {
            str = null;
        }
        if ((i & 16) != 0) {
            jSONObject = null;
        }
        if ((i & 32) != 0) {
            jSONObject4 = null;
        }
        if ((i & 64) != 0) {
            logTag = "";
        }
        if ((i & 128) == 0) {
            str3 = str2;
        }
        eCProcessMonitor.getClass();
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(logTag, "logTag");
        if (str3 != null) {
            LIZIZ.add(str3);
        }
        if (jSONObject != null) {
            jSONObject3 = C280700Asb.LIZ(jSONObject);
        } else {
            jSONObject3 = new JSONObject();
        }
        jSONObject3.put("event_type", "error");
        jSONObject3.put("page_name", pageName);
        jSONObject3.put("action_name", actionName);
        String strTakeIfNotEmpty = StringUtilsKt.takeIfNotEmpty(jSONObject3.optString("code"));
        if (strTakeIfNotEmpty != null && ((strOptString = jSONObject3.optString("action_code")) == null || strOptString.length() == 0)) {
            KtSafeMethodExtensionKt.safePut(jSONObject3, "action_code", strTakeIfNotEmpty);
        }
        if (str != null) {
            KtSafeMethodExtensionKt.safePut(jSONObject3, "message", str);
        }
        LJII(true, 1, "ec_full_trade_error", jSONObject3, null, jSONObject4, LJIILLIIL(pageName, logTag));
    }
}
