package com.bytedance.android.bcm.impl.monitor;

import X.RunnableC2302821EyD;
import com.GlobalProxyLancet;
import com.bytedance.android.bcm.api.model.BcmParams;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.btm.impl.page.BtmPageFinder;
import com.bytedance.android.btm.impl.page.BtmPageRecorder;
import com.bytedance.android.btm.impl.page.model.PageInfo;
import com.bytedance.android.btm.impl.setting.BtmSetting;
import com.bytedance.android.btm.impl.thread.ThreadUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS397S0000000_39;
import org.json.JSONObject;

/* loaded from: classes47.dex */
public final class BcmApiCallMonitor {
    public static final ConcurrentHashMap<String, Integer> LIZ = new ConcurrentHashMap<>();

    public static void LIZ(BcmParams bcmParams, PageFinder pageFinder, String str, String str2) {
        LIZIZ(str, pageFinder, CollectionsKt__CollectionsJVMKt.listOf(str2), bcmParams);
    }

    public static void LIZIZ(String str, PageFinder pageFinder, List list, BcmParams bcmParams) {
        String pageBtm;
        JSONObject jSONObject;
        if (BtmSetting.LIZLLL.LIZIZ().LIZJ().LJIIJ() == 1) {
            String str2 = BtmPageFinder.LIZ;
            Object objLIZ = BtmPageFinder.LIZ(pageFinder);
            String str3 = BtmPageRecorder.LIZ;
            PageInfo pageInfoLJII = BtmPageRecorder.LJII(objLIZ);
            String name = null;
            if (pageInfoLJII != null) {
                pageBtm = pageInfoLJII.getPageBtm();
            } else {
                pageBtm = null;
            }
            JSONObject jSONObject2 = new JSONObject();
            try {
                jSONObject2.put("api", str);
                jSONObject2.put("biz", CollectionsKt___CollectionsKt.joinToString$default(list, null, null, null, 0, null, AFLambdaS397S0000000_39.get$arr$(0), 31, null));
                if (bcmParams != null && (jSONObject = bcmParams.toJSONObject()) != null) {
                    jSONObject2.put("params", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
                }
                jSONObject2.put("page_btm", pageBtm);
                if (objLIZ != null) {
                    name = objLIZ.getClass().getName();
                }
                jSONObject2.put("host", name);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.bc.im.mon.BcmApiCallMonitor", "r", "java/lang/Throwable", ProfileManager.VERSION);
            }
            if (pageBtm == null) {
                pageBtm = "";
            }
            ConcurrentHashMap<String, Integer> concurrentHashMap = LIZ;
            Integer num = concurrentHashMap.get(pageBtm);
            if (num == null) {
                num = 0;
            }
            concurrentHashMap.put(pageBtm, Integer.valueOf(num.intValue() + 1));
            ThreadUtils.LIZ().postDelayed(new RunnableC2302821EyD(jSONObject2), PageSessionHandleDelay.DEFAULT);
        }
    }
}
