package X;

import android.content.Context;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.android.monitorV2.lynx_helper.LynxViewMonitorHelper;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.memoryx.StringBuilderCache;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.behavior.shadow.text.TypefaceCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.Constants;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0qyC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574650qyC extends AbstractRunnableC1574660qyD<LynxView> {
    public CallbackRunnable _d_p;
    public final String a;
    public final String b;
    public int c;
    public final C1573920qx1 d;
    public final Context e;
    public final LynxViewProvider f;
    public final InterfaceC1574630qyA g;
    public final Map<String, Object> h;
    public volatile boolean i;
    public LynxView j;

    public final Object LIZIZ() {
        C1514120pOZ.LIZ(new ALambdaS862S0100000_31(this, 145));
        LokiComponentMonitorSession componentMonitorSession = this.d.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            boolean z = this.i;
            C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "acquire_async_lynx_view", componentMonitorSession.LJJII);
            c1519420pX7LIZ.LIZ(Boolean.valueOf(z), "is_success");
            c1519420pX7LIZ.LIZJ();
        }
        LIZJ("异步创建结果", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_ready", Boolean.valueOf(this.i))));
        if (this.i) {
            return this.j;
        }
        return null;
    }

    @Override // X.AbstractRunnableC1574660qyD
    public final void LIZ() {
        List<String> listSplit$default;
        C1574670qyE c1574670qyE;
        String str;
        String str2;
        InterfaceC21510018zv interfaceC21510018zv;
        C1574080qxH componentConfig;
        LIZJ("异步创建开始", null);
        LokiComponentMonitorSession componentMonitorSession = this.d.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJII();
        }
        LokiComponentMonitorSession componentMonitorSession2 = this.d.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession2 != null) {
            componentMonitorSession2.LJIIJ();
        }
        Context context = this.e;
        C1573920qx1 c1573920qx1 = this.d;
        LynxViewProvider lynxViewProvider = this.f;
        InterfaceC1574630qyA interfaceC1574630qyA = this.g;
        LynxViewBuilder lynxViewBuilder = new LynxViewBuilder();
        C1573930qx2.LIZ(lynxViewBuilder, c1573920qx1, lynxViewProvider, interfaceC1574630qyA);
        LynxView lynxViewBuild = lynxViewBuilder.build(context);
        Intrinsics.checkNotNullExpressionValue(lynxViewBuild, "LynxViewBuilder().apply …\n        }.build(context)");
        this.j = lynxViewBuild;
        Lazy lazy = LokiLogger.LIZ;
        LokiLogger.LIZ(this.a, "init real LynxView");
        Map<String, Object> map = this.d.LJII;
        if (!map.containsKey("containerID")) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.b);
            int i = this.c;
            this.c = i + 1;
            sb.append(i);
            map.put("containerID", StringBuilderCache.release(sb));
        }
        LynxView lynxView = this.j;
        C1573920qx1 c1573920qx12 = this.d;
        LynxViewProvider lynxViewProvider2 = this.f;
        if (lynxView != null) {
            lynxViewProvider2.setView(lynxView);
            C1519400pX5 c1519400pX5 = c1573920qx12.LJIIJ.LIZ;
            if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null && (componentConfig = interfaceC21510018zv.getComponentConfig()) != null) {
                c1574670qyE = componentConfig.LIZLLL;
            } else {
                c1574670qyE = null;
            }
            String str3 = "";
            if (c1574670qyE == null || (str = c1574670qyE.LIZLLL) == null) {
                str = "";
            }
            LynxViewMonitorConfig lynxViewMonitorConfig = new LynxViewMonitorConfig(str);
            if (c1574670qyE != null && (str2 = c1574670qyE.LIZJ) != null) {
                str3 = str2;
            }
            lynxViewMonitorConfig.setVirtualAID(str3);
            lynxViewMonitorConfig.LJ = "Loki";
            LynxViewMonitorHelper.registerLynxMonitor(lynxView, lynxViewMonitorConfig);
        }
        InterfaceC1519220pWn interfaceC1519220pWn = this.d.LJIIJ.LIZLLL;
        if (interfaceC1519220pWn != null) {
            interfaceC1519220pWn.LIZLLL();
        }
        InterfaceC1519220pWn interfaceC1519220pWn2 = this.d.LJIIJ.LIZLLL;
        if (interfaceC1519220pWn2 != null) {
            interfaceC1519220pWn2.LIZLLL();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.putAll(this.d.LJII);
        linkedHashMap.putAll(this.h);
        LynxView lynxView2 = this.j;
        if (lynxView2 != null) {
            lynxView2.setGlobalProps(linkedHashMap);
        }
        this.h.clear();
        Context context2 = this.e;
        String str4 = this.d.LJIILJJIL;
        if (str4 != null && str4.length() != 0 && str4 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str4, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            for (String str5 : listSplit$default) {
                if (!TypefaceCache.containsTypeface(str5)) {
                    TypefaceCache.cacheFullStyleTypefacesFromAssets(context2.getAssets(), str5, "font/");
                }
            }
        }
        this.i = true;
        LokiComponentMonitorSession componentMonitorSession3 = this.d.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession3 != null) {
            System.currentTimeMillis();
            componentMonitorSession3.LJJIIJ.LIZ(componentMonitorSession3.LJJIII, componentMonitorSession3.LJJIFFI, "finish_async_create_lynx_view", componentMonitorSession3.LJJII).LIZJ();
            componentMonitorSession3.LJIIL.add("finish_async_create_lynxview");
        }
        LokiComponentMonitorSession componentMonitorSession4 = this.d.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession4 != null) {
            componentMonitorSession4.LIZ();
        }
        LIZJ("异步创建完成", null);
    }

    public final void LIZJ(String str, Map<String, Object> map) {
        C1519230pWo.LIZ(16, "lynx_view_process", str, this.d.LJIIJ.LJ.LJI(), null, map);
    }

    public C1574650qyC(Context context, C1573920qx1 initParams, LynxViewProvider lynxMonitorProvider, InterfaceC1574630qyA resourceLoader, Map<String, Object> preSetDataProps) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        Intrinsics.checkNotNullParameter(lynxMonitorProvider, "lynxMonitorProvider");
        Intrinsics.checkNotNullParameter(resourceLoader, "resourceLoader");
        Intrinsics.checkNotNullParameter(preSetDataProps, "preSetDataProps");
        this.a = "LokiAsyncCreator";
        this.b = "LYNX_";
        this.d = initParams;
        this.e = context;
        this.f = lynxMonitorProvider;
        this.g = resourceLoader;
        this.h = preSetDataProps;
    }
}
