package com.bytedance.android.annie.monitor.lynx;

import X.C1482970oaK;
import X.C1530480pox;
import X.C1530490poy;
import X.C1532030prS;
import X.C1538050q1A;
import X.C1GYX;
import X.InterfaceC1456950nuM;
import android.os.SystemClock;
import android.view.View;
import com.bytedance.android.annie.monitor.lynx.glue.MonitorHelper;
import com.bytedance.android.annie.service.setting.AnnieConfigSettingKeys;
import com.bytedance.android.live.browser.AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1;
import com.bytedance.android.monitorV2.lynx.config.LynxViewMonitorConfig;
import com.bytedance.android.monitorV2.lynx.jsb.LynxViewMonitorModule;
import com.bytedance.android.monitorV2.lynx_helper.LynxViewMonitorHelper;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.BuiltinFetcher;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.LynxViewBuilder;
import com.lynx.tasm.LynxViewClient;
import com.tt.miniapphost.AppbrandHostConstants;
import java.util.Iterator;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS329S0000000_31;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public final class AnnieLynxMonitorCallback extends C1538050q1A {
    public static boolean LJII = true;
    public static final Lazy<Map<String, String>> LJIIIIZZ = LazyKt__LazyJVMKt.lazy(AFLambdaS329S0000000_31.get$arr$(39));
    public final String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public long LJ;
    public long LJFF;
    public C1530480pox LJI;

    @Override // X.C1538050q1A, X.InterfaceC1538090q1E
    public final void onLynxEnvInitialized() {
        super.onLynxEnvInitialized();
        this.LJFF = SystemClock.uptimeMillis() - this.LJ;
    }

    @Override // X.C1538050q1A, X.InterfaceC1538090q1E
    public final void onBeforeLynxEnvInitialize(boolean z) {
        super.onBeforeLynxEnvInitialize(z);
        this.LIZLLL = z;
        this.LJ = SystemClock.uptimeMillis();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnnieLynxMonitorCallback(String bizKey) {
        super(null);
        Intrinsics.checkNotNullParameter(bizKey, "bizKey");
        this.LIZIZ = bizKey;
        this.LIZJ = "";
        this.LIZLLL = true;
    }

    @Override // X.C1538050q1A
    public final void LIZJ(LynxViewBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        C1530480pox c1530480pox = new C1530480pox();
        builder.registerModule("hybridMonitor", LynxViewMonitorModule.class, c1530480pox.LIZ);
        this.LJI = c1530480pox;
    }

    @Override // X.C1538050q1A, X.InterfaceC1538090q1E
    public final void LJIIIIZZ(LynxView view) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(view, "view");
        super.LJIIIIZZ(view);
        if (view instanceof LynxView) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("elapse_ts", this.LJFF);
            JSONObject jSONObject2 = new JSONObject();
            if (this.LIZLLL) {
                str = ProfileManager.VERSION;
            } else {
                str = "0";
            }
            jSONObject2.put("cold", str);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("virtual_aid", MonitorHelper.LIZJ(this.LIZIZ));
            MonitorHelper.LIZLLL(view, "lynx_env_initialize", this.LIZJ, jSONObject2, jSONObject, null, jSONObject3);
        }
    }

    @Override // X.C1538050q1A
    public final void LJIILIIL(LynxView lynxView, LynxViewClient.ScrollInfo scrollInfo) {
        InterfaceC1456950nuM interfaceC1456950nuM;
        AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1 annieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1LIZ;
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        if (scrollInfo != null && (interfaceC1456950nuM = C1482970oaK.LIZ.get("host")) != null && (annieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1LIZ = interfaceC1456950nuM.LIZ()) != null) {
            annieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1LIZ.LIZ(scrollInfo.mScrollMonitorTag);
        }
    }

    @Override // X.C1538050q1A
    public final void LJIILJJIL(LynxView lynxView, LynxViewClient.ScrollInfo scrollInfo) {
        InterfaceC1456950nuM interfaceC1456950nuM;
        AnnieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1 annieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1LIZ;
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        if (scrollInfo != null && (interfaceC1456950nuM = C1482970oaK.LIZ.get("host")) != null && (annieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1LIZ = interfaceC1456950nuM.LIZ()) != null) {
            annieNGInitHelper$createMonitorProvider$1$providerFpsMonitor$1LIZ.LIZIZ(lynxView, scrollInfo.mScrollMonitorTag, this.LIZJ);
        }
    }

    @Override // X.C1538050q1A, X.InterfaceC1538090q1E
    public final void LJII(View view, C1532030prS resourceInfo) throws JSONException {
        LynxView lynxView;
        char c;
        Intrinsics.checkNotNullParameter(resourceInfo, "resourceInfo");
        super.LJII(view, resourceInfo);
        if ((view instanceof LynxView) && (lynxView = (LynxView) view) != null) {
            String str = this.LIZJ;
            boolean z = resourceInfo.LIZ;
            JSONObject jSONObject = new JSONObject();
            if (z) {
                c = '1';
            } else {
                c = '0';
            }
            jSONObject.put(BuiltinFetcher.BUILTIN_DIR, Character.valueOf(c));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("virtual_aid", MonitorHelper.LIZJ(this.LIZIZ));
            MonitorHelper.LIZLLL(lynxView, "template_offline", str, jSONObject, null, null, jSONObject2);
        }
    }

    @Override // X.C1538050q1A
    public final void LJIIJJI(LynxView lynxView, C1530490poy lynxMonitorConfig) {
        String str;
        Map<String, String> mapLIZIZ;
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        Intrinsics.checkNotNullParameter(lynxMonitorConfig, "lynxMonitorConfig");
        C1530480pox c1530480pox = this.LJI;
        if (c1530480pox != null) {
            c1530480pox.LIZ.setView(lynxView);
        }
        C1GYX c1gyxLIZ = AnnieConfigSettingKeys.HYBRID_MONITOR_CONFIG.LIZ();
        LynxViewMonitorConfig lynxViewMonitorConfig = new LynxViewMonitorConfig("webcast_cn_container");
        lynxViewMonitorConfig.setEnableMonitor(c1gyxLIZ.LIZ());
        lynxViewMonitorConfig.setVirtualAID(MonitorHelper.LIZJ("host"));
        String strLIZIZ = lynxMonitorConfig.LIZ;
        if (((strLIZIZ != null && (!StringsKt__StringsKt.isBlank(strLIZIZ) || (strLIZIZ = MonitorHelper.LIZIZ()) != null)) || (strLIZIZ = MonitorHelper.LIZIZ()) != null) && (!StringsKt__StringsKt.isBlank(strLIZIZ))) {
            lynxViewMonitorConfig.setPerfReportTime(strLIZIZ);
        }
        lynxViewMonitorConfig.LJI = lynxMonitorConfig.LIZIZ;
        LynxViewMonitorHelper.registerLynxMonitor(lynxView, lynxViewMonitorConfig);
        InterfaceC1456950nuM interfaceC1456950nuM = C1482970oaK.LIZ.get("host");
        if (interfaceC1456950nuM != null && (mapLIZIZ = interfaceC1456950nuM.LIZIZ()) != null) {
            Iterator<T> it = mapLIZIZ.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                MonitorHelper.LIZ(lynxView, (String) entry.getKey(), (String) entry.getValue());
            }
        }
        try {
            Map<String, String> value = LJIIIIZZ.getValue();
            Intrinsics.checkNotNullExpressionValue(value, "<get-annieMonitorAbConfig>(...)");
            for (Map.Entry<String, String> entry2 : value.entrySet()) {
                MonitorHelper.LIZ(lynxView, entry2.getKey(), entry2.getValue());
            }
            if (LJII) {
                str = "yes";
            } else {
                str = "no";
            }
            MonitorHelper.LIZ(lynxView, "engine_first_open", str);
            LJII = false;
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ann.mon.ly.AnnieLynxMonitorCallback", "onLynxInstanceCreated", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        MonitorHelper.LIZ(lynxView, "use_new_container", ProfileManager.VERSION);
    }

    @Override // X.C1538050q1A, X.InterfaceC1538090q1E
    public final void LIZ(LynxView lynxView, String str, String str2) {
        super.LIZ(lynxView, str, str2);
        if (str2 != null) {
            this.LIZJ = str2;
        }
    }

    @Override // X.C1538050q1A
    public final void LJIILL(int i, int i2, String type, String path) throws JSONException {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(path, "path");
        super.LJIILL(i, i2, type, path);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", type);
        jSONObject.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, path);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("header_value", i);
        jSONObject2.put("template_size", i2);
        JSONObject jSONObject3 = new JSONObject();
        jSONObject3.put("virtual_aid", MonitorHelper.LIZJ(this.LIZIZ));
        MonitorHelper.LIZLLL(null, "lynx_verify_template", path, jSONObject, null, jSONObject2, jSONObject3);
    }
}
