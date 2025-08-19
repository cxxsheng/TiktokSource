package com.bytedance.android.ecom.arch.slice.render.event;

import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.debug.SlcDebug;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.AFLambdaS335S0000000_37;
import org.json.JSONObject;

/* loaded from: classes32.dex */
public final class SlcEventHelper {
    public static final SlcEventHelper INSTANCE = new SlcEventHelper();

    public final JSONObject buildCommonCategory(SlcTemplateContext slcTemplateContext) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("biz", slcTemplateContext.getRenderContext().getBiz());
        jSONObject.put("template_name", slcTemplateContext.getTemplateName());
        jSONObject.put("template_url", slcTemplateContext.getTemplateUrl());
        jSONObject.put("EVENT_PAGE_TECHNOLOGY", "Android");
        jSONObject.put("slice_version", "2.24");
        jSONObject.put("load_from", slcTemplateContext.getTemplateFrom());
        return jSONObject;
    }

    public final JSONObject buildCommonExtraLog(SlcTemplateContext slcTemplateContext) {
        try {
            JSONObject jSONObject = new JSONObject();
            Map<String, Object> customEventParams = slcTemplateContext.getRenderContext().getCustomEventParams();
            if (customEventParams != null) {
                jSONObject.put("custom_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(customEventParams)));
            }
            Map<String, Object> dataCtx = slcTemplateContext.getDataCtx();
            if (dataCtx != null) {
                jSONObject.put("data_context", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(dataCtx)));
                return jSONObject;
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ev.SlcEventHelper", "buildCommonExtraLog", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.assertNotPossible(th, AFLambdaS335S0000000_37.get$arr$(50));
            return new JSONObject();
        }
    }

    public static void LIZ(SlcTemplateContext slcTemplateContext, Map map, Long l, Boolean bool) {
        Map map2;
        String str = ProfileManager.VERSION;
        try {
            Map<String, Object> customEventParams = slcTemplateContext.getRenderContext().getCustomEventParams();
            if (customEventParams != null && (map2 = MapsKt__MapsKt.toMap(customEventParams)) != null) {
                map.put("custom_params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(map2)));
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.eco.arc.sl.ren.ev.SlcEventHelper", "addCommonParam", "java/lang/Throwable", ProfileManager.VERSION);
            SlcDebug.assertNotPossible(th, AFLambdaS335S0000000_37.get$arr$(49));
        }
        map.put("biz", slcTemplateContext.getRenderContext().getBiz());
        map.put("template_name", slcTemplateContext.getTemplateName());
        map.put("template_ver", slcTemplateContext.getTemplateVersion());
        map.put("template_url", slcTemplateContext.getTemplateUrl());
        map.put("template_from", slcTemplateContext.getTemplateFrom());
        map.put("template_gecko_ver", slcTemplateContext.getGeckoVersion());
        String logId = slcTemplateContext.getRenderContext().getLogId();
        if (logId != null) {
            map.put("log_id", logId);
        }
        if (l != null) {
            l.longValue();
            map.put("total_time", l);
        }
        if (bool != null) {
            if (!bool.booleanValue()) {
                str = "0";
            }
            map.put("success", str);
        }
        map.put("platform", "android");
        map.put("EVENT_PAGE_TECHNOLOGY", "Android");
        map.put("slice_version", "2.24");
    }
}
