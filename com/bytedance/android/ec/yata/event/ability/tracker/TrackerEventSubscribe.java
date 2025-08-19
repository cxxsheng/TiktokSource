package com.bytedance.android.ec.yata.event.ability.tracker;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C353090Dm4;
import X.C356940DsH;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import X.C363730E7s;
import X.InterfaceC353190DmE;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.log.YaTaLog;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashSet;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS105S1000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;

/* loaded from: classes53.dex */
public final class TrackerEventSubscribe extends AbsASyncHandleFunction {
    public static final /* synthetic */ KProperty[] LIZLLL;
    public final HashSet<String> LIZ = new HashSet<>();
    public final Lazy LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 88));
    public final IYaTaInstance LIZJ;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(Reflection.getOrCreateKotlinClass(TrackerEventSubscribe.class), "singleThread", "getSingleThread()Ljava/util/concurrent/ExecutorService;");
        Reflection.property1(propertyReference1Impl);
        LIZLLL = new KProperty[]{propertyReference1Impl};
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction, X.InterfaceC20318814Vr
    public final C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsJVMKt.listOf("params"));
    }

    public TrackerEventSubscribe(IYaTaInstance iYaTaInstance) {
        this.LIZJ = iYaTaInstance;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(final C0E62 c0e62, final Function1<? super C0E66, Unit> function1) {
        Object obj;
        Object obj2;
        Map<String, Object> mapLJJII = c0e62.LJJII();
        if (mapLJJII != null) {
            obj = mapLJJII.get("event_name");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        final String str = (String) obj;
        Map<String, Object> mapLJJII2 = c0e62.LJJII();
        if (mapLJJII2 != null) {
            obj2 = mapLJJII2.get("params");
        } else {
            obj2 = null;
        }
        if (!(obj2 instanceof Map)) {
            obj2 = null;
        }
        Map mapEmptyMap = (Map) obj2;
        if (mapEmptyMap == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        Map<String, Object> mapLJIILLIIL = c0e62.LJIILLIIL();
        Object objLJIILJJIL = c0e62.LJIILJJIL();
        if (!(objLJIILJJIL instanceof Map)) {
            objLJIILJJIL = null;
        }
        Map mapEmptyMap2 = (Map) objLJIILJJIL;
        if (mapEmptyMap2 == null) {
            mapEmptyMap2 = MapsKt__MapsKt.emptyMap();
        }
        final Map mutableMap = MapsKt__MapsKt.toMutableMap(MapsKt__MapsKt.plus(mapEmptyMap, MapsKt__MapsKt.plus(mapLJIILLIIL, mapEmptyMap2)));
        InterfaceC353190DmE interfaceC353190DmE = this.LIZJ.LJIIJJI().LIZIZ;
        if (interfaceC353190DmE != null) {
            final C356940DsH c356940DsHLIZ = interfaceC353190DmE.LIZ(new C353090Dm4(c0e62, mutableMap, str));
            if (!c356940DsHLIZ.LIZ) {
                Lazy lazy = this.LIZIZ;
                KProperty[] kPropertyArr = LIZLLL;
                ((ExecutorService) lazy.getValue()).execute(new Runnable() { // from class: X.0E5u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        C0E66 c0e66LIZLLL = this.a.LIZLLL(c0e62, mutableMap, str);
                        C0E66 c0e66 = c356940DsHLIZ.LIZIZ;
                        if (c0e66 != null) {
                            c0e66.LJI.put("source", "业务返回的执行结果");
                            c0e66LIZLLL = c0e66;
                        }
                        function1.invoke(c0e66LIZLLL);
                    }
                });
                return;
            } else {
                C0E66 c0e66LIZJ = C0E67.LIZJ(false, null, MapsKt__MapsJVMKt.mapOf(TuplesKt.to("source", "业务TrackerPlugin拦截，不上报埋点")), 3);
                C0E66 c0e66 = c356940DsHLIZ.LIZIZ;
                if (c0e66 != null) {
                    c0e66.LJI.put("source", "业务返回的执行结果");
                    c0e66LIZJ = c0e66;
                }
                function1.invoke(c0e66LIZJ);
                return;
            }
        }
        Lazy lazy2 = this.LIZIZ;
        KProperty[] kPropertyArr2 = LIZLLL;
        ((ExecutorService) lazy2.getValue()).execute(new Runnable() { // from class: X.0E5w
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                function1.invoke(this.a.LIZLLL(c0e62, mutableMap, str));
            }
        });
    }

    public final C0E66 LIZLLL(C0E62 c0e62, final Map map, final String str) {
        boolean z;
        Object obj;
        Map<String, Object> mapLJJII = c0e62.LJJII();
        if (mapLJJII != null && !mapLJJII.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            YaTaLog yaTaLog = YaTaLog.INSTANCE;
            AFLambdaS303S0000000_7 aFLambdaS303S0000000_7 = AFLambdaS303S0000000_7.get$arr$(194);
            yaTaLog.getClass();
            YaTaLog.LIZJ("track_TrackerEventSubscribe", aFLambdaS303S0000000_7);
            YataErrorManager yataErrorManagerLIZLLL = this.LIZJ.LIZLLL();
            C363660E7l c363660E7lLIZLLL = C363640E7j.LIZLLL();
            c363660E7lLIZLLL.LIZ("tracker_mis_fields");
            C363340E6f.LIZ(c363660E7lLIZLLL, c0e62);
            c363660E7lLIZLLL.LJIIIZ = true;
            c363660E7lLIZLLL.LJIIJ = "tracker_mis_fields";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZLLL);
            return C0E67.LIZIZ(false, false, "tracker_mis_fields", null, 59);
        }
        if (str != null && str.length() != 0) {
            if (Intrinsics.areEqual(c0e62.LJIJ(), "AutoExposure")) {
                Map<String, Object> mapLJJII2 = c0e62.LJJII();
                if (mapLJJII2 != null) {
                    obj = mapLJJII2.get("suffix_id");
                } else {
                    obj = null;
                }
                String strValueOf = String.valueOf(obj);
                String strLJIJJ = c0e62.LJIJJ();
                StringBuilder sb = StringBuilderCache.get();
                sb.append(strLJIJJ);
                sb.append('-');
                sb.append(str);
                sb.append('-');
                sb.append(strValueOf);
                String strRelease = StringBuilderCache.release(sb);
                if (this.LIZ.contains(strRelease)) {
                    YaTaLog.INSTANCE.d("track_TrackerEventSubscribe", new ALambdaS105S1000000_7(strRelease, 42));
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append("AutoExposure去重拦截 key=");
                    sb2.append(strRelease);
                    return C0E67.LIZIZ(true, true, StringBuilderCache.release(sb2), null, 56);
                }
                YaTaLog.INSTANCE.d("track_TrackerEventSubscribe", new ALambdaS105S1000000_7(strRelease, 43));
                this.LIZ.add(strRelease);
            }
            this.LIZJ.LJ().LIZLLL().LIZ(str, map);
            c0e62.LIZIZ("tracker_event_params", new Function0<Map<String, ? extends Object>>() { // from class: com.bytedance.android.ec.yata.event.ability.tracker.TrackerEventSubscribe$doTrack$5
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // kotlin.jvm.functions.Function0
                public /* bridge */ /* synthetic */ Map<String, ? extends Object> invoke() {
                    return MapsKt__MapsKt.mapOf(TuplesKt.to("event_name", str), TuplesKt.to("params", map));
                }
            });
            return C0E67.LIZJ(false, null, null, 7);
        }
        YaTaLog yaTaLog2 = YaTaLog.INSTANCE;
        AFLambdaS303S0000000_7 aFLambdaS303S0000000_72 = AFLambdaS303S0000000_7.get$arr$(195);
        yaTaLog2.getClass();
        YaTaLog.LIZJ("track_TrackerEventSubscribe", aFLambdaS303S0000000_72);
        YataErrorManager yataErrorManagerLIZLLL2 = this.LIZJ.LIZLLL();
        C363660E7l c363660E7lLIZLLL2 = C363640E7j.LIZLLL();
        c363660E7lLIZLLL2.LIZ("tracker_mis_event_name");
        C363340E6f.LIZ(c363660E7lLIZLLL2, c0e62);
        c363660E7lLIZLLL2.LJIIIZ = true;
        c363660E7lLIZLLL2.LJIIJ = "tracker_mis_event_name";
        yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLIZLLL2);
        return C0E67.LIZIZ(false, false, "tracker_mis_event_name", null, 59);
    }
}
