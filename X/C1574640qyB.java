package X;

import android.content.Context;
import com.bytedance.android.anniex.api.AnnieXApiKt;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewProvider;
import com.bytedance.android.monitorV2.lynx_helper.LynxViewMonitorHelper;
import com.bytedance.ies.android.loki_base.LokiLogger;
import com.bytedance.ies.android.loki_base.monitor.LokiComponentMonitorSession;
import com.bytedance.ies.android.loki_component.resource.ResourceLoader;
import com.bytedance.ies.android.loki_lynx.anniex.util.AnnieXCreateExtKt;
import com.bytedance.memoryx.StringBuilderCache;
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

/* renamed from: X.0qyB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1574640qyB extends AbstractRunnableC1574660qyD<AnnieXLynxView> {
    public CallbackRunnable _d_p;
    public final String a;
    public final String b;
    public int c;
    public AnnieXLynxModel d;
    public AnnieXLynxView e;
    public volatile boolean f;
    public final Context g;
    public final C1573920qx1 h;
    public final LynxViewProvider i;
    public final InterfaceC1574630qyA j;
    public final Map<String, Object> k;

    public final Object LIZIZ() {
        C1514120pOZ.LIZ(new ALambdaS862S0100000_31(this, 143));
        LokiComponentMonitorSession componentMonitorSession = this.h.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            boolean z = this.f;
            C1519420pX7 c1519420pX7LIZ = componentMonitorSession.LJJIIJ.LIZ(componentMonitorSession.LJJIII, componentMonitorSession.LJJIFFI, "acquire_async_lynx_view", componentMonitorSession.LJJII);
            c1519420pX7LIZ.LIZ(Boolean.valueOf(z), "is_success");
            c1519420pX7LIZ.LIZJ();
        }
        LIZJ("异步创建结果", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("is_ready", Boolean.valueOf(this.f))));
        if (this.f) {
            return this.e;
        }
        return null;
    }

    @Override // X.AbstractRunnableC1574660qyD
    public final void LIZ() {
        AnnieXLynxView annieXLynxViewCreateLynxView;
        int iHashCode;
        List<String> listSplit$default;
        C1574670qyE c1574670qyE;
        String str;
        String str2;
        InterfaceC21510018zv interfaceC21510018zv;
        C1574080qxH componentConfig;
        LIZJ("异步创建开始", null);
        LokiComponentMonitorSession componentMonitorSession = this.h.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession != null) {
            componentMonitorSession.LJII();
        }
        LokiComponentMonitorSession componentMonitorSession2 = this.h.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession2 != null) {
            componentMonitorSession2.LJIIJ();
        }
        this.d = AnnieXCreateExtKt.LIZ(this.h, this.i, this.j);
        AnnieXLynxModel annieXLynxModel = this.d;
        if (annieXLynxModel != null) {
            annieXLynxViewCreateLynxView = AnnieXApiKt.createLynxView(AnnieX.INSTANCE, this.g, annieXLynxModel);
        } else {
            annieXLynxViewCreateLynxView = null;
        }
        this.e = annieXLynxViewCreateLynxView;
        Lazy lazy = LokiLogger.LIZ;
        String str3 = this.a;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("init real AnnieXLynxView, 当前hashcode = ");
        sb.append(hashCode());
        sb.append(", ");
        sb.append("AnnieXLynxView hashcode = ");
        AnnieXLynxView annieXLynxView = this.e;
        if (annieXLynxView != null) {
            iHashCode = annieXLynxView.hashCode();
        } else {
            iHashCode = 0;
        }
        sb.append(iHashCode);
        LokiLogger.LIZ(str3, StringBuilderCache.release(sb));
        Map<String, Object> map = this.h.LJII;
        if (!map.containsKey("containerID")) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.b);
            int i = this.c;
            this.c = i + 1;
            sb2.append(i);
            map.put("containerID", StringBuilderCache.release(sb2));
        }
        AnnieXLynxView annieXLynxView2 = this.e;
        if (annieXLynxView2 != null) {
            this.i.setView(annieXLynxView2);
            C1519400pX5 c1519400pX5 = this.h.LJIIJ.LIZ;
            if (c1519400pX5 != null && (interfaceC21510018zv = (InterfaceC21510018zv) c1519400pX5.LIZ(InterfaceC21510018zv.class)) != null && (componentConfig = interfaceC21510018zv.getComponentConfig()) != null) {
                c1574670qyE = componentConfig.LIZLLL;
            } else {
                c1574670qyE = null;
            }
            String str4 = "";
            if (c1574670qyE == null || (str = c1574670qyE.LIZLLL) == null) {
                str = "";
            }
            LynxViewMonitorConfig lynxViewMonitorConfig = new LynxViewMonitorConfig(str);
            if (c1574670qyE != null && (str2 = c1574670qyE.LIZJ) != null) {
                str4 = str2;
            }
            lynxViewMonitorConfig.setVirtualAID(str4);
            lynxViewMonitorConfig.LJ = "AnnieX";
            LynxViewMonitorHelper.registerLynxMonitor(annieXLynxView2, lynxViewMonitorConfig);
        }
        InterfaceC1519220pWn interfaceC1519220pWn = this.h.LJIIJ.LIZLLL;
        if (interfaceC1519220pWn != null) {
            interfaceC1519220pWn.LIZLLL();
        }
        InterfaceC1519220pWn interfaceC1519220pWn2 = this.h.LJIIJ.LIZLLL;
        if (interfaceC1519220pWn2 != null) {
            interfaceC1519220pWn2.LIZLLL();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("opt_loki_destroy", Boolean.TRUE);
        linkedHashMap.putAll(this.h.LJII);
        linkedHashMap.putAll(this.k);
        AnnieXLynxView annieXLynxView3 = this.e;
        if (annieXLynxView3 != null) {
            annieXLynxView3.setGlobalProps(linkedHashMap);
        }
        this.k.clear();
        String str5 = this.h.LJIILJJIL;
        if (str5 != null && str5.length() != 0 && str5 != null && (listSplit$default = StringsKt__StringsKt.split$default((CharSequence) str5, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SP}, false, 0, 6, (Object) null)) != null) {
            for (String str6 : listSplit$default) {
                if (!TypefaceCache.containsTypeface(str6)) {
                    TypefaceCache.cacheFullStyleTypefacesFromAssets(this.g.getAssets(), str6, "font/");
                }
            }
        }
        this.f = true;
        LokiComponentMonitorSession componentMonitorSession3 = this.h.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession3 != null) {
            System.currentTimeMillis();
            componentMonitorSession3.LJJIIJ.LIZ(componentMonitorSession3.LJJIII, componentMonitorSession3.LJJIFFI, "finish_async_create_lynx_view", componentMonitorSession3.LJJII).LIZJ();
            componentMonitorSession3.LJIIL.add("finish_async_create_lynxview");
        }
        LokiComponentMonitorSession componentMonitorSession4 = this.h.LJIIJ.getComponentMonitorSession();
        if (componentMonitorSession4 != null) {
            componentMonitorSession4.LIZ();
        }
        LIZJ("异步创建完成", null);
    }

    public final void LIZJ(String str, Map<String, Object> map) {
        C1519230pWo.LIZ(16, "lynx_view_process", str, this.h.LJIIJ.LJ.LJI(), null, map);
    }

    public C1574640qyB(Context context, C1573920qx1 initParams, LynxViewProvider lynxMonitorProvider, ResourceLoader resourceLoader, Map preSetDataProps) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initParams, "initParams");
        Intrinsics.checkNotNullParameter(lynxMonitorProvider, "lynxMonitorProvider");
        Intrinsics.checkNotNullParameter(resourceLoader, "resourceLoader");
        Intrinsics.checkNotNullParameter(preSetDataProps, "preSetDataProps");
        this.a = "LokiAnnieXAsyncCreator";
        this.b = "LYNX_";
        this.g = context;
        this.h = initParams;
        this.i = lynxMonitorProvider;
        this.j = resourceLoader;
        this.k = preSetDataProps;
    }
}
