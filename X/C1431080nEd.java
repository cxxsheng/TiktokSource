package X;

import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.monitor.common.timing.PerformanceTiming;
import com.bytedance.android.annie.ng.AnnieBizConfig;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.schedulers.Schedulers;
import java.lang.ref.WeakReference;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nEd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431080nEd {
    public static final ConcurrentHashMap<String, PerformanceTiming> LIZ = new ConcurrentHashMap<>();

    public static PerformanceTiming LIZ(String str) {
        PerformanceTiming performanceTiming;
        try {
            performanceTiming = LIZ.get(str);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.com.tim1.per19", "corg", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        if (performanceTiming != null) {
            return performanceTiming;
        }
        Result.m1866constructorimpl(Unit.INSTANCE);
        PerformanceTiming performanceTiming2 = new PerformanceTiming();
        LIZ.put(str, performanceTiming2);
        return performanceTiming2;
    }

    public static void LIZIZ(String uuid, String stageName) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(stageName, "stageName");
        LIZ(uuid).put(stageName, Long.valueOf(System.currentTimeMillis()));
    }

    public static void LIZJ(String uuid, final String bizKey) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        try {
            final PerformanceTiming performanceTiming = LIZ.get(uuid);
            if (performanceTiming == null) {
                return;
            }
            Schedulers.computation().scheduleDirect(new Runnable() { // from class: X.0nEc
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    View view;
                    char c;
                    C1429820nCb c1429820nCb;
                    String str;
                    C1429820nCb c1429820nCb2;
                    String str2;
                    PerformanceTiming performanceTiming2 = performanceTiming;
                    String str3 = bizKey;
                    try {
                        performanceTiming2.preParseData();
                        WeakReference<View> viewRef = performanceTiming2.getViewRef();
                        if (viewRef != null) {
                            view = viewRef.get();
                        } else {
                            view = null;
                        }
                        JSONObject jSONObjectWrapCategory = performanceTiming2.wrapCategory();
                        if (!JSONObjectProtectorUtils.getString(jSONObjectWrapCategory, "template_res_type").equals("unknown")) {
                            JSONObject jSONObjectWrapMetrics = performanceTiming2.wrapMetrics();
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("timing category: ");
                            sb.append(jSONObjectWrapCategory);
                            sb.append(", metric: ");
                            sb.append(jSONObjectWrapMetrics);
                            C1484260ocP.LIZLLL("PerformanceTimingHelper", StringBuilderCache.release(sb), false);
                            String str4 = "88888";
                            if (view != null) {
                                C1483410ob2 c1483410ob2 = C1483410ob2.LIZ;
                                String pageUrl = performanceTiming2.getPageUrl();
                                JSONObject jSONObject = new JSONObject();
                                AnnieBizConfig annieBizConfig = C1482800oa3.LIZJ.get(str3);
                                if (annieBizConfig != null && (c1429820nCb2 = annieBizConfig.LIZIZ) != null && (str2 = c1429820nCb2.LIZ) != null) {
                                    str4 = str2;
                                }
                                jSONObject.put("virtual_aid", str4);
                                c = 0;
                                c1483410ob2.LIZ(view, "annie_performance_timing_v1", pageUrl, jSONObjectWrapCategory, jSONObjectWrapMetrics, jSONObject, 1);
                            } else {
                                c = 0;
                                C1483410ob2 c1483410ob22 = C1483410ob2.LIZ;
                                String pageUrl2 = performanceTiming2.getPageUrl();
                                JSONObject jSONObject2 = new JSONObject();
                                AnnieBizConfig annieBizConfig2 = C1482800oa3.LIZJ.get(str3);
                                if (annieBizConfig2 != null && (c1429820nCb = annieBizConfig2.LIZIZ) != null && (str = c1429820nCb.LIZ) != null) {
                                    str4 = str;
                                }
                                jSONObject2.put("virtual_aid", str4);
                                c1483410ob22.LIZIZ(view, "annie_performance_timing_v1", pageUrl2, jSONObjectWrapCategory, jSONObjectWrapMetrics, null, jSONObject2, 1, null);
                            }
                            String pageUrl3 = performanceTiming2.getPageUrl();
                            String str5 = "";
                            if (pageUrl3 == null) {
                                pageUrl3 = "";
                            }
                            try {
                                String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(new JSONObject(performanceTiming2.getPerfTimingMap()));
                                Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "JSONObject(timing?.getPerfTimingMap()).toString()");
                                str5 = strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
                            } catch (Exception e) {
                                CatcherTrace.reportThrowable(e, "c.b.a.ann.mon.com.tim1.PerformanceTimingHelper$reportAsync$1", "ru", "java/lang/Exception", ProfileManager.VERSION);
                            }
                            InterfaceC937980aPJ interfaceC937980aPJ = (InterfaceC937980aPJ) Annie.LJIIIZ(InterfaceC937980aPJ.class, str3);
                            Pair[] pairArr = new Pair[4];
                            pairArr[c] = TuplesKt.to("url", pageUrl3);
                            pairArr[1] = TuplesKt.to("container_info", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapCategory));
                            pairArr[2] = TuplesKt.to("container_metric", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObjectWrapMetrics));
                            pairArr[3] = TuplesKt.to("container_timing", str5);
                            interfaceC937980aPJ.logV3("livesdk_live_container_timing", MapsKt__MapsKt.mapOf(pairArr));
                        }
                        Result.m1866constructorimpl(Unit.INSTANCE);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.com.tim1.PerformanceTimingHelper$reportAsync$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                        Result.m1866constructorimpl(ResultKt.createFailure(th));
                    }
                }
            });
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.com.tim1.per19", "r", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
