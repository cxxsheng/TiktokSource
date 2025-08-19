package X;

import Y.ACallableS406S0100000_19;
import bolts.Task;
import com.bytedance.ies.hunter.data.HunterDynamicData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.hotspot.ab.HotSpotChannelOptReverse;
import com.ss.android.ugc.aweme.hotspot.ab.skylight.HotSpotSkylightCacheOpt;
import com.ss.android.ugc.aweme.hotspot.xtab.common.HotSpotChannelLaunchState;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.component.SkyLightPreloadComponent;
import com.ss.android.ugc.aweme.hotspot.xtab.skylight.optimize.SkyLightCacheManager;
import com.ss.android.ugc.aweme.hotspot.xtab.view.HotSpotXTabSkyLightView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.1B1b, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2202281B1b implements InterfaceC2202081B0h {
    public final /* synthetic */ SkyLightPreloadComponent LIZ;

    public C2202281B1b(SkyLightPreloadComponent skyLightPreloadComponent) {
        this.LIZ = skyLightPreloadComponent;
    }

    @Override // X.InterfaceC2202081B0h
    public final void onError(Throwable error) {
        Intrinsics.checkNotNullParameter(error, "error");
        this.LIZ.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("SkyLightPreloadError: ");
        sb.append(error.getMessage());
        CrashlyticsWrapper.log(StringBuilderCache.release(sb));
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", Boolean.FALSE);
        eventMapBuilderNewBuilder.appendParam("error_msg", error.getMessage());
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_skylight_prefetch_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.monitor.HotSpotSkyLightPrefetchMonitor", "com.ss.android.ugc.aweme.hotspot.xtab.monitor.HotSpotSkyLightPrefetchMonitor", "onSkyLightPrefetchResult", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", "0");
    }

    @Override // X.InterfaceC2202081B0h
    public final void LIZ(long j, long j2, List data) {
        Intrinsics.checkNotNullParameter(data, "data");
        C2202291B1c.LIZJ(HotSpotChannelLaunchState.SKY_LIGHT_PREFETCH);
        HotSpotXTabSkyLightView hotSpotXTabSkyLightView = (HotSpotXTabSkyLightView) this.LIZ.LIZIZ.getValue();
        if (hotSpotXTabSkyLightView != null) {
            HunterDynamicData hunterDynamicData = new HunterDynamicData(null, null, null, null, null, null, null, null, 1023);
            SkyLightPreloadComponent skyLightPreloadComponent = this.LIZ;
            skyLightPreloadComponent.getClass();
            JSONObject jSONObject = new JSONObject();
            JSONObject jSONObject2 = new JSONObject();
            ArrayList arrayList = new ArrayList();
            for (Object obj : data) {
                C320300CaH c320300CaH = (C320300CaH) obj;
                if (c320300CaH.LIZ != null && c320300CaH.LIZIZ != null) {
                    arrayList.add(obj);
                }
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                C320300CaH c320300CaH2 = (C320300CaH) it.next();
                String str = c320300CaH2.LIZ;
                String str2 = "";
                if (str == null) {
                    str = "";
                }
                String str3 = c320300CaH2.LIZIZ;
                if (str3 != null) {
                    str2 = str3;
                }
                jSONObject2.put(str, new JSONObject(str2));
            }
            jSONObject.put("prefetchData", jSONObject2);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("enterHotTabTime", j);
            jSONObject3.put("requestTime", j);
            jSONObject3.put("responseTime", j2);
            jSONObject.put("performance", jSONObject3);
            Lazy lazy = HotSpotSkylightCacheOpt.LIZ;
            if (!HotSpotChannelOptReverse.LIZ() && ((Number) HotSpotSkylightCacheOpt.LIZ.getValue()).intValue() == 1) {
                SkyLightCacheManager.LIZ.getClass();
                Task.callInBackground(new ACallableS406S0100000_19(jSONObject, 56));
            }
            hunterDynamicData.LIZIZ = jSONObject;
            skyLightPreloadComponent.LIZLLL = hunterDynamicData;
            hotSpotXTabSkyLightView.LIZIZ(hunterDynamicData);
        }
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("result", Boolean.TRUE);
        eventMapBuilderNewBuilder.appendParam("frame_time", C2202441B1r.LIZIZ - C2202441B1r.LIZ);
        eventMapBuilderNewBuilder.appendParam("prefetch_time", j2 - j);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("hotspot_skylight_prefetch_result", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.hotspot.xtab.monitor.HotSpotSkyLightPrefetchMonitor", "com.ss.android.ugc.aweme.hotspot.xtab.monitor.HotSpotSkyLightPrefetchMonitor", "onSkyLightPrefetchResult", "(Lcom/ss/android/ugc/aweme/app/event/EventMapBuilder;)V", "0");
    }
}
