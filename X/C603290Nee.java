package X;

import android.view.View;
import com.bytedance.android.ec.core.hybrid.ECHybridMonitorHelper;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.host.api.hybrid.IECLiveHybridComponent;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFirstFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitFramePref;
import com.bytedance.android.shopping.store.tabkit.monitor.TabkitSwitchTabPref;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewClient;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.async.stack.delegate.TransmitTimerTask;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Nee, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C603290Nee {
    public static final Map<Long, TabkitFirstFramePref> LJ = new LinkedHashMap();
    public final C603250Nea LIZ;
    public final TabkitFirstFramePref LIZIZ;
    public final ConcurrentHashMap<Integer, TabkitSwitchTabPref> LIZJ;
    public boolean LIZLLL;

    public final TabkitSwitchTabPref LIZJ(int i) {
        TabkitSwitchTabPref tabkitSwitchTabPrefPutIfAbsent;
        ConcurrentHashMap<Integer, TabkitSwitchTabPref> concurrentHashMap = this.LIZJ;
        Integer numValueOf = Integer.valueOf(i);
        TabkitSwitchTabPref tabkitSwitchTabPref = concurrentHashMap.get(numValueOf);
        if (tabkitSwitchTabPref == null && (tabkitSwitchTabPrefPutIfAbsent = concurrentHashMap.putIfAbsent(numValueOf, (tabkitSwitchTabPref = new TabkitSwitchTabPref()))) != null) {
            tabkitSwitchTabPref = tabkitSwitchTabPrefPutIfAbsent;
        }
        return tabkitSwitchTabPref;
    }

    public final void LIZIZ(IECLiveHybridComponent compent) {
        Integer numLJIILIIL;
        C603390Neo c603390Neo;
        Intrinsics.checkNotNullParameter(compent, "compent");
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("biz_tag", this.LIZ.hl1().getBizTag());
        C598070NRa value = this.LIZ.k.getValue();
        if (value != null && (c603390Neo = value.LIZ) != null) {
            numLJIILIIL = c603390Neo.LJIILIIL();
        } else {
            numLJIILIIL = null;
        }
        pairArr[1] = TuplesKt.to("tab_id", String.valueOf(C337620D5h.LJI(numLJIILIIL)));
        Map<String, String> values = MapsKt__MapsKt.mapOf(pairArr);
        Intrinsics.checkNotNullParameter(values, "values");
        ECHybridMonitorHelper.INSTANCE.addContextToMonitor(compent, values);
    }

    public C603290Nee(C603250Nea viewModel, TabkitFirstFramePref firstFrame) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(firstFrame, "firstFrame");
        this.LIZ = viewModel;
        this.LIZIZ = firstFrame;
        this.LIZJ = new ConcurrentHashMap<>();
    }

    public final void LJI(final int i, final boolean z) {
        TabkitFramePref tabkitFramePrefLIZJ;
        if (z) {
            tabkitFramePrefLIZJ = this.LIZIZ;
        } else {
            tabkitFramePrefLIZJ = LIZJ(i);
        }
        try {
            tabkitFramePrefLIZJ.getTimer().schedule(new TransmitTimerTask() { // from class: X.0NSS
                public CallbackRunnable _d_p;

                @Override // java.util.TimerTask, java.lang.Runnable
                public final void run() {
                    try {
                        StackCarrier.replay(this);
                        if (z) {
                            this.LJ(4, null, null);
                        } else {
                            this.LJFF(i, 4, null, null);
                        }
                    } finally {
                        StackCarrier.restore(this);
                    }
                }
            }, 5000L);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.mon.tab54", "sttioumo", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("tabkit timer already cancel biz_tag:");
            sb.append(this.LIZ.hl1().getBizTag());
            sb.append(" tab_id:");
            sb.append(i);
            sb.append(" is_landing_tab:");
            sb.append(z);
            ECExceptionMonitor.ensureNotReachHere(StringBuilderCache.release(sb));
        }
    }

    public final void LIZ(IECLiveHybridComponent compent, final Integer num, final boolean z) {
        Intrinsics.checkNotNullParameter(compent, "compent");
        if (num != null) {
            num.intValue();
            LynxViewClient lynxViewClient = new LynxViewClient() { // from class: X.0Nef
                @Override // com.lynx.tasm.LynxViewClient
                public final void onLoadSuccess() {
                    super.onLoadSuccess();
                    if (z) {
                        this.LIZIZ.getTimer().cancel();
                    } else {
                        this.LIZJ(num.intValue()).getTimer().cancel();
                    }
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onTimingSetup(Map<String, Object> map) {
                    super.onTimingSetup(map);
                }

                @Override // com.lynx.tasm.LynxViewClient
                public final void onTimingUpdate(Map<String, Object> map, Map<String, Long> map2, String str) {
                    if (map2 != null && !map2.isEmpty() && map != null && !map.isEmpty()) {
                        Long l = map2.get("draw_end");
                        if (z) {
                            this.LIZIZ.recordTime("t_page_show", l);
                            this.LJ(1, map, map2);
                        } else {
                            this.LIZJ(num.intValue()).recordTime("t_page_show", l);
                            this.LJFF(num.intValue(), 1, map, map2);
                        }
                    }
                }
            };
            ECHybridMonitorHelper.INSTANCE.getClass();
            View implView = compent.getImplView();
            if (implView instanceof LynxView) {
                ((LynxView) implView).addLynxViewClient(lynxViewClient);
            }
        }
    }

    public final void LJ(int i, Map<String, Object> map, Map<String, Long> map2) {
        C603390Neo c603390Neo;
        if (this.LIZLLL) {
            return;
        }
        TabkitFirstFramePref tabkitFirstFramePref = this.LIZIZ;
        tabkitFirstFramePref.getTimer().cancel();
        if (!tabkitFirstFramePref.containsKey((Object) "t_tab_click_time")) {
            tabkitFirstFramePref.put("t_tab_click_time", 0L);
        }
        C598070NRa value = this.LIZ.k.getValue();
        if (value != null) {
            c603390Neo = value.LIZ;
        } else {
            c603390Neo = null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, Long> entry : tabkitFirstFramePref.entrySet()) {
            linkedHashMap.put(entry.getKey(), Long.valueOf(entry.getValue().longValue()));
        }
        LIZLLL(linkedHashMap, c603390Neo, i, map, map2);
        ECEventService.INSTANCE.logV3("ec_perf_duration_tabkit", new JSONObject(linkedHashMap));
        this.LIZLLL = true;
    }

    public final void LJFF(int i, int i2, Map<String, Object> map, Map<String, Long> map2) {
        C603390Neo c603390Neo;
        C598070NRa value = this.LIZ.k.getValue();
        if (value != null && (c603390Neo = value.LIZ) != null) {
            TabkitSwitchTabPref tabkitSwitchTabPrefLIZJ = LIZJ(i);
            if (tabkitSwitchTabPrefLIZJ.getReported()) {
                return;
            }
            tabkitSwitchTabPrefLIZJ.getTimer().cancel();
            tabkitSwitchTabPrefLIZJ.setReported(true);
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry<String, Long> entry : tabkitSwitchTabPrefLIZJ.entrySet()) {
                linkedHashMap.put(entry.getKey(), Long.valueOf(entry.getValue().longValue()));
            }
            LIZLLL(linkedHashMap, c603390Neo, i2, map, map2);
            ECEventService.INSTANCE.logV3("ec_perf_duration_tabkit_switchtab", new JSONObject(linkedHashMap));
        }
    }

    public final void LIZLLL(Map<Object, Object> map, C603390Neo c603390Neo, int i, Map<String, Object> map2, Map<String, Long> map3) {
        Integer numLIZJ;
        Integer numLIZLLL;
        Integer numLJIILIIL;
        String str;
        C603310Neg c603310NegLJFF;
        C603310Neg c603310NegLJFF2;
        if (map2 != null) {
            for (Map.Entry<String, Object> entry : map2.entrySet()) {
                if (!Intrinsics.areEqual(entry.getKey(), "update_timings")) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("lynx_timing_");
                    sb.append(entry.getKey());
                    map.put(StringBuilderCache.release(sb), entry.getValue());
                }
            }
        }
        if (map3 != null) {
            map.put("t_update_timing", map3);
        }
        for (Map.Entry<String, String> entry2 : this.LIZ.hl1().getParamsMap().entrySet()) {
            map.put(entry2.getKey(), String.valueOf(entry2.getValue()));
        }
        map.put("EVENT_ORIGIN_FEATURE", "TEMAI");
        map.put("biz_tag", this.LIZ.hl1().getBizTag());
        String previousPage = this.LIZ.hl1().getPreviousPage();
        String str2 = "";
        if (previousPage == null) {
            previousPage = "";
        }
        map.put("entrance_location", previousPage);
        map.put("page_modal", Integer.valueOf(C337620D5h.LJI(this.LIZ.hl1().getPageModal())));
        Integer numLJIILIIL2 = null;
        if (c603390Neo != null && (c603310NegLJFF2 = c603390Neo.LJFF()) != null) {
            numLIZJ = c603310NegLJFF2.LIZJ();
        } else {
            numLIZJ = null;
        }
        map.put("container_type", Integer.valueOf(C337620D5h.LJFF(-1, numLIZJ)));
        if (c603390Neo != null && (c603310NegLJFF = c603390Neo.LJFF()) != null) {
            numLIZLLL = c603310NegLJFF.LIZLLL();
        } else {
            numLIZLLL = null;
        }
        map.put("hybrid_container_type", Integer.valueOf(C337620D5h.LJFF(0, numLIZLLL)));
        map.put("tab_load_status", Integer.valueOf(i));
        if (c603390Neo != null) {
            numLJIILIIL = c603390Neo.LJIILIIL();
        } else {
            numLJIILIIL = null;
        }
        map.put("tab_id", Integer.valueOf(C337620D5h.LJFF(-1, numLJIILIIL)));
        String bizCustomCategory = this.LIZ.hl1().getBizCustomCategory();
        if (bizCustomCategory != null) {
            str2 = bizCustomCategory;
        }
        map.put("biz_custom_category", str2);
        map.put("biz_mode", Integer.valueOf(C337620D5h.LJI(Integer.valueOf(this.LIZ.hl1().getBizMode()))));
        map.put("enable_pre_create_annie", Boolean.valueOf(this.LIZ.cl1().LIZIZ("enable_anniex_async_create")));
        C603250Nea c603250Nea = this.LIZ;
        if (c603390Neo != null) {
            numLJIILIIL2 = c603390Neo.LJIILIIL();
        }
        C603900Nfd c603900NfdLl1 = c603250Nea.ll1(numLJIILIIL2);
        if (c603900NfdLl1 != null && c603900NfdLl1.LJFF) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        map.put("anniex_force", str);
    }
}
