package com.bytedance.android.ec.core.event;

import X.C0CPU;
import X.C330200CqF;
import X.C330210CqG;
import X.InterfaceC322330CdY;
import X.InterfaceC330220CqH;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.event.eventdumper.ECEventDumper;
import com.bytedance.android.ec.core.event.eventdumper.IDumpedEvent;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventKey;
import com.bytedance.android.ec.core.event.eventdumper.model.DumpedEventParam;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.android.ec.core.utils.UserUtils;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.Single;
import io.reactivex.schedulers.Schedulers;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.function.BiConsumer;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS944S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public abstract class BaseMetricsEvent implements InterfaceC322330CdY, IDumpedEvent {
    public static final C0CPU Companion = new Object() { // from class: X.0CPU
    };
    public final String checkContextProvider;
    public final String checkScene;
    public final String checkScriptPath;
    public final String event;
    public final HashMap<String, String> extraParams;
    public final HashMap<String, String> params;

    public abstract void buildParams();

    @Override // com.bytedance.android.ec.core.event.eventdumper.IDumpedEvent
    public int getEventClassVersion() {
        return 1;
    }

    public String getCheckContextProvider() {
        return this.checkContextProvider;
    }

    public String getCheckScene() {
        return this.checkScene;
    }

    public String getCheckScriptPath() {
        return this.checkScriptPath;
    }

    public String getEventName() {
        return this.event;
    }

    public final HashMap<String, String> getExtraParams() {
        return this.extraParams;
    }

    public final HashMap<String, String> getParams() {
        return this.params;
    }

    public final void buildLogParams() {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("data_type", "commerce_data", c330210CqG);
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        buildParams();
        this.params.putAll(this.extraParams);
    }

    @Override // com.bytedance.android.ec.core.event.eventdumper.IDumpedEvent
    public Map<DumpedEventKey, DumpedEventParam> getDumpedDumpedEventParams() {
        HashMap map = new HashMap();
        Map<String, String> mapM260getParams = m260getParams();
        final ALambdaS944S0100000_7 aLambdaS944S0100000_7 = new ALambdaS944S0100000_7(map, (HashMap<DumpedEventKey, DumpedEventParam>) 1);
        mapM260getParams.forEach(new BiConsumer(aLambdaS944S0100000_7) { // from class: X.0DEJ
            public final /* synthetic */ Function2 LIZ;

            {
                Intrinsics.checkNotNullParameter(aLambdaS944S0100000_7, "function");
                this.LIZ = aLambdaS944S0100000_7;
            }

            @Override // java.util.function.BiConsumer
            public final /* synthetic */ void accept(Object obj, Object obj2) {
                this.LIZ.invoke(obj, obj2);
            }
        });
        return map;
    }

    /* renamed from: getParams, reason: collision with other method in class */
    public final Map<String, String> m260getParams() {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("data_type", "commerce_data", c330210CqG);
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        buildParams();
        this.params.putAll(this.extraParams);
        linkedHashMap.putAll(this.params);
        return linkedHashMap;
    }

    public final void newPost() {
        try {
            ECEventService eCEventService = ECEventService.INSTANCE;
            String str = this.event;
            Map mapEmptyMap = this.params;
            if (!(mapEmptyMap instanceof Map) || mapEmptyMap == null) {
                mapEmptyMap = MapsKt__MapsKt.emptyMap();
            }
            eCEventService.logV3(str, new JSONObject(mapEmptyMap));
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ev.BaseMetricsEvent", "newPost", "java/lang/Throwable", ProfileManager.VERSION);
            ECExceptionMonitor.ensureNotReachHere(th);
        }
        if (ECAppInfoService.INSTANCE.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<<<=========");
            sb.append(this.event);
            sb.append(" start =========>>>\n");
            new StringBuilder(StringBuilderCache.release(sb));
            Set<Map.Entry<String, String>> setEntrySet = this.params.entrySet();
            Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
            Iterator<T> it = setEntrySet.iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append((String) entry.getKey());
                sb2.append(" -> ");
                sb2.append((String) entry.getValue());
                sb2.append('\n');
                StringBuilderCache.release(sb2);
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("<<<=========");
            sb3.append(this.event);
            sb3.append(" end =========>>>");
            StringBuilderCache.release(sb3);
        }
        ECEventDumper.Companion.hookHere(this);
    }

    public final BaseMetricsEvent appendBaseParams(Map<String, String> baseParams) {
        Intrinsics.checkNotNullParameter(baseParams, "baseParams");
        this.params.putAll(baseParams);
        return this;
    }

    public final BaseMetricsEvent appendExtraParams(Map<String, String> extraParams) {
        Intrinsics.checkNotNullParameter(extraParams, "extraParams");
        this.extraParams.putAll(extraParams);
        return this;
    }

    public final BaseMetricsEvent appendStagingFlagParam(boolean z) {
        if (z) {
            this.params.put("_staging_flag", ProfileManager.VERSION);
        }
        return this;
    }

    public BaseMetricsEvent(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        this.event = event;
        this.params = new HashMap<>();
        this.extraParams = new HashMap<>();
    }

    public final void appendParam(Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "map");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            appendParam(entry.getKey(), entry.getValue());
        }
    }

    public final String productLabel(Integer num) {
        if (num != null && num.intValue() == 3) {
            return "recommend";
        }
        if (num == null || num.intValue() == 1 || num.intValue() != 2) {
            return LiveAudienceAvatarConfig.DEFAULT;
        }
        return "new";
    }

    public final void appendParam(String key, String str) {
        Intrinsics.checkNotNullParameter(key, "key");
        InterfaceC330220CqH.LIZ.getClass();
        appendParam(key, str, C330200CqF.LIZIZ);
    }

    public final String followStatus(Integer num, String str) {
        if (num != null && num.intValue() != -1 && !UserUtils.INSTANCE.isSelf(str)) {
            if (num.intValue() != 1 && num.intValue() != 2) {
                return "0";
            }
            return ProfileManager.VERSION;
        }
        return null;
    }

    @Override // X.InterfaceC322330CdY
    public void post(final PageFinder pageFinder, final String str) {
        InterfaceC330220CqH.LIZ.getClass();
        C330210CqG c330210CqG = C330200CqF.LIZIZ;
        appendParam("data_type", "commerce_data", c330210CqG);
        appendParam("EVENT_ORIGIN_FEATURE", "TEMAI", c330210CqG);
        buildParams();
        this.params.putAll(this.extraParams);
        Single.fromCallable(new Callable() { // from class: X.0D47
            @Override // java.util.concurrent.Callable
            public final Object call() {
                try {
                    Map mapEmptyMap = null;
                    if (str != null && pageFinder != null) {
                        ECEventService eCEventService = ECEventService.INSTANCE;
                        String str2 = this.event;
                        HashMap<String, String> params = this.getParams();
                        if (params instanceof Map) {
                            mapEmptyMap = params;
                        }
                        if (mapEmptyMap == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        eCEventService.logV3(str2, new JSONObject(mapEmptyMap), str, pageFinder);
                    } else {
                        ECEventService eCEventService2 = ECEventService.INSTANCE;
                        String str3 = this.event;
                        HashMap<String, String> params2 = this.getParams();
                        if (params2 instanceof Map) {
                            mapEmptyMap = params2;
                        }
                        if (mapEmptyMap == null) {
                            mapEmptyMap = MapsKt__MapsKt.emptyMap();
                        }
                        eCEventService2.logV3(str3, new JSONObject(mapEmptyMap));
                    }
                    return Unit.INSTANCE;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.co.ev.BaseMetricsEvent$post$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
                    ECExceptionMonitor.ensureNotReachHere(th);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("post event failed: ");
                    sb.append(this.event);
                    StringBuilderCache.release(sb);
                    return 0;
                }
            }
        }).subscribeOn(Schedulers.io()).subscribe();
        try {
            if (ECAppInfoService.INSTANCE.isDebug()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("<<<=========");
                sb.append(this.event);
                sb.append(" start =========>>>\n");
                new StringBuilder(StringBuilderCache.release(sb));
                Set<Map.Entry<String, String>> setEntrySet = this.params.entrySet();
                Intrinsics.checkNotNullExpressionValue(setEntrySet, "<get-entries>(...)");
                Iterator<T> it = setEntrySet.iterator();
                while (it.hasNext()) {
                    Map.Entry entry = (Map.Entry) it.next();
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append((String) entry.getKey());
                    sb2.append(" -> ");
                    sb2.append((String) entry.getValue());
                    sb2.append('\n');
                    StringBuilderCache.release(sb2);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("<<<=========");
                sb3.append(this.event);
                sb3.append(" end =========>>>");
                StringBuilderCache.release(sb3);
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.e.co.ev.BaseMetricsEvent", "po", "java/lang/Throwable", ProfileManager.VERSION);
        }
        ECEventDumper.Companion.hookHere(this);
    }

    public final void appendParam(String key, String str, InterfaceC330220CqH rule) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(rule, "rule");
        if (str != null) {
            this.params.put(key, rule.LIZ(str));
        }
    }
}
