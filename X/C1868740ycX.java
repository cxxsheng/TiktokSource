package X;

import android.content.Context;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine;
import com.bytedance.ies.ugc.aweme.evil.engine.PreCreateViewMode;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.ies.ugc.aweme.script.core.method.IScriptMethodModule;
import com.bytedance.ies.ugc.aweme.tempo.impl.AppMethodModule;
import com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1;
import com.bytedance.ies.ugc.aweme.tempo.impl.PoiEvilResLoaderNew;
import com.bytedance.ies.ugc.aweme.tempo.impl.TempoGlobalProps;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.thread.ThreadPoolHelper;
import com.ss.android.ugc.aweme.thread.ThreadPoolOptions;
import com.ss.android.ugc.aweme.thread.ThreadPoolType;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Pair;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0ycX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1868740ycX extends EvilEngine {
    public final ExecutorService LJIILIIL;
    public final Set<Pair<Class<? extends AbstractC1869050yd2>, Object[]>> LJIILJJIL;

    static {
        boolean z;
        boolean z2;
        boolean z3;
        if (ABManager.getInstance().getIntValue(true, "tempo_load_native", 31744, 0) == 1) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(z);
        Map<Object, Object> map = C1868230ybi.LIZ;
        map.put("load_in_native", boolValueOf);
        if (ABManager.getInstance().getIntValue(true, "tempo_precall_in_native", 31744, 0) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        map.put("precall_in_native", Boolean.valueOf(z2));
        if (ABManager.getInstance().getIntValue(true, "tempo_mmo_reverse_config", 31744, 0) == 1) {
            z3 = true;
        } else {
            z3 = false;
        }
        map.put("tempo_mmo_reverse_config", Boolean.valueOf(z3));
        map.put("static_attrs_param", Integer.valueOf(ABManager.getInstance().getIntValue(true, "tempo_static_attrs_android", 31744, 0)));
        C1868760ycZ.LIZ = new InterfaceC1570600qrf() { // from class: X.0qKD
            @Override // X.InterfaceC1570600qrf
            public final void LIZ(Throwable throwable) {
                Intrinsics.checkNotNullParameter(throwable, "throwable");
                C814310VqE.LIZ(throwable);
            }
        };
    }

    @Override // com.bytedance.ies.ugc.aweme.evil.engine.EvilEngine
    public final Set<IScriptMethodModule> LIZLLL(LogMonitor logMonitor) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        synchronized (this.LJIILJJIL) {
            for (Pair<Class<? extends AbstractC1869050yd2>, Object[]> pair : this.LJIILJJIL) {
                linkedHashSet.add(new PoiEvilEngine$initTempoBridge$scriptMethodModuleImpl$1(pair.getSecond(), pair.getFirst(), logMonitor));
            }
        }
        return linkedHashSet;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C1868740ycX(Context context) {
        PreCreateViewMode preCreateViewMode;
        Intrinsics.checkNotNullParameter(context, "context");
        int intValue = ABManager.getInstance().getIntValue(true, "tempo_precreate_view_mode_ab", 31744, 0);
        if (intValue != 0) {
            if (intValue != 1) {
                if (intValue != 2) {
                    preCreateViewMode = PreCreateViewMode.ALL;
                } else {
                    preCreateViewMode = PreCreateViewMode.IMPORTANT;
                }
            } else {
                preCreateViewMode = PreCreateViewMode.NONE;
            }
        } else {
            preCreateViewMode = PreCreateViewMode.ALL;
        }
        super(context, preCreateViewMode);
        ThreadPoolOptions.Builder builderNewBuilder = ThreadPoolOptions.newBuilder(ThreadPoolType.FIXED);
        builderNewBuilder.nThread(1);
        ExecutorService executorServiceCreateExecutor = ThreadPoolHelper.createExecutor(builderNewBuilder.build());
        Intrinsics.checkNotNullExpressionValue(executorServiceCreateExecutor, "createExecutor(...)");
        this.LJIILIIL = executorServiceCreateExecutor;
        this.LJIILJJIL = new LinkedHashSet();
        if (!C1873190yji.LIZJ) {
            PoiEvilResLoaderNew poiEvilResLoaderNew = PoiEvilResLoaderNew.LIZ;
            if (!C1873190yji.LIZJ) {
                C1873190yji.LIZ = poiEvilResLoaderNew;
                C1873190yji.LIZJ = true;
            }
        }
        C1869110yd8.LIZ = false;
        this.LIZLLL.add(AppMethodModule.class);
        Map globalProps = (Map) TempoGlobalProps.LIZ.getValue();
        Intrinsics.checkNotNullParameter(globalProps, "globalProps");
        Map<String, Object> map = this.LIZJ;
        Map mutableMap = MapsKt__MapsKt.toMutableMap(globalProps);
        mutableMap.put("tempoSDKVersionCode", C1868770yca.LIZ);
        map.put("__globalProps", mutableMap);
        this.LJ.add(new InterfaceC1869030yd0() { // from class: X.0ycd
            @Override // X.InterfaceC1869030yd0
            public final void LIZIZ(String tag, String msg, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.InterfaceC1869030yd0
            public final void LIZ(String tag, String msg, JSONObject params, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
                C1002310c54.LIZLLL("tempo_exception", params);
            }

            @Override // X.InterfaceC1869030yd0
            public final void LIZJ(String tag, String msg, JSONObject params, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
                C1002310c54.LIZLLL("tempo_exception", params);
            }

            @Override // X.InterfaceC1869030yd0
            public final void LIZLLL(String tag, String msg, JSONObject params, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
                C1002310c54.LIZLLL("tempo_info", params);
            }
        });
        this.LJ.add(new InterfaceC1869030yd0() { // from class: X.0ycz
            @Override // X.InterfaceC1869030yd0
            public final void LIZIZ(String tag, String msg, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.InterfaceC1869030yd0
            public final void LIZ(String tag, String msg, JSONObject params, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tempo-");
                sb.append(tag);
                ALog.w(StringBuilderCache.release(sb), msg);
            }

            @Override // X.InterfaceC1869030yd0
            public final void LIZJ(String tag, String msg, JSONObject params, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tempo-");
                sb.append(tag);
                ALog.e(StringBuilderCache.release(sb), msg);
            }

            @Override // X.InterfaceC1869030yd0
            public final void LIZLLL(String tag, String msg, JSONObject params, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("tempo-");
                sb.append(tag);
                ALog.i(StringBuilderCache.release(sb), msg);
            }
        });
        this.LJ.add(new InterfaceC1869030yd0() { // from class: X.0ycY
            @Override // X.InterfaceC1869030yd0
            public final void LIZ(String tag, String msg, JSONObject params, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.InterfaceC1869030yd0
            public final void LIZIZ(String tag, String msg, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.InterfaceC1869030yd0
            public final void LIZJ(String tag, String msg, JSONObject params, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
            }

            @Override // X.InterfaceC1869030yd0
            public final void LIZLLL(String tag, String msg, JSONObject params, C1868830ycg context2) {
                Intrinsics.checkNotNullParameter(tag, "tag");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(context2, "context");
            }
        });
    }
}
