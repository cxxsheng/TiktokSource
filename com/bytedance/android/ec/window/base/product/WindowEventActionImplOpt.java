package com.bytedance.android.ec.window.base.product;

import X.C0D8C;
import com.GlobalProxyLancet;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.android.ec.core.event.IEventAction;
import com.bytedance.android.ec.core.event.eventdumper.ECEventDumper;
import com.bytedance.android.ec.host.api.log.IECHostLogService;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.sdk.helper.ECEventService;
import com.bytedance.android.ec.window.base.product.WindowEventActionImplOpt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.sequences.SequencesKt___SequencesKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes53.dex */
public final class WindowEventActionImplOpt implements IEventAction {
    public final IECHostLogService a;
    public final Lazy b;

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void bindMonitorId(Long l) {
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void clearEventParams() {
        LIZ().clear();
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final Map<String, String> getBaseParams() {
        return LIZ();
    }

    public final Map<String, String> LIZ() {
        return (Map) this.b.getValue();
    }

    public WindowEventActionImplOpt() {
        C0D8C.LIZ.getClass();
        ECEventService hostLogService = ECEventService.INSTANCE;
        Intrinsics.checkNotNullParameter(hostLogService, "hostLogService");
        this.a = hostLogService;
        this.b = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(175));
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final String getBaseParamsJson() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        for (Map.Entry<String, String> entry : LIZ().entrySet()) {
            jSONObject.put(entry.getKey(), entry.getValue());
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        return strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void appendEventParams(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        MapsKt__MapsKt.putAll(LIZ(), SequencesKt___SequencesKt.filter(ArraysKt___ArraysKt.asSequence(params), (AnonymousClass1) new Function1<Pair<? extends String, ? extends String>, Boolean>() { // from class: com.bytedance.android.ec.window.base.product.WindowEventActionImplOpt.appendEventParams.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends String> pair) {
                Pair<? extends String, ? extends String> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                String second = it.getSecond();
                boolean z = false;
                if (second != null && second.length() > 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }));
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void initEventContext(Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(params, "params");
        MapsKt__MapsKt.putAll(LIZ(), SequencesKt___SequencesKt.filter(ArraysKt___ArraysKt.asSequence(params), (C2427971) new Function1<Pair<? extends String, ? extends String>, Boolean>() { // from class: com.bytedance.android.ec.window.base.product.WindowEventActionImplOpt.initEventContext.1
            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Boolean invoke(Pair<? extends String, ? extends String> pair) {
                Pair<? extends String, ? extends String> it = pair;
                Intrinsics.checkNotNullParameter(it, "it");
                String second = it.getSecond();
                boolean z = false;
                if (second != null && second.length() > 0) {
                    z = true;
                }
                return Boolean.valueOf(z);
            }
        }));
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void appendEventParams(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Map<String, String> mapLIZ = LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : paramsMap.entrySet()) {
            String value = entry.getValue();
            if (value != null && value.length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        mapLIZ.putAll(linkedHashMap);
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void initEventContext(Map<String, String> paramsMap) {
        Intrinsics.checkNotNullParameter(paramsMap, "paramsMap");
        Map<String, String> mapLIZ = LIZ();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry<String, String> entry : paramsMap.entrySet()) {
            String value = entry.getValue();
            if (value != null && value.length() > 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        mapLIZ.putAll(linkedHashMap);
    }

    public final void LIZIZ(String str, Map<String, String> map) {
        if (ECAppInfoService.INSTANCE.isDebug()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("<<<=========");
            sb.append(str);
            sb.append(" start =========>>>\n");
            new StringBuilder(StringBuilderCache.release(sb));
            Iterator<T> it = map.entrySet().iterator();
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
            sb3.append(str);
            sb3.append(" end =========>>>");
            StringBuilderCache.release(sb3);
        }
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(final String actionName, final Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        WindowOneFrameAsyncTask.LIZ(new Runnable() { // from class: X.0DcK
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> mapPlus = MapsKt__MapsKt.plus(this.a.LIZ(), params);
                WindowEventActionImplOpt windowEventActionImplOpt = this.a;
                try {
                    windowEventActionImplOpt.a.logV3(actionName, new JSONObject(mapPlus));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.pro14.WindowEventActionImplOpt$doEventAction$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                this.a.LIZIZ(actionName, mapPlus);
                ECEventDumper.Companion.hookHere(actionName, mapPlus, 5);
            }
        });
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doAnyEventAction(final String actionName, final Map<String, ? extends Object> map, final Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        WindowOneFrameAsyncTask.LIZ(new Runnable() { // from class: X.0DcH
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, ? extends Object> mapPlus = MapsKt__MapsKt.plus(this.a.LIZ(), params);
                Map<String, Object> map2 = map;
                if (map2 != null) {
                    mapPlus = MapsKt__MapsKt.plus(mapPlus, map2);
                }
                WindowEventActionImplOpt windowEventActionImplOpt = this.a;
                try {
                    windowEventActionImplOpt.a.logV3(actionName, new JSONObject(mapPlus));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.pro14.WindowEventActionImplOpt$doAnyEventAction$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                ECEventDumper.Companion.hookHere(actionName, mapPlus, 5);
            }
        });
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(final String actionName, final Map<String, String> map, final Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        WindowOneFrameAsyncTask.LIZ(new Runnable() { // from class: X.0DcI
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> mapPlus = MapsKt__MapsKt.plus(this.a.LIZ(), params);
                Map<String, String> map2 = map;
                if (map2 != null) {
                    mapPlus = MapsKt__MapsKt.plus(mapPlus, map2);
                }
                WindowEventActionImplOpt windowEventActionImplOpt = this.a;
                try {
                    windowEventActionImplOpt.a.logV3(actionName, new JSONObject(mapPlus));
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.pro14.WindowEventActionImplOpt$doEventAction$3", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                this.a.LIZIZ(actionName, mapPlus);
                ECEventDumper.Companion.hookHere(actionName, mapPlus, 5);
            }
        });
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(String actionName, String str, PageFinder pageFinder, Pair<String, String>... params) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        doEventAction(actionName, str, pageFinder, MapsKt__MapsKt.plus(new LinkedHashMap(), params));
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doEventAction(final String actionName, final String str, final PageFinder pageFinder, final Map<String, String> paramMap) {
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(paramMap, "paramMap");
        WindowOneFrameAsyncTask.LIZ(new Runnable() { // from class: X.0DcJ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, String> mapPlus = MapsKt__MapsKt.plus(this.a.LIZ(), paramMap);
                String str2 = str;
                PageFinder pageFinder2 = pageFinder;
                WindowEventActionImplOpt windowEventActionImplOpt = this.a;
                String str3 = actionName;
                try {
                    JSONObject jSONObject = new JSONObject(mapPlus);
                    if (str2 != null && pageFinder2 != null) {
                        for (Map.Entry<String, Object> entry : BtmSDK.INSTANCE.createReportParams(str2, pageFinder2).entrySet()) {
                            jSONObject.putOpt(entry.getKey(), entry.getValue());
                        }
                    }
                    windowEventActionImplOpt.a.logV3(str3, jSONObject);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.pro14.WindowEventActionImplOpt$doEventAction$2", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                this.a.LIZIZ(actionName, mapPlus);
                ECEventDumper.Companion.hookHere(actionName, mapPlus, 5);
            }
        });
    }

    @Override // com.bytedance.android.ec.core.event.IEventAction
    public final void doAnyEventActionWithBtm(final String btm, final PageFinder pageFinder, final String actionName, final Map<String, ? extends Object> map, final Pair<String, ? extends Object>... params) {
        Intrinsics.checkNotNullParameter(btm, "btm");
        Intrinsics.checkNotNullParameter(pageFinder, "pageFinder");
        Intrinsics.checkNotNullParameter(actionName, "actionName");
        Intrinsics.checkNotNullParameter(params, "params");
        WindowOneFrameAsyncTask.LIZ(new Runnable() { // from class: X.0DcG
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Map<String, ? extends Object> mapPlus = MapsKt__MapsKt.plus(this.a.LIZ(), params);
                Map<String, Object> map2 = map;
                if (map2 != null) {
                    mapPlus = MapsKt__MapsKt.plus(mapPlus, map2);
                }
                try {
                    ECEventService.INSTANCE.logV3(actionName, new JSONObject(mapPlus), btm, pageFinder);
                    Result.m1866constructorimpl(Unit.INSTANCE);
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.e.wi.ba.pro14.WindowEventActionImplOpt$doAnyEventActionWithBtm$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                    Result.m1866constructorimpl(ResultKt.createFailure(th));
                }
                ECEventDumper.Companion.hookHere(actionName, mapPlus, 5);
            }
        });
    }
}
